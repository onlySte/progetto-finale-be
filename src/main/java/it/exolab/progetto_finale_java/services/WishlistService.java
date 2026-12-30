package it.exolab.progetto_finale_java.services;

import java.util.List;

import org.springframework.stereotype.Service;

import it.exolab.progetto_finale_java.exceptions.RisorsaDuplicataException;
import it.exolab.progetto_finale_java.exceptions.RisorsaNonTrovataException;
import it.exolab.progetto_finale_java.models.Prodotto;
import it.exolab.progetto_finale_java.models.Utente;
import it.exolab.progetto_finale_java.repositories.ProdottoRepository;
import it.exolab.progetto_finale_java.repositories.UtenteRepository;

@Service
public class WishlistService {

    private final UtenteRepository utenteRepository;
    private final ProdottoRepository prodottoRepository;

    public WishlistService(UtenteRepository utenteRepository, ProdottoRepository prodottoRepository) {
        this.utenteRepository = utenteRepository;
        this.prodottoRepository = prodottoRepository;
    }


    // 1. VEDERE i film salvati dall'utente
    public List<Prodotto> cercaProdottiWishlist(Utente utente) {

        Utente utenteDatabase = utenteRepository.findByEmail(utente.getEmail());

        if (utenteDatabase == null) {
            throw new RisorsaNonTrovataException("utente non trovato");
        }

        return utenteDatabase.getWishlist();

    }


    // 2. AGGIUNGERE un film
    public List<Prodotto> aggiungiProdotto(Long utenteId, Long prodottoId) {

        Utente utenteDatabase = utenteRepository.findById(utenteId).orElse(null);

        if (utenteDatabase == null) {
            throw new RisorsaNonTrovataException("utente non trovato");
        }

        Prodotto prodottoDatabase = prodottoRepository.findById(prodottoId).orElse(null);

        if (prodottoDatabase == null) {
            throw new RisorsaNonTrovataException("prodotto non trovato");
        }

        if (utenteDatabase.getWishlist().contains(prodottoDatabase)) {
            throw new RisorsaDuplicataException("prodotto già presente nella wishlist");
        }

        utenteDatabase.getWishlist().add(prodottoDatabase);

        // salvo l'utente: Hibernate aggiunge la riga nella tabella wishlist
        utenteRepository.save(utenteDatabase);

        return utenteDatabase.getWishlist();

    }


    // 3. TOGLIERE un film
    public List<Prodotto> rimuoviProdotto(Long utenteId, Long prodottoId){

        Utente utenteDatabase = utenteRepository.findById(utenteId).orElse(null);

        if(utenteDatabase == null){
            throw new RisorsaNonTrovataException("utente non trovato");
        }

        Prodotto prodottoDatabase = prodottoRepository.findById(prodottoId).orElse(null);

        if(prodottoDatabase == null){
            throw new RisorsaNonTrovataException("prodotto non trovato");
        }

        if(utenteDatabase.getWishlist().contains(prodottoDatabase)){
            utenteDatabase.getWishlist().remove(prodottoDatabase);
        }

        utenteRepository.save(utenteDatabase);

        return utenteDatabase.getWishlist();
    }



}
