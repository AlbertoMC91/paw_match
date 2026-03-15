package apirest.pawmatch.modelo.service;

import apirest.pawmatch.modelo.dto.PerfilMascotaDTO;
import apirest.pawmatch.modelo.dto.PerfilMascotaResponseDTO;
import apirest.pawmatch.modelo.entities.Mascota;
import apirest.pawmatch.modelo.entities.PerfilMascota;
import apirest.pawmatch.modelo.repository.PerfilMascotaRepository;
import apirest.pawmatch.security.AuthUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class PerfilMascotaService {

    private final PerfilMascotaRepository perfilMascotaRepository;
    private final MascotaService mascotaService;

    private PerfilMascotaResponseDTO toDto(PerfilMascota p) {
        return new PerfilMascotaResponseDTO(
                p.getIdPerfil(),
                p.getMascota().getIdMascota(),
                p.getHistoria(),
                p.getVacunado(),
                p.getEsterilizado(),
                p.getRequisitosAdopcion(),
                p.getSociableConPerros(),
                p.getSociableConGatos(),
                p.getSociableConNinos()
        );
    }

    private void validarQueSoyDuenoDeMascota(Mascota mascota) {
        Integer idProtectora = AuthUtils.idProtectora();
        if (idProtectora == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo PROTECTORA");
        }
        Integer owner = mascota.getProtectora().getIdProtectora();
        if (!owner.equals(idProtectora)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No puedes modificar el perfil de esta mascota");
        }
    }

    //Público: ver perfil (si no existe, 404)
    @Transactional(readOnly = true)
    public PerfilMascotaResponseDTO obtenerPorMascota(Integer idMascota) {
        PerfilMascota perfil = perfilMascotaRepository.findByMascota_IdMascota(idMascota)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Perfil de mascota no encontrado"));
        return toDto(perfil);
    }

    //Solo PROTECTORA y solo si la mascota es suya: crear o actualizar
    @Transactional
    public PerfilMascotaResponseDTO crearOActualizar(Integer idMascota, PerfilMascotaDTO dto) {
        Mascota mascota = mascotaService.obtenerPorId(idMascota);
        validarQueSoyDuenoDeMascota(mascota);

        PerfilMascota perfil = perfilMascotaRepository.findByMascota_IdMascota(idMascota)
                .orElseGet(() -> {
                    PerfilMascota nuevo = new PerfilMascota();
                    nuevo.setMascota(mascota);
                    return nuevo;
                });

        perfil.setHistoria(dto.getHistoria());
        perfil.setVacunado(dto.getVacunado());
        perfil.setEsterilizado(dto.getEsterilizado());
        perfil.setRequisitosAdopcion(dto.getRequisitosAdopcion());
        perfil.setSociableConPerros(dto.getSociableConPerros());
        perfil.setSociableConGatos(dto.getSociableConGatos());
        perfil.setSociableConNinos(dto.getSociableConNinos());

        PerfilMascota guardado = perfilMascotaRepository.save(perfil);
        return toDto(guardado);
    }
}