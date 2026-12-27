package it.exolab.progetto_finale_java.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import it.exolab.progetto_finale_java.models.Categoria;

//@Repository
public interface CategoriaRepository extends  JpaRepository<Categoria, Long>{
    
    // verifica se il nome della categoria passata è presente tra le categorie 
    boolean existsByNome(String nome);

    // verifica se esiste una categoria con questo nome, ma con un id diverso da questo
    // (in caso di modifica se noi andiamo a modificare il nome di una categoria, passandogli un nome doppione, avendo
    // id diverso, viene bloccata la modifica )
    boolean existsByNomeAndIdNot(String nome, Long id);

}
