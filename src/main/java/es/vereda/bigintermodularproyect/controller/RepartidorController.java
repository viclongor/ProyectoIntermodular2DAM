package es.vereda.bigintermodularproyect.controller;

import es.vereda.bigintermodularproyect.dto.*;
import es.vereda.bigintermodularproyect.model.Repartidor;
import es.vereda.bigintermodularproyect.service.EnvioService;
import es.vereda.bigintermodularproyect.service.RepartidorService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/repartidores")
@RequiredArgsConstructor
public class RepartidorController {

    private final RepartidorService repartidorService;
    private final EnvioService envioService;

    @GetMapping
    public List<RepartidorResponse> obtenerTodos() {
        return DtoMapper.toRepartidorResponses(repartidorService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return repartidorService.obtenerPorId(id)
                .<ResponseEntity<?>>map(r -> ResponseEntity.ok(DtoMapper.toResponse(r)))
                .orElse(ResponseEntity.status(404).body(new ApiError("Repartidor no encontrado")));
    }

    @GetMapping("/{id}/envios")
    public ResponseEntity<?> obtenerEnviosDeRepartidor(
            @PathVariable Long id,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha
    ) {
        if (repartidorService.obtenerPorId(id).isEmpty()) {
            return ResponseEntity.status(404).body(new ApiError("Repartidor no encontrado"));
        }
        if (fecha != null) {
            return ResponseEntity.ok(DtoMapper.toEnvioResponses(envioService.obtenerPorRepartidorYFecha(id, fecha)));
        }
        return ResponseEntity.ok(DtoMapper.toEnvioResponses(envioService.obtenerPorRepartidor(id)));
    }

    @GetMapping("/{id}/envios/hoy")
    public ResponseEntity<?> obtenerEnviosDeHoy(@PathVariable Long id) {
        if (repartidorService.obtenerPorId(id).isEmpty()) {
            return ResponseEntity.status(404).body(new ApiError("Repartidor no encontrado"));
        }
        return ResponseEntity.ok(DtoMapper.toEnvioResponses(envioService.obtenerPorRepartidorYFecha(id, LocalDate.now())));
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody RepartidorRequest request) {
        if (request.getNombre() == null || request.getUsuario() == null || request.getContrasena() == null
                || request.getEmail() == null || request.getTelefono() == null) {
            return ResponseEntity.badRequest().body(new ApiError("Faltan campos obligatorios del repartidor"));
        }
        Repartidor repartidor = DtoMapper.toEntity(request);
        Repartidor creado = repartidorService.crear(repartidor);
        return ResponseEntity.ok(DtoMapper.toResponse(creado));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        if (loginRequest.getUsuario() == null || loginRequest.getContrasena() == null) {
            return ResponseEntity.badRequest().body(new ApiError("Usuario y contraseña son obligatorios"));
        }
        return repartidorService.autenticar(loginRequest.getUsuario(), loginRequest.getContrasena())
                .<ResponseEntity<?>>map(r -> ResponseEntity.ok(DtoMapper.toResponse(r)))
                .orElse(ResponseEntity.status(401).body(new ApiError("Credenciales incorrectas")));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        if (repartidorService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(404).body(new ApiError("Repartidor no encontrado"));
    }
}
