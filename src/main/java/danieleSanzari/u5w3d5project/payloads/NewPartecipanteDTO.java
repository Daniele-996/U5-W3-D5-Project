package danieleSanzari.u5w3d5project.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record NewPartecipanteDTO(
        @NotEmpty(message = "Il nome è obbligatorio!!")
        @Size(min = 3, max = 20, message = "Il nome deve contenere almeno 2 caratteri e non più di 20")
        String nome,
        @NotEmpty(message = "Il cognome è obbligatorio!!")
        @Size(min = 3, max = 20, message = "Il cognome deve contenere almeno 2 caratteri e non più di 20")
        String cognome,
        @NotEmpty(message = "L'indirizzo email è obbligatorio")
        @Email(message = "L'indirizzo email inserito non è nel formato giusto")
        String email,
        @NotEmpty(message = "La password è obbligatoria!")
        @Size(min = 4)
        String password
) {
}
