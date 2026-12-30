package it.exolab.progetto_finale_java.config;

import org.springframework.web.servlet.HandlerInterceptor;

import it.exolab.progetto_finale_java.exceptions.CredenzialiNonValideException;
import it.exolab.progetto_finale_java.models.Utente;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class ControlloLogin implements HandlerInterceptor {
    
    // metodo chiamato da Spring prima che la richiesta arriva al controller
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler){


        //prendiamo l'utente dalla sessione 
        Utente utente = (Utente) request.getSession().getAttribute("utente");


        //se l'utente non è presente, si deve loggare 
        if(utente == null){
            throw new CredenzialiNonValideException("bisogna fare il login");
        }


        // ok se l'utente è presente 
        // (può effettuare le operazioni come, vedere la wishlist, solo chi è loggato può vedere la sua wishlist)
        return true;
    }


}
