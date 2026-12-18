package com.experto.seguridad.controller.solicitudes;

import com.experto.seguridad.dto.seguridad.UsuarioSessionDto;
import com.experto.seguridad.dto.solicitudes.ReversoRequestDto;
import com.experto.seguridad.dto.solicitudes.SolicitudRequestDto;
import com.experto.seguridad.dto.solicitudes.SolicitudResponseDto;
import com.experto.seguridad.service.solicitudes.AnexoStorageService;
import com.experto.seguridad.service.solicitudes.CatalogoSolicitudService;
import com.experto.seguridad.service.solicitudes.SolicitudService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Controller
@RequestMapping("/solicitudes")
@RequiredArgsConstructor
public class SolicitudController {

    private final SolicitudService solicitudService;
    private final CatalogoSolicitudService catalogoSolicitudService;
    private final AnexoStorageService anexoStorageService;

    // 1. HOMÓNIMO / ANTECEDENTES
    @GetMapping("/homonimo")
    public String mostrarFormularioHomonimo(HttpSession session, Model model) {
        UsuarioSessionDto userSession = (UsuarioSessionDto) session.getAttribute("USER_SESSION");
        if (userSession == null) return "redirect:/auth/login";

        prepararModeloFormulario(model, userSession, new SolicitudRequestDto());
        return "dashboard/form-homonimo";
    }

    @PostMapping(value = "/homonimo", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String guardarHomonimo(
            @Valid @ModelAttribute("solicitudForm") SolicitudRequestDto dto,
            BindingResult bindingResult,
            MultipartHttpServletRequest request,
            HttpSession session,
            Model model,
            RedirectAttributes redirectAttributes
    ) {

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        UsuarioSessionDto userSession = (UsuarioSessionDto) session.getAttribute("USER_SESSION");
        if (userSession == null) return "redirect:/auth/login";

        if (bindingResult.hasErrors()) {
            prepararModeloFormulario(model, userSession, dto);
            return "dashboard/form-homonimo";
        }

        try {
            SolicitudResponseDto creada = solicitudService.crearSolicitudHomonimo(
                    dto, extraerArchivos(request), userSession.idUsuario()
            );
            redirectAttributes.addFlashAttribute("mensajeExito", "Solicitud de Homónimo/Antecedentes " + creada.numeroSolicitud() + " registrada.");
            return "redirect:/dashboard";
        } catch (Exception ex) {
            log.error("Error al registrar solicitud homónimo", ex);
            model.addAttribute("mensajeError", ex.getMessage());
            prepararModeloFormulario(model, userSession, dto);
            return "dashboard/form-homonimo";
        }
    }

    // 2. FALLECIDOS
    @GetMapping("/fallecidos")
    public String mostrarFormularioFallecidos(HttpSession session, Model model) {
        UsuarioSessionDto userSession = (UsuarioSessionDto) session.getAttribute("USER_SESSION");
        if (userSession == null) return "redirect:/auth/login";

        prepararModeloFormulario(model, userSession, new SolicitudRequestDto());
        return "dashboard/form-fallecidos";
    }

    @PostMapping(value = "/fallecidos", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String guardarFallecidos(
            @Valid @ModelAttribute("solicitudForm") SolicitudRequestDto dto,
            BindingResult bindingResult,
            MultipartHttpServletRequest request,
            HttpSession session,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        UsuarioSessionDto userSession = (UsuarioSessionDto) session.getAttribute("USER_SESSION");
        if (userSession == null) return "redirect:/auth/login";

        if (bindingResult.hasErrors()) {
            prepararModeloFormulario(model, userSession, dto);
            return "dashboard/form-fallecidos";
        }

        try {
            SolicitudResponseDto creada = solicitudService.crearSolicitudFallecidos(
                    dto, extraerArchivos(request), userSession.idUsuario()
            );
            redirectAttributes.addFlashAttribute("mensajeExito", "Solicitud de Fallecidos " + creada.numeroSolicitud() + " registrada.");
            return "redirect:/dashboard";
        } catch (Exception ex) {
            log.error("Error al registrar solicitud fallecidos", ex);
            model.addAttribute("mensajeError", ex.getMessage());
            prepararModeloFormulario(model, userSession, dto);
            return "dashboard/form-fallecidos";
        }
    }

    // 3. EXCLUSIÓN
    @GetMapping("/exclusion")
    public String mostrarFormularioExclusion(HttpSession session, Model model) {
        UsuarioSessionDto userSession = (UsuarioSessionDto) session.getAttribute("USER_SESSION");
        if (userSession == null) return "redirect:/auth/login";

        prepararModeloFormulario(model, userSession, new SolicitudRequestDto());
        return "dashboard/form-exclusion";
    }

    @PostMapping(value = "/exclusion", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String guardarExclusion(
            @Valid @ModelAttribute("solicitudForm") SolicitudRequestDto dto,
            BindingResult bindingResult,
            MultipartHttpServletRequest request,
            HttpSession session,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        UsuarioSessionDto userSession = (UsuarioSessionDto) session.getAttribute("USER_SESSION");
        if (userSession == null) return "redirect:/auth/login";

        if (bindingResult.hasErrors()) {
            prepararModeloFormulario(model, userSession, dto);
            return "dashboard/form-exclusion";
        }

        try {
            SolicitudResponseDto creada = solicitudService.crearSolicitudExclusion(
                    dto, extraerArchivos(request), userSession.idUsuario()
            );
            redirectAttributes.addFlashAttribute("mensajeExito", "Solicitud de Exclusión " + creada.numeroSolicitud() + " registrada.");
            return "redirect:/dashboard";
        } catch (Exception ex) {
            log.error("Error al registrar solicitud exclusión", ex);
            model.addAttribute("mensajeError", ex.getMessage());
            prepararModeloFormulario(model, userSession, dto);
            return "dashboard/form-exclusion";
        }
    }

    // 4. REVERSO DE SOLICITUD APROBADA
    @PostMapping("/reverso")
    public String reversarSolicitud(
            @Valid @ModelAttribute("reversoForm") ReversoRequestDto dto,
            BindingResult bindingResult,
            HttpSession session,
            RedirectAttributes redirectAttributes
    ) {
        UsuarioSessionDto userSession = (UsuarioSessionDto) session.getAttribute("USER_SESSION");
        if (userSession == null) return "redirect:/auth/login";

        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("mensajeError", bindingResult.getAllErrors().get(0).getDefaultMessage());
            return "redirect:/dashboard";
        }

        try {
            solicitudService.reversarSolicitudAprobada(dto, userSession.idUsuario());
            redirectAttributes.addFlashAttribute("mensajeExito", "La solicitud fue reversada al estado " + dto.getNuevoEstado() + ".");
        } catch (Exception ex) {
            log.error("Error al reversar solicitud {}", dto.getIdSolicitud(), ex);
            redirectAttributes.addFlashAttribute("mensajeError", ex.getMessage());
        }

        return "redirect:/dashboard";
    }

    // 5. DESCARGA SEGURA DE ANEXOS
    @GetMapping("/anexos/{idAnexo}/descargar")
    public ResponseEntity<Resource> descargarAnexo(@PathVariable Integer idAnexo) {
        Resource recurso = anexoStorageService.cargarArchivoComoRecurso(idAnexo);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + recurso.getFilename() + "\"")
                .body(recurso);
    }

    private void prepararModeloFormulario(Model model, UsuarioSessionDto userSession, SolicitudRequestDto form) {
        model.addAttribute("user", userSession);
        model.addAttribute("solicitudForm", form);
        model.addAttribute("catalogos", catalogoSolicitudService.cargarCatalogosFormulario());
    }

    private Map<Integer, MultipartFile> extraerArchivos(MultipartHttpServletRequest multipartRequest) {
        Map<Integer, MultipartFile> archivos = new HashMap<>();
        multipartRequest.getFileMap().forEach((paramName, file) -> {
            if (paramName.startsWith("archivo_") && file != null && !file.isEmpty()) {
                Integer idRequisito = Integer.parseInt(paramName.replace("archivo_", ""));
                archivos.put(idRequisito, file);
            }
        });
        return archivos;
    }
}

