package apirest.pawmatch.modelo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import apirest.pawmatch.modelo.entities.Mascota;
import apirest.pawmatch.modelo.enums.TamanoMascota;

import java.util.List;

public interface MascotaRepository extends JpaRepository<Mascota, Integer> {

    List<Mascota> findByProtectora_IdProtectora(Integer idProtectora);

    List<Mascota> findByEspecieIgnoreCase(String especie);

    List<Mascota> findByTamano(TamanoMascota tamano);
}