package danieleSanzari.u5w3d5project.payloads;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record EventoDTO(
        @NotEmpty(message = "Il titolo è obbligatorio")
        String titolo,

        @NotEmpty(message = "La descrizione è obbligatoria")
        String descrizione,

        @NotNull(message = "La data è obbligatoria")
        LocalDate data,

        @NotEmpty(message = "Il luogo è obbligatorio")
        String luogo,

        @Min(value = 0, message = "I posti disponibili non possono essere negativi")
        int postiDisponibili
) {
}
