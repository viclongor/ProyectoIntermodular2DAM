package es.vereda.bigintermodularproyect.dto;

import es.vereda.bigintermodularproyect.model.EstadoEnvio;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class EnvioRequest {
    private String codigoPaquete;
    private String destinatario;
    private String direccion;
    private LocalDate fechaEntrega;
    private EstadoEnvio estado;
    private String observaciones;
    private Long repartidorId;
}
