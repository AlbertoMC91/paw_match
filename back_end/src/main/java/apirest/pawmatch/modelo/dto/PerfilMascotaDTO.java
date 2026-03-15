package apirest.pawmatch.modelo.dto;

import lombok.Data;

@Data
public class PerfilMascotaDTO {
    private String historia;
    private Boolean vacunado;
    private Boolean esterilizado;
    private String requisitosAdopcion;
    private Boolean sociableConPerros;
    private Boolean sociableConGatos;
    private Boolean sociableConNinos;
}