package it.exolab.progetto_finale_java.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.exolab.progetto_finale_java.models.Prodotto;
import it.exolab.progetto_finale_java.models.Utente;
import it.exolab.progetto_finale_java.services.WishlistService;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {
    

    private final WishlistService wishlistService;

    public WishlistController(WishlistService wishlistService){
        this.wishlistService = wishlistService;
    }


    @GetMapping
    public List<Prodotto> cercaProdottiWishlist(HttpSession session){
        
        Utente utente = (Utente) session.getAttribute("utente");

        return wishlistService.cercaProdottiWishlist(utente);

    }


    @PostMapping("/{prodottoId}")
    public List<Prodotto> aggiungiProdotto(@PathVariable Long prodottoId, HttpSession session){

        Utente utente = (Utente) session.getAttribute("utente");

        return wishlistService.aggiungiProdotto(utente.getId(), prodottoId);
    }


    @DeleteMapping("/{prodottoId}")
    public List<Prodotto> rimuoviProdotto(@PathVariable Long prodottoId, HttpSession session){

        Utente utente = (Utente) session.getAttribute("utente");

        return wishlistService.rimuoviProdotto(utente.getId(), prodottoId);

    }

}
