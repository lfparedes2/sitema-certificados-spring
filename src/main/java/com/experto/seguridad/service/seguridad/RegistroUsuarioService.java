package com.experto.seguridad.service.seguridad;

import com.experto.seguridad.dto.seguridad.EmailRequest;
import com.experto.seguridad.dto.seguridad.RecuperarPasswordDto;
import com.experto.seguridad.dto.seguridad.UsuarioRegistroDto;
import com.experto.seguridad.enums.Estado;
import com.experto.seguridad.enums.MailEvento;
import com.experto.seguridad.enums.TipoUsuario;
import com.experto.seguridad.model.seguridad.Usuario;
import com.experto.seguridad.repository.seguridad.UsuarioRepository;
import com.experto.seguridad.util.CodigoGeneratorUtil;
import com.experto.seguridad.util.IdentificacionEcuadorValidator;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Year;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@Service
public class RegistroUsuarioService {

    private static final String URL_APP = "http://localhost:8080";
    private final PasswordEncoder passwordEncoder;
    private final UsuarioRepository usuarioRepository;
    private final EmailService emailService;


    public RegistroUsuarioService(PasswordEncoder passwordEncoder, UsuarioRepository usuarioRepository, EmailService emailService) {
        this.passwordEncoder = passwordEncoder;
        this.usuarioRepository = usuarioRepository;
        this.emailService = emailService;
    }

    @Transactional
    public void registrarUsuario(UsuarioRegistroDto dto) {
        // 1. Delegar validación de Cédula/RUC/Pasaporte al utilitario
        IdentificacionEcuadorValidator.validar(dto.tipoIdentificacion(), dto.cedula());

        // 2. Validar duplicados en BD
        if (usuarioRepository.existsByUsuarioCedula(dto.cedula())) {
            throw new IllegalArgumentException("El número de identificación ya se encuentra registrado.");
        }
        if (usuarioRepository.existsByUsuarioEmail(dto.email().toLowerCase())) {
            throw new IllegalArgumentException("El correo electrónico ya está registrado.");
        }

        // 3. Generar códigos usando el utilitario
        String claveTemporal = CodigoGeneratorUtil.generarClaveTemporal(10);
        int codigoVerificacion = CodigoGeneratorUtil.generarNumerico(4);

        // 4. Guardar entidad en BD

        Usuario usuario = new Usuario();
        usuario.setUsuarioUsername(dto.cedula().trim());
        usuario.setUsuarioCedula(dto.cedula().trim());
        usuario.setUsuarioNombre(dto.nombre().trim().toUpperCase().trim());
        usuario.setUsuarioEmail(dto.email().trim().toLowerCase());
        usuario.setTipoIdentificacion(dto.tipoIdentificacion());
        usuario.setUsuarioTipo(dto.tipo() != null ? dto.tipo() : TipoUsuario.INTERNO.toString());
        usuario.setUsuarioContrasenia(passwordEncoder.encode(claveTemporal));
        usuario.setCodeVerifica(codigoVerificacion);
        usuario.setUsuarioEstado(Estado.ACTIVO.getDescripcion());
        usuario.setFechaCreacion(LocalDate.now());
        usuario.setFechaCaducaPasword(ZonedDateTime.now().plusDays(1));

        usuarioRepository.save(usuario);

        // 5. Enviar la notificación del evento después de guardar el usuario.
        // Preparar parámetros del correo de bienvenida
        Map<String, String> parametros = Map.of(
                "nombre.usuario", usuario.getUsuarioNombre(),
                "usuario.login", usuario.getUsuarioUsername(),
                "usuario.clave.temporal", claveTemporal,
                "fecha.expiracion", usuario.getFechaCaducaPasword()
                        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
                "url.acceso", URL_APP,
                "anio.actual", String.valueOf(Year.now().getValue())
        );

// Construir solicitud de correo
        EmailRequest emailRequest = EmailRequest.builder()
                .codigoEvento(MailEvento.EVEN_REGISTRO_USUARIO.toString())
                .destinatario(usuario.getUsuarioEmail())
                .parametros(parametros)
                .build();
/*
        emailService.enviarCorreoEvento(emailRequest);
*/
    }

    @Transactional(rollbackFor = Exception.class)
    public void recuperarPassword(RecuperarPasswordDto dto) {
        String usernameLimpio = dto.username().trim();
        String emailLimpio = dto.email().trim().toLowerCase();

        // 1. Consultar usuario por username y correo registrado
        Usuario usuario = usuarioRepository
                .findByUsuarioUsernameAndUsuarioEmailIgnoreCase(usernameLimpio, emailLimpio)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Los datos ingresados no coinciden con ninguna cuenta registrada."
                ));

        // 2. Validar que la cuenta esté activa (ajusta el getter según tu entidad, ej. isActivo() o getEstado())
        if (usuario.getUsuarioEstado().equals(Estado.INACTIVO.toString())) {
            throw new IllegalStateException(
                    "La cuenta se encuentra inactiva. Comuníquese con el administrador."
            );
        }

        // 3. Generar contraseña temporal segura de 10 caracteres
        String passwordTemporal = CodigoGeneratorUtil.generarClaveTemporal(10);

        // 4. Actualizar contraseña encriptada (y marcar cambio obligatorio si tu entidad tiene ese campo)
        usuario.setUsuarioContrasenia(passwordEncoder.encode(passwordTemporal));
        usuario.setFechaCaducaPasword(ZonedDateTime.now().plusDays(1));
        // usuario.setCambioClaveObligatorio(true); // Descomenta si manejas bandera de primer ingreso
        usuarioRepository.save(usuario);

        // Construir solicitud de correo
        Map<String, String> parametros = Map.of(
                "nombre.usuario", usuario.getUsuarioNombre(),
                "usuario.clave.temporal", passwordTemporal,
                "fecha.expiracion", usuario.getFechaCaducaPasword()
                        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
                "url.acceso", URL_APP,
                "anio.actual", String.valueOf(Year.now().getValue())
        );
        // 5. Enviar correo electrónico con la contraseña temporal
        EmailRequest emailRequest = EmailRequest.builder()
                .codigoEvento(MailEvento.EVEN_RECUPERACION_CONTRA.toString())
                .destinatario(usuario.getUsuarioEmail())
                .parametros(parametros)
                .build();
        emailService.enviarCorreoEvento(emailRequest);
    }

    public void enviarCodigoVerificacion2fa(String username, String codigoVerificacion) {
        Usuario usuario = usuarioRepository.findByUsuarioUsername(username)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró el usuario para enviar el código de verificación."
                ));

        Map<String, String> parametros = Map.of(
                "nombre.usuario", usuario.getUsuarioNombre(),
                "codigo.verificacion", codigoVerificacion,
                "tiempo.expiracion", "5 minutos",
                "anio.actual", String.valueOf(Year.now().getValue())
        );

        EmailRequest emailRequest = EmailRequest.builder()
                .codigoEvento(MailEvento.EVEN_CODIGO_VERIFICACION.toString())
                .destinatario(usuario.getUsuarioEmail())
                .parametros(parametros)
                .build();

        emailService.enviarCorreoEvento(emailRequest);
    }
}
