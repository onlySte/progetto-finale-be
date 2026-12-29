package it.exolab.progetto_finale_java.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import it.exolab.progetto_finale_java.models.Prodotto;
import it.exolab.progetto_finale_java.services.ProdottoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/prodotti")
public class ProdottoController {
    
    private final ProdottoService prodottoService;

    // dependency injection
    public ProdottoController(ProdottoService prodottoService){
        this.prodottoService = prodottoService;
    }

    @GetMapping
    public List<Prodotto> cercaProdottiAttivi(){
        return prodottoService.cercaProdottiAttivi();
    }

    @GetMapping("/cerca")
    public List<Prodotto> cercaProdottoPerNome(@RequestParam String nome){
        return prodottoService.cercaProdottoPerNome(nome);
    }

    @GetMapping("/categoria/{categoriaID}")
    public List<Prodotto> cercaProdottoPerCategoria(@PathVariable Long categoriaID){
        return prodottoService.cercaProdottoPerCategoria(categoriaID);
    }

    @GetMapping("/{id}")
    public Prodotto cercaProdotto(@PathVariable Long id){
        return prodottoService.cercaProdotto(id);
    }


    // admin
    @GetMapping("/tutti")
    public List<Prodotto> cercaTuttiIProdotti(){
        return prodottoService.cercaTuttiIProdotti();
    }


    //admin
    @PutMapping("/{id}/stato")
    public Prodotto cambiaStatoProdotto(@PathVariable Long id){
        return prodottoService.cambiaStatoProdotto(id);
    }


    //admin
    @PostMapping
    public Prodotto creaProdotto(@Valid @RequestBody Prodotto prodotto){
        return prodottoService.creaProdotto(prodotto);
    }


    //admin
    @PutMapping("/{id}")
    public Prodotto modificaProdotto(@Valid @RequestBody Prodotto prodottoPassato, @PathVariable Long id){
        return prodottoService.modificaProdotto(prodottoPassato, id);
    }


}
