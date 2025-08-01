package danieleSanzari.u5w3d5project.repositories;

import danieleSanzari.u5w3d5project.entities.Partecipante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface PartecipanteRepo extends JpaRepository<Partecipante, UUID> {
    boolean existsByEmail(String email);

    Optional<Partecipante> findByEmail(String email);
}
