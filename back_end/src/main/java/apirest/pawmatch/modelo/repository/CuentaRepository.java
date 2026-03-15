package apirest.pawmatch.modelo.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import apirest.pawmatch.modelo.entities.Cuenta;

public interface CuentaRepository extends JpaRepository<Cuenta, Integer> {
    Optional<Cuenta> findByCorreo(String correo);
    boolean existsByCorreo(String correo);
}