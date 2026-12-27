package it.exolab.progetto_finale_java.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// HttpStatus.CONFLICT -> nome utilizzato da Spring per definire il tipo di errore 
//   ( in quanto HttpStatus.CONFLICT rappresenta l errore 409 )
// React non riceve l eccezione ma il codice di errore, che in questo caso è il 409.
// il 409 indica che si è cercato di creare qualcosa che esiste già
@ResponseStatus(HttpStatus.CONFLICT)
public class RisorsaDuplicataException extends RuntimeException{    
   
    public RisorsaDuplicataException(String messaggio){
        super(messaggio);
    }

}
