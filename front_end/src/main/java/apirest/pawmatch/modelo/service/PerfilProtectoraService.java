package apirest.pawmatch.modelo.service;

import apirest.pawmatch.modelo.dto.PerfilProtectoraDTO;
import apirest.pawmatch.modelo.entities.PerfilProtectora;
import apirest.pawmatch.modelo.entities.Protectora;
import apirest.pawmatch.modelo.repository.PerfilProtectoraRepository;
import apirest.pawmatch.security.AuthUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class PerfilProtectoraService {

    private final PerfilProtectoraRepository perfilProtectoraRepository;
    private final ProtectoraService protectoraService;


    //MI PERFIL (PROTECTORA)
  
    @Transactional(readOnly = true)
    public PerfilProtectora obtenerMiPerfil() {
        Integer idProtectora = AuthUtils.idProtectora();
        if (idProtectora == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo PROTECTORA");
        }
        return obtenerPorProtectoraOr404(idProtectora);
    }

    @Transactional
    public PerfilProtectora crearOActualizarMiPerfil(PerfilProtectoraDTO dto) {
        Integer idProtectora = AuthUtils.idProtectora();
        if (idProtectora == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo PROTECTORA");
        }
        return crearOActualizar(idProtectora, dto);
    }


    //PERFIL DE UNA PROTECTORA (USER / PUBLICO)

    @Transactional(readOnly = true)
    public PerfilProtectora obtenerPerfilProtectoraPublico(Integer idProtectora) {
        return obtenerPorProtectoraOr404(idProtectora);
    }


    //INTERNOS

    @Transactional(readOnly = true)
    public PerfilProtectora obtenerPorProtectoraOr404(Integer idProtectora) {
        return perfilProtectoraRepository.findByProtectora_IdProtectora(idProtectora)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Perfil de protectora no encontrado"));
    }

    ///Crea el perfil si no existe y lo actualiza.
     
    @Transactional
    public PerfilProtectora crearOActualizar(Integer idProtectora, PerfilProtectoraDTO dto) {
        Protectora protectora = protectoraService.obtenerPorId(idProtectora);

        PerfilProtectora perfil = perfilProtectoraRepository.findByProtectora_IdProtectora(idProtectora)
                .orElseGet(() -> {
                    PerfilProtectora nuevo = new PerfilProtectora();
                    nuevo.setProtectora(protectora);
                    return nuevo;
                });

        perfil.setTelefono(dto.getTelefono());
        perfil.setFoto(dto.getFoto());
        perfil.setDescripcion(dto.getDescripcion());
        perfil.setWeb(dto.getWeb());
        perfil.setDireccion(dto.getDireccion());

        return perfilProtectoraRepository.save(perfil);
    }
}