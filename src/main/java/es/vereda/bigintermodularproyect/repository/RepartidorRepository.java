package es.vereda.bigintermodularproyect.repository;

import es.vereda.bigintermodularproyect.model.Repartidor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RepartidorRepository extends JpaRepository<Repartidor, Long> {
    Optional<Repartidor> findByUsuario(String usuario);
}
