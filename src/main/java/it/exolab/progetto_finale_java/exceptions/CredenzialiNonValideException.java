package it.exolab.progetto_finale_java.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.UNAUTHORIZED)
public class CredenzialiNonValideException extends RuntimeException{
    
    public CredenzialiNonValideException(String message){
        super(message);
    }

}
