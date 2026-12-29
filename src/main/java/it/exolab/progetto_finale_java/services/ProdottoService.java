package it.exolab.progetto_finale_java.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import it.exolab.progetto_finale_java.exceptions.RisorsaNonTrovataException;
import it.exolab.progetto_finale_java.models.Categoria;
import it.exolab.progetto_finale_java.models.Prodotto;
import it.exolab.progetto_finale_java.repositories.CategoriaRepository;
import it.exolab.progetto_finale_java.repositories.ProdottoRepository;

@Service
public class ProdottoService {

    private final ProdottoRepository prodottoRepository;

    private final CategoriaRepository categoriaRepository;

    // dependency injection
    public ProdottoService(ProdottoRepository prodottoRepository, CategoriaRepository categoriaRepository) {
        this.prodottoRepository = prodottoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<Prodotto> cercaProdottiAttivi() {
        return prodottoRepository.findByAttivoTrue();
    }

    public List<Prodotto> cercaProdottoPerNome(String nome) {
        return prodottoRepository.findByAttivoTrueAndNomeContaining(nome);
    }

    public List<Prodotto> cercaProdottoPerCategoria(Long categoriaID) {
        return prodottoRepository.findByAttivoTrueAndCategorieId(categoriaID);
    }

    public Prodotto cercaProdotto(Long id) {

        Prodotto prodottoCercato = prodottoRepository.findById(id).orElse(null);

        if (prodottoCercato == null) {
            throw new RisorsaNonTrovataException("Prodotto non trovato");
        }

        return prodottoCercato;
    }



    /* ricerca che può compiere solo l'Admin */
    public List<Prodotto> cercaTuttiIProdotti() {
        return prodottoRepository.findAll();
    }



    /* operazione che Cambia lo Stato del prodototto (solo per l'Admin) */
    public Prodotto cambiaStatoProdotto(Long id) {

        Prodotto prodotto = prodottoRepository.findById(id).orElse(null);

        if (prodotto == null) {
            throw new RisorsaNonTrovataException("Prodotto non trovato");
        }

        // la variabile "attivo" nek nostro caso ha valore "true", quindi in setAttivo()
        // vado a settare lo stato con
        // il valore opposto a quello che c'è già (che abbiamo richiamato con il metodo
        // getAttivo())
        // in poche parole è come un'interruttore, ogni volta che viene chiamato questo
        // metodo lo stato cambia
        prodotto.setAttivo(!prodotto.getAttivo());

        return prodottoRepository.save(prodotto);
    }



    /* crea prodotto (solo per l'Admin) */
    public Prodotto creaProdotto(Prodotto prodotto) {

        List<Categoria> categorieTrovate = new ArrayList<>();

        // andiamo alla ricerca delle categorie
        for (Categoria categoria : prodotto.getCategorie()) {

            Categoria trovata = categoriaRepository.findById(categoria.getId()).orElse(null);

            if (trovata == null) {

                throw new RisorsaNonTrovataException("Categoria non trovata");
            }

            categorieTrovate.add(trovata);
        }

        // inseriamo le categorie che abbiamo trovato
        prodotto.setCategorie(categorieTrovate);

        // protezione: se nel JSON arriva un id, lo ignoro
        // con l'id vuoto, l'id vienegenerato dal database creando di conseguenza un
        // nuovo prodotto
        prodotto.setId(null);

        // protezione: se nel JSON arriva attivo = false, lo ignoro.
        // un prodotto appena creato deve essere sempre attivo
        prodotto.setAttivo(true);

        return prodottoRepository.save(prodotto);
    }



    /* Modifico il prodotto (solo per l'Admin) */
    // il "parametro id" rappresenta l'id del prodotto che dobbiamo modificare
    // il "parametro prodottoPassato" contiene i valori che andranno a modificare il
    // nostro prodotto
    // prodotto -> contiene i valori che saranno modificati
    // prodottoPassato -> contiene i valori che andranno a sostituire i valori di
    // prodotto
    public Prodotto modificaProdotto(Prodotto prodottoPassato, Long id) {

        // prodotto che dobbiamo modificare
        Prodotto prodotto = cercaProdotto(id);

        List<Categoria> categorieTrovate = new ArrayList<>();

        // cerco le categorie
        for (Categoria categoria : prodottoPassato.getCategorie()) {

            Categoria trovata = categoriaRepository.findById(categoria.getId()).orElse(null);

            if (trovata == null) {
                throw new RisorsaNonTrovataException("Categoria non trovata");
            }

            categorieTrovate.add(trovata);
        }

        // sostituisco i valori vecchi con quelli nuovi
        prodotto.setNome(prodottoPassato.getNome());
        prodotto.setDescrizione(prodottoPassato.getDescrizione());
        prodotto.setRegista(prodottoPassato.getRegista());
        prodotto.setAnno(prodottoPassato.getAnno());
        prodotto.setDurata(prodottoPassato.getDurata());
        prodotto.setPrezzo(prodottoPassato.getPrezzo());
        prodotto.setGiacenza(prodottoPassato.getGiacenza());
        prodotto.setImmagineUrl(prodottoPassato.getImmagineUrl());
        prodotto.setCategorie(categorieTrovate);

        // salvo le modifiche fatte sul prodotto
        return prodottoRepository.save(prodotto);
    }

}
