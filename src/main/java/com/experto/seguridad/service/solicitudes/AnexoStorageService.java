package com.experto.seguridad.service.solicitudes;

import com.experto.seguridad.model.solicitudes.Anexos;
import com.experto.seguridad.model.solicitudes.Requisitos;
import com.experto.seguridad.model.solicitudes.Solicitud;
import com.experto.seguridad.repository.solicitudes.AnexosRepository;
import com.experto.seguridad.repository.solicitudes.RequisitosRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AnexoStorageService {

    private final AnexosRepository anexosRepository;
    private final RequisitosRepository requisitosRepository;

    @Value("${app.solicitudes.anexos.ruta-base}")
    private String rutaBase;

    @Transactional
    public Anexos guardarAnexo(Solicitud solicitud, Integer idRequisito, MultipartFile archivo) {
        if (archivo == null || archivo.isEmpty()) {
            throw new IllegalArgumentException("El archivo adjunto está vacío.");
        }

        Requisitos requisito = requisitosRepository.findById(idRequisito)
                .orElseThrow(() -> new IllegalArgumentException("Requisito no encontrado: " + idRequisito));

        String nombreOriginal = StringUtils.cleanPath(
                archivo.getOriginalFilename() != null ? archivo.getOriginalFilename() : "documento.pdf"
        );
        String extension = "";
        int puntoIdx = nombreOriginal.lastIndexOf('.');
        if (puntoIdx > 0) {
            extension = nombreOriginal.substring(puntoIdx).toLowerCase();
        }

        String nombreAleatorio = UUID.randomUUID() + extension;
        String subCarpeta = LocalDate.now().getYear() + "/" + solicitud.getNumeroSolicitud();

        try {
            Path directorioBase = Paths.get(rutaBase).toAbsolutePath().normalize();
            Path directorioDestino = directorioBase.resolve(subCarpeta).normalize();

            if (!directorioDestino.startsWith(directorioBase)) {
                throw new SecurityException("Ruta de destino inválida fuera del directorio permitido.");
            }

            Files.createDirectories(directorioDestino);
            Path archivoDestino = directorioDestino.resolve(nombreAleatorio).normalize();

            Files.copy(archivo.getInputStream(), archivoDestino, StandardCopyOption.REPLACE_EXISTING);

            String rutaRelativa = subCarpeta.length() > 60 ? subCarpeta.substring(0, 60) : subCarpeta;
            String nombreFinal = nombreAleatorio.length() > 60 ? nombreAleatorio.substring(0, 60) : nombreAleatorio;

            Anexos anexo = Anexos.builder()
                    .solicitud(solicitud)
                    .requisito(requisito)
                    .nombreAleatorio(nombreFinal)
                    .ruta(rutaRelativa)
                    .build();

            return anexosRepository.save(anexo);

        } catch (IOException ex) {
            log.error("Error al guardar archivo físico para solicitud {}", solicitud.getNumeroSolicitud(), ex);
            throw new RuntimeException("No se pudo almacenar el archivo en el servidor.", ex);
        }
    }

    public Resource cargarArchivoComoRecurso(Integer idAnexo) {
        Anexos anexo = anexosRepository.findById(idAnexo)
                .orElseThrow(() -> new IllegalArgumentException("Anexo no encontrado: " + idAnexo));

        try {
            Path directorioBase = Paths.get(rutaBase).toAbsolutePath().normalize();
            Path rutaArchivo = directorioBase.resolve(anexo.getRuta()).resolve(anexo.getNombreAleatorio()).normalize();

            if (!rutaArchivo.startsWith(directorioBase)) {
                throw new SecurityException("Acceso denegado a la ruta del archivo.");
            }

            Resource resource = new UrlResource(rutaArchivo.toUri());
            if (resource.exists() && resource.isReadable()) {
                return resource;
            }
            throw new RuntimeException("El archivo físico no existe o no es legible.");
        } catch (MalformedURLException ex) {
            throw new RuntimeException("Error en la ruta del archivo.", ex);
        }
    }
}
