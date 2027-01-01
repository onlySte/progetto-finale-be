package it.exolab.progetto_finale_java.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class OrdineNonValidoException extends RuntimeException {
    
    public OrdineNonValidoException(String messaggio){
        super(messaggio);
    }

}
