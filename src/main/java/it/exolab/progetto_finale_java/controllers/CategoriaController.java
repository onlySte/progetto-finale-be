package it.exolab.progetto_finale_java.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.exolab.progetto_finale_java.models.Categoria;
import it.exolab.progetto_finale_java.services.CategoriaService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categorie")
public class CategoriaController {
    
    
    private final CategoriaService categoriaService; 
    
    // dependency injection
    public CategoriaController(CategoriaService categoriaService){
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public List<Categoria> cercaTutteLeCategorie(){
        return categoriaService.cercaTutteLeCategorie();
    }

    // (ADMIN)
    // @RequestBody -> converte il Json che arriva da React in un oggetto
    // @Valid       -> fa partire i controlli della model (@NotBlank, @Size)          
    @PostMapping
    public Categoria creaCategoria(@Valid @RequestBody Categoria categoria){
        return categoriaService.creaCategoria(categoria);
    }

    // (ADMIN)
    // @PathVariable -> prende il valore dall'indirizzo (in questo caso "id") e lo mette nell'argometo "id". 
    // l'indirizzo è rappresentato dalla chiamata che React effettua, e arriva al backend 
    @PutMapping("/{id}")
    public Categoria modificaCategoria(@PathVariable Long id, @Valid @RequestBody Categoria categoria){
        return categoriaService.modificaCategoria(categoria, id);
    }

}
