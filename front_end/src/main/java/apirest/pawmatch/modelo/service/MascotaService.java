package apirest.pawmatch.modelo.service;

import apirest.pawmatch.modelo.dto.MascotaCreateRequest;
import apirest.pawmatch.modelo.dto.MascotaDTO;
import apirest.pawmatch.modelo.dto.MascotaResponseDTO;
import apirest.pawmatch.modelo.entities.Mascota;
import apirest.pawmatch.modelo.entities.Protectora;
import apirest.pawmatch.modelo.repository.MascotaRepository;
import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.http.HttpStatus.FORBIDDEN;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
public class MascotaService {

    private final MascotaRepository mascotaRepository;
    private final ProtectoraService protectoraService;


    //JWT
    private Claims claims() {
        return (Claims) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();
    }

    private Integer idProtectoraFromJwt() {
        return claims().get("idProtectora", Integer.class);
    }


    // CRUD
    public Mascota crearMascota(MascotaCreateRequest req) {

        Integer idProtectora = idProtectoraFromJwt();

        if (idProtectora == null) {
            throw new ResponseStatusException(
                    FORBIDDEN,
                    "Solo una protectora puede crear mascotas"
            );
        }

        Protectora protectora = protectoraService.obtenerPorId(idProtectora);

        Mascota mascota = new Mascota();
        mascota.setProtectora(protectora);
        mascota.setNombre(req.getNombre());
        mascota.setEspecie(req.getEspecie());
        mascota.setEdad(req.getEdad());
        mascota.setTamano(req.getTamano());
        mascota.setDescripcion(req.getDescripcion());
        mascota.setFoto(req.getFoto());
        mascota.setLatitud(req.getLatitud());
        mascota.setLongitud(req.getLongitud());

        return mascotaRepository.save(mascota);
    }

    public Mascota obtenerPorId(Integer idMascota) {
        return mascotaRepository.findById(idMascota)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                NOT_FOUND,
                                "Mascota no encontrada"
                        )
                );
    }

    public List<Mascota> listarTodas() {
        return mascotaRepository.findAll();
    }

    public List<Mascota> listarPorProtectora(Integer idProtectora) {
        return mascotaRepository.findByProtectora_IdProtectora(idProtectora);
    }

    public Mascota actualizarMascota(Integer idMascota, MascotaDTO dto) {

        Mascota mascota = obtenerPorId(idMascota);
        Integer idProtectora = idProtectoraFromJwt();

        if (idProtectora == null ||
                !mascota.getProtectora().getIdProtectora().equals(idProtectora)) {

            throw new ResponseStatusException(
                    FORBIDDEN,
                    "No autorizado para modificar esta mascota"
            );
        }

        mascota.setNombre(dto.getNombre());
        mascota.setEspecie(dto.getEspecie());
        mascota.setEdad(dto.getEdad());
        mascota.setTamano(dto.getTamano());
        mascota.setDescripcion(dto.getDescripcion());
        mascota.setFoto(dto.getFoto());
        mascota.setLatitud(dto.getLatitud());
        mascota.setLongitud(dto.getLongitud());

        return mascotaRepository.save(mascota);
    }

    public void eliminarMascota(Integer idMascota) {

        Mascota mascota = obtenerPorId(idMascota);
        Integer idProtectora = idProtectoraFromJwt();

        if (idProtectora == null ||
                !mascota.getProtectora().getIdProtectora().equals(idProtectora)) {

            throw new ResponseStatusException(
                    FORBIDDEN,
                    "No autorizado para eliminar esta mascota"
            );
        }

        mascotaRepository.delete(mascota);
    }


    // BÚSQUEDA
    public List<Mascota> buscarCercanas(double lat, double lon, double radioKm) {
        return mascotaRepository.findAll().stream()
                .filter(m -> m.getLatitud() != null && m.getLongitud() != null)
                .filter(m -> distanciaKm(lat, lon, m.getLatitud(), m.getLongitud()) <= radioKm)
                .sorted(Comparator.comparingDouble(
                        m -> distanciaKm(lat, lon, m.getLatitud(), m.getLongitud())
                ))
                .collect(Collectors.toList());
    }

    // Haversine
    private double distanciaKm(double lat1, double lon1, double lat2, double lon2) {
        final double R = 6371.0;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }

    
    // DTOs (RESPUESTA REST)
    private MascotaResponseDTO toDto(Mascota m) {
        return new MascotaResponseDTO(
                m.getIdMascota(),
                m.getProtectora().getIdProtectora(),
                m.getProtectora().getNombre(),
                m.getNombre(),
                m.getEspecie(),
                m.getEdad(),
                m.getTamano(),
                m.getDescripcion(),
                m.getFoto(),
                m.getLatitud(),
                m.getLongitud()
        );
    }

    public List<MascotaResponseDTO> listarTodasDto() {
        return listarTodas().stream().map(this::toDto).collect(Collectors.toList());
    }

    public MascotaResponseDTO obtenerPorIdDto(Integer idMascota) {
        return toDto(obtenerPorId(idMascota));
    }

    public List<MascotaResponseDTO> listarPorProtectoraDto(Integer idProtectora) {
        return listarPorProtectora(idProtectora)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<MascotaResponseDTO> buscarCercanasDto(double lat, double lon, double radioKm) {
        return buscarCercanas(lat, lon, radioKm)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}