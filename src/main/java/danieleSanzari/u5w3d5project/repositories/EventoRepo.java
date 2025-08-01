package danieleSanzari.u5w3d5project.repositories;

import danieleSanzari.u5w3d5project.entities.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EventoRepo extends JpaRepository<Evento, UUID> {
}
