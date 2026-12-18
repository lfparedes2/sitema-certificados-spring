package com.experto.seguridad.controller.seguridad;

import com.experto.seguridad.dto.seguridad.RecuperarPasswordDto;
import com.experto.seguridad.dto.seguridad.UsuarioRegistroDto;
import com.experto.seguridad.service.seguridad.RegistroUsuarioService;
import com.experto.seguridad.util.AlertaUtil;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private static final String VISTA_LOGIN = "login";
    private static final String VISTA_REGISTRO = "public/registro";
    private static final String FRAGMENTO_FORMULARIO = "public/auth/register :: formularioRegistro";
    private static final String VISTA_RECUPERAR = "public/recuperacion";
    private static final String VISTA_CONSULTA = "public/consulta";


    private final RegistroUsuarioService registroUsuarioService;

    public AuthController(RegistroUsuarioService registroUsuarioService) {
        this.registroUsuarioService = registroUsuarioService;
    }


    @GetMapping("/login")
    public String login() {
        return VISTA_LOGIN;
    }

    @GetMapping("/register")
    public String mostrarFormulario(Model model) {
        if (!model.containsAttribute("usuario")) {
            model.addAttribute("usuario", UsuarioRegistroDto.vacio());
        }
        return VISTA_REGISTRO;
    }


    @PostMapping("/register")
    public String procesarRegistro(
            @Valid @ModelAttribute("usuario") UsuarioRegistroDto usuarioDto,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            AlertaUtil.error(
                    model,
                    "Revisa los datos",
                    "Hay campos que debes corregir.",
                    4000,
                    null
            );
            return VISTA_REGISTRO;
        }

        try {
            registroUsuarioService.registrarUsuario(usuarioDto);

            AlertaUtil.exitoRedirect(
                    redirectAttributes,
                    "¡Registro exitoso!",
                    "Los datos del usuario han sido registrados."
            );
            redirectAttributes.addFlashAttribute("exito", "Usuario registrado con exito.");
            return "redirect:/auth/register";

        } catch (IllegalArgumentException | IllegalStateException e) {
            model.addAttribute("error", e.getMessage());
            return VISTA_REGISTRO;
        }
    }

    @GetMapping("/recover-password")
    public String mostrarFormularioRecuperacion(Model model) {
        if (!model.containsAttribute("recuperacion")) {
            model.addAttribute("recuperacion", RecuperarPasswordDto.vacio());
        }
        return VISTA_RECUPERAR;
    }

    @PostMapping("/recover-password")
    public String procesarRecuperacion(
            @Valid @ModelAttribute("recuperacion") RecuperarPasswordDto recuperacionDto,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            AlertaUtil.error(
                    model,
                    "Revisa los datos",
                    "Hay campos que debes corregir.",
                    4000,
                    null
            );
            return VISTA_RECUPERAR;
        }

        try {
            // Llama aquí a tu servicio de recuperación
            registroUsuarioService.recuperarPassword(recuperacionDto);

            AlertaUtil.exitoRedirect(
                    redirectAttributes,
                    "¡Recuperación enviada!",
                    "Revisa tu correo electrónico para continuar con el proceso."
            );
            redirectAttributes.addFlashAttribute(
                    "exito",
                    "Si los datos ingresados son correctos, recibirás las instrucciones en tu correo."
            );
            return "redirect:/auth/recover-password";

        } catch (IllegalArgumentException | IllegalStateException e) {
            AlertaUtil.error(
                    model,
                    "No se pudo procesar la recuperación de contraseña.",
                    e.getMessage(),
                    5000,
                    null
            );
            model.addAttribute("error", e.getMessage());
            return VISTA_RECUPERAR;
        }
    }

    @GetMapping("/consulta")
    public String mostrarConsultaCertificado(
            @RequestParam(name = "codigo", required = false) String codigo,
            Model model) {

        if (codigo != null && !codigo.isBlank()) {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        model.addAttribute("codigoBuscado", codigo);
        // Más adelante aquí asignarás el resultado de la búsqueda a:
        // model.addAttribute("certificado", resultado);
        return VISTA_CONSULTA;
    }


}
