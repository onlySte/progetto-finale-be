package it.exolab.progetto_finale_java.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import it.exolab.progetto_finale_java.models.Prodotto;

public interface ProdottoRepository extends JpaRepository<Prodotto, Long>{
    
    // mostra tutti i prodotti che hanno lo stato "attivo", quindi disponibili
    List<Prodotto> findByAttivoTrue();

    // mostra tutti i prodotti con lo stato "attivo" e che hanno questa parola ( (String nome) ) nel nome 
    // quindi digitando "mat" se è attivo uscirà "matrix"
    List<Prodotto> findByAttivoTrueAndNomeContaining(String nome);

    // mostra tutti i prodotti "attivi" che appartengono a questa categoria 
    List<Prodotto> findByAttivoTrueAndCategorieId(Long categoriaId);

}
