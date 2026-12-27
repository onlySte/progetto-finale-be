package it.exolab.progetto_finale_java.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// HttpStatus.NOT_FOUND -> nome utilizzato da Spring per definire il tipo di errore 
//   ( in quanto HttpStatus.NOT_FOUND rappresenta l errore 404 )
// React non riceve l eccezione ma il codice di errore, che in questo caso è il 404.
// il 404 indica che si è cercato qualcosa che non esiste.
@ResponseStatus(HttpStatus.NOT_FOUND)
public class RisorsaNonTrovataException extends RuntimeException{
    
    public RisorsaNonTrovataException(String messaggio){
        super(messaggio);
    }

}
