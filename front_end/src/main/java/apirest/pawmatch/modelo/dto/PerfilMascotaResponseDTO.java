package apirest.pawmatch.modelo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PerfilMascotaResponseDTO {
    private Integer idPerfil;
    private Integer idMascota;

    private String historia;
    private Boolean vacunado;
    private Boolean esterilizado;
    private String requisitosAdopcion;

    private Boolean sociableConPerros;
    private Boolean sociableConGatos;
    private Boolean sociableConNinos;
}