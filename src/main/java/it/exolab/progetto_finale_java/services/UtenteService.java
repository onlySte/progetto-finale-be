package it.exolab.progetto_finale_java.services;

//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import it.exolab.progetto_finale_java.exceptions.CredenzialiNonValideException;
import it.exolab.progetto_finale_java.exceptions.RisorsaDuplicataException;
import it.exolab.progetto_finale_java.models.Utente;
import it.exolab.progetto_finale_java.repositories.UtenteRepository;

@Service
public class UtenteService {
    
    private final UtenteRepository utenteRepository;

    // private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    //Dependency Injection
    public UtenteService(UtenteRepository utenteRepository){
        this.utenteRepository = utenteRepository;
    }


    public Utente registraUtente(Utente utente){

        if(utenteRepository.existsByEmail(utente.getEmail())){
            throw new RisorsaDuplicataException("email già presente");
        }

        // il metodo encode(password) prende la password scritta al momento della registrazione e la cifra
        // di modo che nel database finisce il codice e non la password vera.
        // utente.setPassword(passwordEncoder.encode(utente.getPassword()));

        utente.setId(null);
        utente.setRuolo("CLIENTE");

        return utenteRepository.save(utente);

    }


    public Utente login(Utente utente){

        // l'utente preso dal database
        Utente utenteDatabase = utenteRepository.findByEmail(utente.getEmail());

        
    // vediamo se l'utente è diverso da "null", se non lo è abbiamo trovato un utente che ha quella email
            // il metodo matches() va a confronate la password scritta dall'utenete con quella presente nel database
            // utente.getPassword()          ->  la password scritta ora dall'utente
            // utenteDatabase.getPassword()  ->  la password cifrata, presa dal database
    // quindi se abbiamo trovato l'email nel database, e la password dell'utente metcha con quella nel database, l'utente acccede
        /* 
        if(utenteDatabase == null || !(passwordEncoder.matches(utente.getPassword(), utenteDatabase.getPassword()))){
            throw new CredenzialiNonValideException("credenziali sbagliate");
        }
        */


        
    // se utenteDatabase != null, vuol dire che abbiamo trovato l'utente nel database
        if(utenteDatabase == null || !(utenteDatabase.getPassword().equals(utente.getPassword()))){
            throw new CredenzialiNonValideException("credenziali sbagliate");
        }

        return utenteDatabase;
    }

}
