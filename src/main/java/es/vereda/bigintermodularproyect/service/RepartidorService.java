package es.vereda.bigintermodularproyect.service;

import es.vereda.bigintermodularproyect.model.Repartidor;
import es.vereda.bigintermodularproyect.repository.RepartidorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RepartidorService {

    private final RepartidorRepository repartidorRepository;

    public List<Repartidor> obtenerTodos() {
        return repartidorRepository.findAll();
    }

    public Optional<Repartidor> obtenerPorId(Long id) {
        return repartidorRepository.findById(id);
    }

    public Repartidor crear(Repartidor repartidor) {
        repartidor.setId(null);
        return repartidorRepository.save(repartidor);
    }

    public Optional<Repartidor> autenticar(String usuario, String contrasena) {
        return repartidorRepository.findByUsuario(usuario)
                .filter(r -> r.getContrasena().equals(contrasena));
    }

    public boolean eliminar(Long id) {
        if (repartidorRepository.existsById(id)) {
            repartidorRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
