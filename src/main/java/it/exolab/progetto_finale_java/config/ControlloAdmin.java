package it.exolab.progetto_finale_java.config;

import org.springframework.web.servlet.HandlerInterceptor;

import it.exolab.progetto_finale_java.exceptions.AccessoNegatoException;
import it.exolab.progetto_finale_java.exceptions.CredenzialiNonValideException;
import it.exolab.progetto_finale_java.models.Utente;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


// implements HandlerInterceptor -> la classe diventa un controllo, verifica le richieste prima che arrivano al Controller
public class ControlloAdmin implements HandlerInterceptor {
    
    //Spring chiama questo metodo PRIMA del controller
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler){


        // "tipo"        rappresenta il tipo di metodo http (come  GET, POST, PUT)
        String tipo = request.getMethod();

        // "indirizzo"   indica l'indirizzo della richiesta (come  /api/categoria)
        String indirizzo = request.getServletPath();
        

        // se il tipo di metodo è POST o PUT è admin, perchè solo l'Admin può creare o modificare
        // se l'indirizzo è /tutti è admin, perchè solo l'Admin può vedere tutti i prodotti, anche quelli disattivati
        boolean operazioneAdmin = tipo.equals("POST") || tipo.equals("PUT") || indirizzo.endsWith("/tutti");


        // se non è un'operazione da admin (per esempio guardare il catalogo) passano tutti,
        if(!(operazioneAdmin)){
            return true;
        }


        // "ho bisogno della sessione per identificare il ruolo dell'utente"
        // la sessione viene creata nel momento in cui viene fatto il login (UtenteController)
        // bisogna fare il cast (Utente) perché la sessione restituisce un oggetto generico
        Utente utente = (Utente) request.getSession().getAttribute("utente");


        // se l'utente è null, deve fare il login (un esempio, quando la sessione scade e si vuole comunque fare un operazione)
        if(utente == null){
            throw new CredenzialiNonValideException("devi fare il login");
        }


        // se non sei un Admin, ma un semplice Cliente (o un qualsiasi altro ruolo che potrebbe esere aggiunto in futuro)
        if(!(utente.getRuolo().equals("ADMIN"))){
            throw new AccessoNegatoException("operazione riservata all'admin");
        }

        
        // sei un admin, quindi prosegui verso il controller
        // quindi non si prosegue se il ruolo è diverso da "admin" o l'utente è "null"   (si viene bloccati prima dai messaggi di errore)
        return true;
    }

}
