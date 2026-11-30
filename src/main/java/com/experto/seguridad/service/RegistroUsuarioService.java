package com.experto.seguridad.service;

import com.experto.seguridad.dto.EmailRequest;
import com.experto.seguridad.dto.UsuarioRegistroDto;
import com.experto.seguridad.enums.Estado;
import com.experto.seguridad.enums.TipoUsuario;
import com.experto.seguridad.model.Usuario;
import com.experto.seguridad.repository.UsuarioRepository;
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

    private final PasswordEncoder passwordEncoder;
    private final UsuarioRepository usuarioRepository;
    private final EmailService emailService;

    public RegistroUsuarioService(PasswordEncoder passwordEncoder, UsuarioRepository usuarioRepository, EmailService emailService) {
        // this.usuarioRepository = usuarioRepository;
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
        String claveTemporal = CodigoGeneratorUtil.generarClaveTemporal(8);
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
                "fecha.expiracion", usuario.getFechaCaducaPasword()
                        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
                "url.acceso", "http://localhost:8080",
                "anio.actual", String.valueOf(Year.now().getValue())
        );

// Construir solicitud de correo
        EmailRequest emailRequest = EmailRequest.builder()
                .codigoEvento("BIENVENIDA_USUARIO")
                .destinatario(usuario.getUsuarioEmail())
                .parametros(parametros)
                .build();

// Enviar notificación
        emailService.enviarCorreoEvento(emailRequest);
    }


}
