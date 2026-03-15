package apirest.pawmatch.modelo.repository;

import apirest.pawmatch.modelo.entities.Mensaje;
import apirest.pawmatch.modelo.enums.EmisorMensaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface MensajeRepository extends JpaRepository<Mensaje, Integer> {

    //Chat completo (orden cronológico)
    List<Mensaje> findByMatch_IdMatchOrderByFechaEnvioAsc(Integer idMatch);

    //Último mensaje (para inbox)
    Optional<Mensaje> findTop1ByMatch_IdMatchOrderByFechaEnvioDesc(Integer idMatch);

    //Total mensajes de un match
    long countByMatch_IdMatch(Integer idMatch);

    //No leídos de un match (útil para badges)
    long countByMatch_IdMatchAndLeidoFalse(Integer idMatch);

    //No leídos del emisor X (si el emisor fue USER => no leídos para PROTECTORA)
    long countByMatch_IdMatchAndLeidoFalseAndEmisor(Integer idMatch, EmisorMensaje emisor);

    //Últimos 50 mensajes (desc)
    List<Mensaje> findTop50ByMatch_IdMatchOrderByFechaEnvioDesc(Integer idMatch);

    //Marcar como leído todos los mensajes del otro
    @Modifying
    void deleteByMatch_IdMatch(Integer idMatch);

    @Modifying
    @Query("""
        update Mensaje m
        set m.leido = true
        where m.match.idMatch = :idMatch
          and m.leido = false
          and m.emisor <> :miEmisor
    """)
    int marcarComoLeidosDelOtro(@Param("idMatch") Integer idMatch,
                                @Param("miEmisor") EmisorMensaje miEmisor);
}