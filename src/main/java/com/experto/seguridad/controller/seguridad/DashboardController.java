package com.experto.seguridad.controller.seguridad;

import com.experto.seguridad.dto.seguridad.UsuarioSessionDto;
import com.experto.seguridad.dto.solicitudes.ReversoRequestDto;
import com.experto.seguridad.enums.EstadoSolicitudEnum;
import com.experto.seguridad.service.solicitudes.SolicitudService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import tools.jackson.databind.ObjectMapper;

@Controller
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final SolicitudService solicitudService;

    @GetMapping
    public String viewDashboard(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            HttpSession session,
            Model model
    ) {
        UsuarioSessionDto userSession = (UsuarioSessionDto) session.getAttribute("USER_SESSION");
        if (userSession == null) {
            return "redirect:/auth/login";
        }

        try {
            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(userSession);
            System.out.println("=== DATOS DE USER SESSION ===");
            System.out.println(json);
            System.out.println("=============================");
        } catch (Exception e) {
            System.err.println("Error al imprimir userSession: " + e.getMessage());
        }

        model.addAttribute("user", userSession);
        cargarDatosSolicitudes(model, userSession.idUsuario(), page, size);
        return "dashboard";
    }

    @GetMapping("/accesoDenegado")
    public String accesoDenegado(HttpSession session, Model model) {
        UsuarioSessionDto userSession = (UsuarioSessionDto) session.getAttribute("USER_SESSION");
        if (userSession == null) {
            return "redirect:/auth/login";
        }
        model.addAttribute("user", userSession);
        return "dashboard/accesoDenegado";
    }

    @GetMapping("/usuarios")
    public String viewUsuarios(HttpSession session, Model model) {
        UsuarioSessionDto userSession = (UsuarioSessionDto) session.getAttribute("USER_SESSION");
        if (userSession == null) {
            return "redirect:/auth/login";
        }

        boolean hasAccess = userSession.menus().stream()
                .anyMatch(menu -> "/dashboard/usuarios".equalsIgnoreCase(menu.accion()));

        if (!hasAccess) {
            model.addAttribute("errorStatus", "403 - No Autorizado");
            model.addAttribute("errorMessage", "Tu rol no tiene acceso asignado a la ruta: /dashboard/usuarios");
            model.addAttribute("user", userSession);
            cargarDatosSolicitudes(model, userSession.idUsuario(), 0, 10);
            return "dashboard";
        }

        model.addAttribute("user", userSession);
        return "dashboard/usuarios";
    }

    @GetMapping("/**")
    public String handleDynamicPages(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            HttpServletRequest request,
            HttpSession session,
            Model model
    ) {
        UsuarioSessionDto userSession = (UsuarioSessionDto) session.getAttribute("USER_SESSION");
        if (userSession == null) return "redirect:/auth/login";

        String currentUri = request.getRequestURI();

        boolean hasAccess = userSession.menus().stream()
                .anyMatch(menu -> currentUri.equalsIgnoreCase(menu.accion()));

        if (!hasAccess) {
            model.addAttribute("errorStatus", "403 - No Autorizado");
            model.addAttribute("errorMessage", "Tu rol no tiene acceso asignado a la ruta: " + currentUri);
            model.addAttribute("user", userSession);
            cargarDatosSolicitudes(model, userSession.idUsuario(), 0, 10);
            return "dashboard";
        }

        model.addAttribute("user", userSession);
        cargarDatosSolicitudes(model, userSession.idUsuario(), page, size);
        return "dashboard";
    }

    private void cargarDatosSolicitudes(Model model, Long idUsuario, int page, int size) {
        model.addAttribute("paginaSolicitudes", solicitudService.listarPorUsuarioPaginado(idUsuario, page, size));
        model.addAttribute("reversoForm", new ReversoRequestDto());
        model.addAttribute("estados", EstadoSolicitudEnum.values());
    }
}
