package it.exolab.progetto_finale_java.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import it.exolab.progetto_finale_java.models.StatoOrdine;

public interface StatoOrdineRepository extends  JpaRepository<StatoOrdine, Long>{
    
    // cerca lo stato in base al nome passato
    StatoOrdine findByNome(String nome);

}
