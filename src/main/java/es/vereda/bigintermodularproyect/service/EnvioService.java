package es.vereda.bigintermodularproyect.service;

import es.vereda.bigintermodularproyect.model.Envio;
import es.vereda.bigintermodularproyect.model.EstadoEnvio;
import es.vereda.bigintermodularproyect.model.Repartidor;
import es.vereda.bigintermodularproyect.repository.EnvioRepository;
import es.vereda.bigintermodularproyect.repository.RepartidorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EnvioService {

    private final EnvioRepository envioRepository;
    private final RepartidorRepository repartidorRepository;

    public List<Envio> obtenerTodos() {
        return envioRepository.findAll();
    }

    public Optional<Envio> obtenerPorId(Long id) {
        return envioRepository.findById(id);
    }

    public Envio crear(Envio envio) {
        envio.setId(null);
        return envioRepository.save(envio);
    }

    public Optional<Envio> actualizarEstado(Long id, String nuevoEstado) {
        return envioRepository.findById(id).map(envio -> {
            envio.setEstado(EstadoEnvio.valueOf(nuevoEstado.toUpperCase()));
            return envioRepository.save(envio);
        });
    }

    public Optional<Envio> asignarRepartidor(Long envioId, Long repartidorId) {
        return envioRepository.findById(envioId).map(envio -> {
            Repartidor repartidor = repartidorRepository.findById(repartidorId)
                    .orElseThrow(() -> new RuntimeException("Repartidor no encontrado"));

            envio.setRepartidor(repartidor);
            return envioRepository.save(envio);
        });
    }

    public boolean eliminar(Long id) {
        if (envioRepository.existsById(id)) {
            envioRepository.deleteById(id);
            return true;
        }
        return false;
    }

}