package danieleSanzari.u5w3d5project.controllers;

import danieleSanzari.u5w3d5project.entities.Partecipante;
import danieleSanzari.u5w3d5project.exceptions.BadRequestException;
import danieleSanzari.u5w3d5project.payloads.LoginDTO;
import danieleSanzari.u5w3d5project.payloads.LoginResponseDTO;
import danieleSanzari.u5w3d5project.services.PartecipanteService;
import danieleSanzari.u5w3d5project.tools.JWTTools;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private PartecipanteService partecipanteService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JWTTools jwtTools;

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public LoginResponseDTO login(@RequestBody @Valid LoginDTO loginDTO, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            String errors = bindingResult.getAllErrors()
                    .stream()
                    .map(e -> e.getDefaultMessage())
                    .reduce((a, b) -> a + ", " + b)
                    .orElse("Errore di validazione");
            throw new BadRequestException(errors);
        }

        Partecipante partecipante = partecipanteService.findByEmail(loginDTO.email());

        if (!passwordEncoder.matches(loginDTO.password(), partecipante.getPassword())) {
            throw new BadRequestException("Credenziali non valide");
        }

        String token = jwtTools.creazioneToken(partecipante);

        return new LoginResponseDTO(token);
    }
}
