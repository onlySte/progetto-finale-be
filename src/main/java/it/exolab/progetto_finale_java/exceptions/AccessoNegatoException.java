package it.exolab.progetto_finale_java.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// errore 403
@ResponseStatus(HttpStatus.FORBIDDEN)
public class AccessoNegatoException extends RuntimeException {

    public AccessoNegatoException(String messaggio) {
        super(messaggio);
    }

}
