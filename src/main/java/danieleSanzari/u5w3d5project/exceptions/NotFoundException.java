package danieleSanzari.u5w3d5project.exceptions;

import java.util.UUID;

public class NotFoundException extends RuntimeException {
    public NotFoundException(UUID uuid) {
        super("La risorsa con id " + uuid + " non è stata trovata!");
    }

    public NotFoundException(String msg) {
        super(msg);
    }
}
