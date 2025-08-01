package danieleSanzari.u5w3d5project.controllers;

import danieleSanzari.u5w3d5project.entities.Evento;
import danieleSanzari.u5w3d5project.entities.Partecipante;
import danieleSanzari.u5w3d5project.services.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/eventi")
public class EventoController {

    @Autowired
    private EventoService eventoService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Evento> getAll() {
        return eventoService.getAll();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Evento getById(@PathVariable UUID id) {
        return eventoService.getById(id);
    }


    @PostMapping
    @PreAuthorize("hasRole('ORGANIZZATORE')")
    @ResponseStatus(HttpStatus.CREATED)
    public Evento creaEvento(@RequestBody Evento evento, @Validated Partecipante organizzatore) {
        return eventoService.creaEvento(evento, organizzatore);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ORGANIZZATORE')")
    @ResponseStatus(HttpStatus.OK)
    public Evento aggiornaEvento(@PathVariable UUID id,
                                 @RequestBody Evento evento,
                                 @Validated Partecipante user) {
        return eventoService.aggiornaEvento(id, evento, user);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ORGANIZZATORE')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminaEvento(@PathVariable UUID id, @Validated Partecipante user) {
        eventoService.eliminaEvento(id, user);
    }

    @PutMapping("/{id}/prenota")
    @ResponseStatus(HttpStatus.OK)
    public Evento prenota(@PathVariable UUID id, @Validated Partecipante user) {
        return eventoService.prenota(id, user);
    }
}
