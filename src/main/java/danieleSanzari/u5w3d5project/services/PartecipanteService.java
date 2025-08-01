package danieleSanzari.u5w3d5project.services;

import danieleSanzari.u5w3d5project.entities.Partecipante;
import danieleSanzari.u5w3d5project.enums.Ruolo;
import danieleSanzari.u5w3d5project.exceptions.BadRequestException;
import danieleSanzari.u5w3d5project.exceptions.NotFoundException;
import danieleSanzari.u5w3d5project.payloads.NewPartecipanteDTO;
import danieleSanzari.u5w3d5project.repositories.PartecipanteRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PartecipanteService {
    @Autowired
    private PartecipanteRepo partecipanteRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private PasswordEncoder bcrypt;

    public Partecipante save(NewPartecipanteDTO payload) {
        partecipanteRepo.findByEmail(payload.email()).ifPresent(p -> {
            throw new BadRequestException("Email già registrata");
        });

        Partecipante partecipante = new Partecipante(
                payload.nome(),
                payload.cognome(),
                payload.email(),
                bcrypt.encode(payload.password()),
                Ruolo.NON_ORGANIZZATORE // default
        );
        return partecipanteRepo.save(partecipante);
    }

    public Partecipante register(NewPartecipanteDTO dto) {
        if (partecipanteRepo.existsByEmail(dto.email())) {
            throw new BadRequestException("Email già registrata");
        }

        Partecipante p = new Partecipante();
        p.setEmail(dto.email());
        p.setNome(dto.nome());
        p.setCognome(dto.cognome());


        String hashedPassword = passwordEncoder.encode(dto.password());
        p.setPassword(hashedPassword);

        p.setRuolo(Ruolo.NON_ORGANIZZATORE);

        return partecipanteRepo.save(p);
    }

    public Page<Partecipante> findAll(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return partecipanteRepo.findAll(pageable);
    }

    public Partecipante findByUuid(UUID uuid) {
        return partecipanteRepo.findById(uuid).orElseThrow(() -> new NotFoundException(uuid));
    }

    public Partecipante findByEmail(String email) {
        return partecipanteRepo.findByEmail(email).orElseThrow(() -> new NotFoundException("Email non trovata"));
    }

    public Partecipante findByIdAndUpdate(UUID id, NewPartecipanteDTO payload) {
        Partecipante partecipante = findByUuid(id);
        partecipante.setNome(payload.nome());
        partecipante.setCognome(payload.cognome());
        partecipante.setEmail(payload.email());
        partecipante.setPassword(bcrypt.encode(payload.password()));
        return partecipanteRepo.save(partecipante);
    }

    public void findByIdAndDelete(UUID id) {
        Partecipante partecipante = findByUuid(id);
        partecipanteRepo.delete(partecipante);
    }
}
