package it.exolab.progetto_finale_java.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import it.exolab.progetto_finale_java.models.Ordine;
import it.exolab.progetto_finale_java.models.Utente;
import it.exolab.progetto_finale_java.services.OrdineService;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/ordini")
public class OrdineController {

    private final OrdineService ordineService;

    public OrdineController(OrdineService ordineService){
        this.ordineService = ordineService;
    }


    @GetMapping
    public List<Ordine> restituisciOrdiniUtente(HttpSession session){

        Utente utente = (Utente) session.getAttribute("utente");

        return ordineService.restituisciOrdiniUtente(utente.getId());
    }


    
    @PostMapping
    public Ordine confermaOrdine(@RequestBody Ordine ordine, HttpSession session){
        
        Utente utente = (Utente) session.getAttribute("utente");

        return ordineService.confermaOrdine(utente.getId(), ordine.getRighe());
    }


    //admin
    @GetMapping("/tutti")
    public List<Ordine> restituisciTuttiGliOrdini(){
        return ordineService.restituisciTuttiGliOrdini();
    }


    //admin
    @PutMapping("/{ordineId}/stato")
    public Ordine cambiaStato(@PathVariable Long ordineId, @RequestParam String nomeStato){
        return ordineService.cambiaStato(ordineId, nomeStato);
    }

}
