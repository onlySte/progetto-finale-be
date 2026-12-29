package it.exolab.progetto_finale_java.services;

import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.exolab.progetto_finale_java.exceptions.RisorsaDuplicataException;
import it.exolab.progetto_finale_java.exceptions.RisorsaNonTrovataException;
import it.exolab.progetto_finale_java.models.Categoria;
import it.exolab.progetto_finale_java.repositories.CategoriaRepository;

@Service
public class CategoriaService {


    private final CategoriaRepository categoriaRepository;

    // dependency injection
    public CategoriaService(CategoriaRepository categoriaRepository){
        this.categoriaRepository = categoriaRepository;
    }

    // Restituisci tutte le categorie presenti
    public List<Categoria> cercaTutteLeCategorie() {
        return categoriaRepository.findAll();
    }


    // Crea e Salva nel database la nuova categoria
    public Categoria creaCategoria(Categoria categoria){
        // se la categoria è presente mi fermo
        if(categoriaRepository.existsByNome(categoria.getNome())){
            throw new RisorsaDuplicataException("Categoria già esistente");
        }
        // altrimenti creo la nuova categoria
        Categoria nuovaCategoria = new Categoria();
        nuovaCategoria.setNome(categoria.getNome());
        return categoriaRepository.save(nuovaCategoria);
    }


    // Modifica categoria 
    public Categoria modificaCategoria(Categoria categoriaCRUD, Long id){

            // andiamo alla ricerca dell oggetto con l' id che abbiamo passato
            // .orElse(null) -> indica cosa voglio ricevere se non ho trovato nulla
            Categoria categoria = categoriaRepository.findById(id).orElse(null);

            // se la categoria non esiste mi fermo
            if(categoria == null){
                throw new RisorsaNonTrovataException("categoria non trovata");
            }

            // se cerco di assegnare ad una categoria un nome già presente 
            if(categoriaRepository.existsByNomeAndIdNot(categoriaCRUD.getNome(), id)){
                throw new RisorsaDuplicataException("Categoria già esistente");
            }

            // se è tutto ok cambio il nome 
            // ( quindi se la categoria esiste, e se non esiste una categoria con lo stesso nome e con id diverso )
            categoria.setNome(categoriaCRUD.getNome());

            // salvo la modifica
            return categoriaRepository.save(categoria);
    }
    

}
