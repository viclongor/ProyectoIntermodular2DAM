package es.vereda.bigintermodularproyect.dto;

import es.vereda.bigintermodularproyect.model.EstadoEnvio;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class EnvioResponse {
    private Long id;
    private String codigoPaquete;
    private String destinatario;
    private String direccion;
    private LocalDate fechaEntrega;
    private EstadoEnvio estado;
    private String observaciones;
    private Long repartidorId;
}
