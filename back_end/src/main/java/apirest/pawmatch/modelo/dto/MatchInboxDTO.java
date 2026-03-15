package apirest.pawmatch.modelo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class MatchInboxDTO {
    private Integer idMatch;
    private LocalDateTime fechaMatch;

    private Integer idMascota;
    private String nombreMascota;
    private String fotoMascota;

    // Para la protectora (ver qué usuario es). Para user se rellena igualmente.
    private Integer idUsuario;
    private String nombreUsuario;

    private String ultimoTexto;
    private LocalDateTime ultimaFecha;
    private long noLeidos;
}