package it.exolab.progetto_finale_java.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import it.exolab.progetto_finale_java.models.Ordine;

public interface OrdineRepository extends JpaRepository<Ordine, Long>{
    
    // restituisci tutti gli ordini di un utente
    List<Ordine> findByUtenteId(Long utenteId);

}
