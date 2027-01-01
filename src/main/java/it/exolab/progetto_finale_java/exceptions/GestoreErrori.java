package it.exolab.progetto_finale_java.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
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
    

    @ExceptionHandler(CredenzialiNonValideException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public String credenzialiNonValide(CredenzialiNonValideException e){
        return e.getMessage();
    }

    
    @ExceptionHandler(AccessoNegatoException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public String accessoNegato(AccessoNegatoException e){
        return e.getMessage();
    }
    

    @ExceptionHandler(OrdineNonValidoException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String elementoNonPresente(OrdineNonValidoException e){
        return e.getMessage();
    }



    // quando -> @Valid trova un dato sbagliato (@NotBlank, @Size, @Email...) 
    // Spring lancia l'eccezione e chiama questo metodo, che restituisce il messaggio
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String datiNonValidi(MethodArgumentNotValidException e){
        return e.getFieldError().getDefaultMessage();
    }
    

    // MethodArgumentNotValidException.class : 
    // è una classe già presente in Spring che lancia accezione quando un dato
    // non rispetta una delle annotazioni di controllo della model (@NotBlank, @Size, @Email, @Positive ecc.)

    // e.getFieldError().getDefaultMessage() :
    // prende e ci ritorna il messaggio che abbiamo scritto nelle annotazioni  
    // inserite nella model 

}
