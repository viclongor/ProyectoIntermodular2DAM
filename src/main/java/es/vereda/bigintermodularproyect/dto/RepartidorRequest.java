package es.vereda.bigintermodularproyect.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RepartidorRequest {
    private String nombre;
    private String usuario;
    private String contrasena;
    private String email;
    private String telefono;
}
