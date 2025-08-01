package danieleSanzari.u5w3d5project.controllers;

import danieleSanzari.u5w3d5project.entities.Partecipante;
import danieleSanzari.u5w3d5project.payloads.NewPartecipanteDTO;
import danieleSanzari.u5w3d5project.payloads.NewPartecipanteResponseDTO;
import danieleSanzari.u5w3d5project.services.PartecipanteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/partecipanti")
public class PartecipanteController {

    @Autowired
    private PartecipanteService partecipanteService;


    @GetMapping("/me")
    @ResponseStatus(HttpStatus.OK)
    public NewPartecipanteResponseDTO getOwnProfile(@Validated Partecipante currentUser) {
        return new NewPartecipanteResponseDTO(currentUser.getUuid());
    }


    @DeleteMapping("/me")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteOwnProfile(@Validated Partecipante currentUser) {
        partecipanteService.findByIdAndDelete(currentUser.getUuid());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAuthority('ORGANIZZATORE')")
    public NewPartecipanteResponseDTO save(@RequestBody @Validated NewPartecipanteDTO payload, BindingResult validationResult) {
        if (validationResult.hasErrors()) {
            String errors = validationResult.getAllErrors().stream()
                    .map(e -> e.getDefaultMessage())
                    .collect(Collectors.joining(", "));
            throw new IllegalArgumentException("Validation failed: " + errors);
        }
        return new NewPartecipanteResponseDTO(partecipanteService.save(payload).getUuid());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ORGANIZZATORE')")
    @ResponseStatus(HttpStatus.OK)
    public NewPartecipanteResponseDTO getById(@PathVariable UUID id) {
        return new NewPartecipanteResponseDTO(partecipanteService.findByUuid(id).getUuid());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ORGANIZZATORE')")
    @ResponseStatus(HttpStatus.OK)
    public NewPartecipanteResponseDTO getByIdAndUpdate(@PathVariable UUID id,
                                                       @RequestBody @Valid NewPartecipanteDTO payload) {
        return new NewPartecipanteResponseDTO(partecipanteService.findByIdAndUpdate(id, payload).getUuid());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasAuthority('ORGANIZZATORE')")
    public void getByIdAndDelete(@PathVariable UUID id) {
        partecipanteService.findByIdAndDelete(id);
    }

}
