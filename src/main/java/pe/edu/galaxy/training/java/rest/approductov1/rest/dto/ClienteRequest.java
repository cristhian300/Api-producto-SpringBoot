package pe.edu.galaxy.training.java.rest.approductov1.rest.dto;

import lombok.Data;

@Data
public class ClienteRequest {
    private String razonSocial;
    private String ruc;
    private String direccion;
    private String telefono;
    private String correo;
    private String estado;
}
