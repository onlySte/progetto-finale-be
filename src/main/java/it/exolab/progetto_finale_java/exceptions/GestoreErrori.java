package it.exolab.progetto_finale_java.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Indica a Spring che questa classe raccoglie e gestisce gli errori di tutte le nostre classi Controller
@RestControllerAdvice
public class GestoreErrori {

    // Collega il metodo ad una ecccezione, in questo caso "RisorsaDuplicataException"
    // quando l'eccezione viene lanciata, Spring chiama questo metodo
    @ExceptionHandler(RisorsaDuplicataException.class)
    // Sceglie il codice dellla risposta, con "HttpStatus.CONFLICT" abbiamo il 409
    @ResponseStatus(HttpStatus.CONFLICT)
    public String elementoDuplicato(RisorsaDuplicataException e) {
        return e.getMessage();
    }

    @ExceptionHandler(RisorsaNonTrovataException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String elementoNonTrovato(RisorsaNonTrovataException e){
        return e.getMessage();
    }



    
}
