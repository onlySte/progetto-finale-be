package it.exolab.progetto_finale_java.services;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.exolab.progetto_finale_java.exceptions.OrdineNonValidoException;
import it.exolab.progetto_finale_java.exceptions.RisorsaNonTrovataException;
import it.exolab.progetto_finale_java.models.Ordine;
import it.exolab.progetto_finale_java.models.Prodotto;
import it.exolab.progetto_finale_java.models.RigaOrdine;
import it.exolab.progetto_finale_java.models.StatoOrdine;
import it.exolab.progetto_finale_java.models.Utente;
import it.exolab.progetto_finale_java.repositories.OrdineRepository;
import it.exolab.progetto_finale_java.repositories.ProdottoRepository;
import it.exolab.progetto_finale_java.repositories.StatoOrdineRepository;
import it.exolab.progetto_finale_java.repositories.UtenteRepository;

@Service
public class OrdineService {
    
    private final OrdineRepository ordineRepository;
    private final StatoOrdineRepository statoOrdineRepository;
    private final UtenteRepository utenteRepository;
    private final ProdottoRepository prodottoRepository;

    //Dependency Injection
    public OrdineService(OrdineRepository ordineRepository, StatoOrdineRepository statoOrdineRepository, 
        UtenteRepository utenteRepository, ProdottoRepository prodottoRepository){
        this.ordineRepository = ordineRepository; 
        this.statoOrdineRepository = statoOrdineRepository;
        this.utenteRepository = utenteRepository;
        this.prodottoRepository = prodottoRepository;
    }



    // 1. RESTITUISCI tutti gli ordini di un utente
    public List<Ordine> restituisciOrdiniUtente(Long utenteId){
        return ordineRepository.findByUtenteId(utenteId);
    }



    // 2. CONFERMA ordine
    @Transactional 
    // @Transactional  -> se si verifica un problema durante la l'operazione di conferma, annulla tutte le modifiche 
    public Ordine confermaOrdine(Long utenteId, List<RigaOrdine> righeInviate){


        // se non ci sono ordini
        if(righeInviate == null || righeInviate.isEmpty()){
            throw new OrdineNonValidoException("il carrello è vuoto");
        }


        Utente utente = utenteRepository.findById(utenteId).orElse(null);

        if(utente == null){
            throw new RisorsaNonTrovataException("utente non trovato");
        }


        Ordine ordine = new Ordine();

        ordine.setUtente(utente);
        ordine.setDataOrdine(LocalDateTime.now());
        
        StatoOrdine stato = statoOrdineRepository.findByNome("IN_LAVORAZIONE");

        ordine.setStato(stato);

        // rappresenta il totale di ogni ordine
        BigDecimal totale = BigDecimal.ZERO;;

        //andiamo a cercare ogni film che l'utente vuole comprare
        for(RigaOrdine riga : righeInviate){
            
            Long prodottoId = riga.getProdotto().getId();

            Prodotto prodottoDatabase = prodottoRepository.findById(prodottoId).orElse(null);

            if(prodottoDatabase == null){
                throw new RisorsaNonTrovataException("prodotto non trovato");
            }

            // la quantità deve essere almeno 1
            if(riga.getQuantita() == null || riga.getQuantita() < 1){
                throw new OrdineNonValidoException("la quantità deve essere almeno 1");
            }

            // il film deve essere attivo e quindi disponibile
            if(!(prodottoDatabase.getAttivo())){
                throw new OrdineNonValidoException(prodottoDatabase.getNome() + " non è più disponibile");
            }

            // la quantità del prodotto deve essere <= delle copie disponibili in negozio
            if(prodottoDatabase.getGiacenza() < riga.getQuantita()){
                throw new OrdineNonValidoException("copie insufficienti per " + prodottoDatabase.getNome());
            }

            // togliamo il numero delle copie dal negozio
           prodottoDatabase.setGiacenza(prodottoDatabase.getGiacenza() - riga.getQuantita());

            // il prezzo del prodotto deve essere moltiplicato (multiply) per la quantità ordinata 
            // (che si trova dentro la riga dell'ordine)
           BigDecimal costo = prodottoDatabase.getPrezzo().multiply(BigDecimal.valueOf(riga.getQuantita()));

           // dall'operazione di "costo" abbiamo il totale
           totale = totale.add(costo);
           
           
           RigaOrdine nuovaRiga = new RigaOrdine();

           nuovaRiga.setOrdine(ordine);
           nuovaRiga.setProdotto(prodottoDatabase);
           nuovaRiga.setQuantita(riga.getQuantita());
           nuovaRiga.setPrezzoUnitario(prodottoDatabase.getPrezzo());


           ordine.getRighe().add(nuovaRiga);
        }

        // alla fine settiamo il totale dell'ordine
        ordine.setTotale(totale);
        
        return ordineRepository.save(ordine);

    }




    // azione da Admin
    // 3. RESTITUISCI tutti gli ordini (di tutti gli utenti)
    public List<Ordine> restituisciTuttiGliOrdini(){
        return ordineRepository.findAll();
    }



    //azione da Admin
    // 4. CAMBIA lo stato di un'ordine
    public Ordine cambiaStato(Long ordineId, String nomeStato){

        // per cambiare stato ad un ordine mi serve l'Ordine e lo stato
        // cerchiamo l'ORDINE
        Ordine ordine = ordineRepository.findById(ordineId).orElse(null);

        if(ordine == null){
            throw new RisorsaNonTrovataException("ordine non presente");
            
        }


        // cerchiamo lo STATO
        // findByNome mi restituisce un STATO passandogli il nome (come "SPEDITO")
        StatoOrdine stato = statoOrdineRepository.findByNome(nomeStato);

        if(stato == null){
            throw new RisorsaNonTrovataException("stato non presente");
        }

        // trovati entrambi, setto nell'Ordine il nuovo Stato
        ordine.setStato(stato);

        // salvo e restituisco l'ordine con lo stato modificato
        return ordineRepository.save(ordine);

    }




}
