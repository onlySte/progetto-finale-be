package it.exolab.progetto_finale_java.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.exolab.progetto_finale_java.models.Utente;
import it.exolab.progetto_finale_java.services.UtenteService;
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
    public Utente login(@RequestBody Utente utente){
        return utenteService.login(utente);
    }


}
