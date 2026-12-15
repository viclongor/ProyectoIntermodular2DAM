package es.vereda.bigintermodularproyect.repository;


import es.vereda.bigintermodularproyect.model.Envio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface EnvioRepository extends JpaRepository<Envio, Long> {
    List<Envio> findByFechaEntrega(LocalDate fechaEntrega);

    List<Envio> findByRepartidorId(Long repartidorId);

    List<Envio> findByRepartidorIdAndFechaEntrega(Long repartidorId, LocalDate fechaEntrega);
}