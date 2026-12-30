package it.exolab.progetto_finale_java.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.exolab.progetto_finale_java.models.Utente;
import it.exolab.progetto_finale_java.services.UtenteService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/utenti")
public class UtenteController {
    
    private final UtenteService utenteService;

    public UtenteController(UtenteService utenteService){
        this.utenteService = utenteService;
    }

    
    @PostMapping
    public Utente registraUtente(@Valid @RequestBody Utente utente){
        return utenteService.registraUtente(utente);
    }



    @PostMapping("/login")
    public Utente login(@RequestBody Utente utente, HttpSession session){

        // se ci sono problemi di credenziali si ferma prima

        Utente utenteLoggato = utenteService.login(utente);

        // una volta che l'utente è entrato, creo la sessione con le sue variabili di sessione

        session.setAttribute("utente", utenteLoggato);

        return utenteLoggato;
    }



    @PostMapping("/logout")
    public void logout(HttpSession session){
        session.invalidate();
    }
    // è @Post perchè quest metodo cambia qualcosa sul server, eliminando la sessione



    
}
