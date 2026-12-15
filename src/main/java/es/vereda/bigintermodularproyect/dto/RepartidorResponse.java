package es.vereda.bigintermodularproyect.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RepartidorResponse {
    private Long id;
    private String nombre;
    private String usuario;
    private String email;
    private String telefono;
}
