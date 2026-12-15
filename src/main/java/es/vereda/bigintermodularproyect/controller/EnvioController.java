package es.vereda.bigintermodularproyect.controller;

import es.vereda.bigintermodularproyect.dto.ApiError;
import es.vereda.bigintermodularproyect.dto.DtoMapper;
import es.vereda.bigintermodularproyect.dto.EnvioRequest;
import es.vereda.bigintermodularproyect.dto.EnvioResponse;
import es.vereda.bigintermodularproyect.model.Envio;
import es.vereda.bigintermodularproyect.service.EnvioService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/envios")
@RequiredArgsConstructor
public class EnvioController {
    private final EnvioService envioService;

    @GetMapping
    public List<EnvioResponse> obtenerTodos(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha
    ) {
        if (fecha != null) {
            return DtoMapper.toEnvioResponses(envioService.obtenerPorFecha(fecha));
        }
        return DtoMapper.toEnvioResponses(envioService.obtenerTodos());
    }

    @GetMapping("/hoy")
    public List<EnvioResponse> obtenerDeHoy() {
        return DtoMapper.toEnvioResponses(envioService.obtenerPorFecha(LocalDate.now()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return envioService.obtenerPorId(id)
                .<ResponseEntity<?>>map(e -> ResponseEntity.ok(DtoMapper.toResponse(e)))
                .orElse(ResponseEntity.status(404).body(new ApiError("Envío no encontrado")));
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody EnvioRequest request) {
        if (request.getCodigoPaquete() == null || request.getDestinatario() == null
                || request.getDireccion() == null || request.getFechaEntrega() == null
                || request.getEstado() == null) {
            return ResponseEntity.badRequest().body(new ApiError("Faltan campos obligatorios del envío"));
        }
        try {
            Envio envio = DtoMapper.toEntity(request);
            Envio creado = envioService.crear(envio, request.getRepartidorId());
            return ResponseEntity.ok(DtoMapper.toResponse(creado));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiError(e.getMessage()));
        }
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<?> actualizarEstado(
            @PathVariable Long id,
            @RequestParam String estado
    ) {
        try {
            return envioService.actualizarEstado(id, estado)
                    .<ResponseEntity<?>>map(e -> ResponseEntity.ok(DtoMapper.toResponse(e)))
                    .orElse(ResponseEntity.status(404).body(new ApiError("Envío no encontrado")));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ApiError("Estado no válido. Valores permitidos: PENDIENTE, EN_CAMINO, ENTREGADO, INCIDENCIA"));
        }
    }

    @PutMapping("/{id}/incidencia")
    public ResponseEntity<?> reportarIncidencia(
            @PathVariable Long id,
            @RequestParam(required = false) String observaciones
    ) {
        return envioService.reportarIncidencia(id, observaciones)
                .<ResponseEntity<?>>map(e -> ResponseEntity.ok(DtoMapper.toResponse(e)))
                .orElse(ResponseEntity.status(404).body(new ApiError("Envío no encontrado")));
    }

    @PutMapping("/{id}/asignar")
    public ResponseEntity<?> asignarRepartidor(
            @PathVariable Long id,
            @RequestParam Long repartidorId
    ) {
        try {
            return envioService.asignarRepartidor(id, repartidorId)
                    .<ResponseEntity<?>>map(e -> ResponseEntity.ok(DtoMapper.toResponse(e)))
                    .orElse(ResponseEntity.status(404).body(new ApiError("Envío no encontrado")));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiError(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        if (envioService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(404).body(new ApiError("Envío no encontrado"));
    }
}
