package es.vereda.bigintermodularproyect.controller;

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
    public List<Envio> obtenerTodos(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha
    ) {
        if (fecha != null) {
            return envioService.obtenerPorFecha(fecha);
        }
        return envioService.obtenerTodos();
    }

    @GetMapping("/hoy")
    public List<Envio> obtenerDeHoy() {
        return envioService.obtenerPorFecha(LocalDate.now());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Envio> obtenerPorId(@PathVariable Long id) {
        return envioService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Envio crear(@RequestBody Envio envio) {
        return envioService.crear(envio);
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<Envio> actualizarEstado(
            @PathVariable Long id,
            @RequestParam String estado
    ) {
        return envioService.actualizarEstado(id, estado)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/incidencia")
    public ResponseEntity<Envio> reportarIncidencia(
            @PathVariable Long id,
            @RequestParam(required = false) String observaciones
    ) {
        return envioService.reportarIncidencia(id, observaciones)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/asignar")
    public ResponseEntity<Envio> asignarRepartidor(
            @PathVariable Long id,
            @RequestParam Long repartidorId
    ) {
        try {
            return envioService.asignarRepartidor(id, repartidorId)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return envioService.eliminar(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}