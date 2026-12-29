package it.exolab.progetto_finale_java.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import it.exolab.progetto_finale_java.models.Utente;

public interface UtenteRepository extends  JpaRepository<Utente, Long>{
    
    //esiste un utente con questa email ?
    boolean existsByEmail(String email);

    //restituisci l'utente con questa email
    Utente findByEmail(String email);

}
