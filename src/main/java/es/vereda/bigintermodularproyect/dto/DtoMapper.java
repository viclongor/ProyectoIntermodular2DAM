package es.vereda.bigintermodularproyect.dto;

import es.vereda.bigintermodularproyect.model.Envio;
import es.vereda.bigintermodularproyect.model.Repartidor;

import java.util.List;

public final class DtoMapper {

    private DtoMapper() {
    }

    public static RepartidorResponse toResponse(Repartidor repartidor) {
        return new RepartidorResponse(
                repartidor.getId(),
                repartidor.getNombre(),
                repartidor.getUsuario(),
                repartidor.getEmail(),
                repartidor.getTelefono()
        );
    }

    public static List<RepartidorResponse> toRepartidorResponses(List<Repartidor> repartidores) {
        return repartidores.stream().map(DtoMapper::toResponse).toList();
    }

    public static Repartidor toEntity(RepartidorRequest request) {
        Repartidor repartidor = new Repartidor();
        repartidor.setNombre(request.getNombre());
        repartidor.setUsuario(request.getUsuario());
        repartidor.setContrasena(request.getContrasena());
        repartidor.setEmail(request.getEmail());
        repartidor.setTelefono(request.getTelefono());
        return repartidor;
    }

    public static EnvioResponse toResponse(Envio envio) {
        Long repartidorId = envio.getRepartidor() != null ? envio.getRepartidor().getId() : null;
        return new EnvioResponse(
                envio.getId(),
                envio.getCodigoPaquete(),
                envio.getDestinatario(),
                envio.getDireccion(),
                envio.getFechaEntrega(),
                envio.getEstado(),
                envio.getObservaciones(),
                repartidorId
        );
    }

    public static List<EnvioResponse> toEnvioResponses(List<Envio> envios) {
        return envios.stream().map(DtoMapper::toResponse).toList();
    }

    public static Envio toEntity(EnvioRequest request) {
        Envio envio = new Envio();
        envio.setCodigoPaquete(request.getCodigoPaquete());
        envio.setDestinatario(request.getDestinatario());
        envio.setDireccion(request.getDireccion());
        envio.setFechaEntrega(request.getFechaEntrega());
        envio.setEstado(request.getEstado());
        envio.setObservaciones(request.getObservaciones());
        return envio;
    }
}
