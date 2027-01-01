package it.exolab.progetto_finale_java.models;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "riga_ordine")
public class RigaOrdine {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name = "prodotto_id")
    private Prodotto prodotto;

    @JsonIgnore
    // 
    @ManyToOne
    @JoinColumn(name = "ordine_id")
    private Ordine ordine;


    private Integer quantita;


    @Column(name = "prezzo_unitario")
    // la classe BigDecimal ha una precisone maggiore rispetto a Double che approssima
    // "prezzoUnitario" è necessario, perchè contiene salvato il prezzo del prodotto dell'ordine, di modo che se il prezzo 
    // del prodotto dovesse cambiare, gli ordini già fatti mantengono il prezzo  
    private BigDecimal prezzoUnitario;


    public RigaOrdine() {}


    public Long getId() {
        return id;
    }

    public Prodotto getProdotto() {
        return prodotto;
    }

    public Ordine getOrdine() {
        return ordine;
    }

    public Integer getQuantita() {
        return quantita;
    }

    public BigDecimal getPrezzoUnitario() {
        return prezzoUnitario;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setProdotto(Prodotto prodotto) {
        this.prodotto = prodotto;
    }

    public void setOrdine(Ordine ordine) {
        this.ordine = ordine;
    }

    public void setQuantita(Integer quantita) {
        this.quantita = quantita;
    }

    public void setPrezzoUnitario(BigDecimal prezzoUnitario) {
        this.prezzoUnitario = prezzoUnitario;
    }


    


}
