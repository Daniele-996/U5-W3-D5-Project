package danieleSanzari.u5w3d5project.services;

import danieleSanzari.u5w3d5project.entities.Evento;
import danieleSanzari.u5w3d5project.entities.Partecipante;
import danieleSanzari.u5w3d5project.enums.Ruolo;
import danieleSanzari.u5w3d5project.exceptions.BadRequestException;
import danieleSanzari.u5w3d5project.exceptions.NotFoundException;
import danieleSanzari.u5w3d5project.repositories.EventoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EventoService {

    @Autowired
    private EventoRepo eventoRepo;

    @Autowired
    private PartecipanteService partecipanteService;

    public Evento creaEvento(Evento evento, Partecipante organizzatore) {
        if (organizzatore.getRuolo() != Ruolo.ORGANIZZATORE) {
            throw new BadRequestException("Solo gli organizzatori possono creare eventi.");
        }
        evento.setOrganizzatore(organizzatore);
        return eventoRepo.save(evento);
    }

    public Evento aggiornaEvento(UUID id, Evento updated, Partecipante user) {
        Evento evento = getById(id);
        if (!evento.getOrganizzatore().getUuid().equals(user.getUuid())) {
            throw new BadRequestException("Puoi modificare solo gli eventi che organizzi.");
        }
        evento.setTitolo(updated.getTitolo());
        evento.setDescrizione(updated.getDescrizione());
        evento.setData(updated.getData());
        evento.setLuogo(updated.getLuogo());
        evento.setPostiDisponibili(updated.getPostiDisponibili());
        return eventoRepo.save(evento);
    }

    public void eliminaEvento(UUID id, Partecipante user) {
        Evento evento = getById(id);
        if (!evento.getOrganizzatore().getUuid().equals(user.getUuid())) {
            throw new BadRequestException("Puoi eliminare solo gli eventi che organizzi.");
        }
        eventoRepo.delete(evento);
    }

    public Evento prenota(UUID eventoId, Partecipante partecipante) {
        Evento evento = getById(eventoId);

        if (partecipante.getRuolo() == Ruolo.ORGANIZZATORE) {
            throw new BadRequestException("Gli organizzatori non possono prenotarsi.");
        }
        if (evento.getPartecipantiPrenotati().contains(partecipante)) {
            throw new BadRequestException("Sei già prenotato.");
        }
        if (evento.getPostiDisponibili() <= 0) {
            throw new BadRequestException("Posti esauriti.");
        }

        evento.getPartecipantiPrenotati().add(partecipante);
        evento.setPostiDisponibili(evento.getPostiDisponibili() - 1);
        return eventoRepo.save(evento);
    }

    public Evento getById(UUID id) {
        return eventoRepo.findById(id).orElseThrow(() -> new NotFoundException("Evento non trovato."));
    }

    public List<Evento> getAll() {
        return eventoRepo.findAll();
    }
}
