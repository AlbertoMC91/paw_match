package apirest.pawmatch.modelo.service;

import apirest.pawmatch.modelo.entities.Protectora;
import apirest.pawmatch.modelo.repository.ProtectoraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
public class ProtectoraService {

    private final ProtectoraRepository protectoraRepository;

    //Obtiene una protectora por ID
    public Protectora obtenerPorId(Integer idProtectora) {
        return protectoraRepository.findById(idProtectora)
                .orElseThrow(() ->
                        new ResponseStatusException(NOT_FOUND, "Protectora no encontrada")
                );
    }

    //Lista todas las protectoras
    public List<Protectora> listarTodas() {
        return protectoraRepository.findAll();
    }
}