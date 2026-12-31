package it.exolab.progetto_finale_java.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "ordine")
public class Ordine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    @ManyToOne
    @JoinColumn(name = "utente_id") 
    // FK (PK della tabella "utente")
    private Utente utente;


    @ManyToOne
    @JoinColumn(name = "stato_id")
    // FK (PK della tabella "stato_ordine")
    private StatoOrdine stato;


    @Column(name = "data_ordine")
    private LocalDateTime dataOrdine;

    private BigDecimal totale;


    public Ordine() {}


    public Long getId() {
        return id;
    }

    public Utente getUtente() {
        return utente;
    }

    public StatoOrdine getStato() {
        return stato;
    }

    public LocalDateTime getDataOrdine() {
        return dataOrdine;
    }

    public BigDecimal getTotale() {
        return totale;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUtente(Utente utente) {
        this.utente = utente;
    }

    public void setStato(StatoOrdine stato) {
        this.stato = stato;
    }

    public void setDataOrdine(LocalDateTime dataOrdine) {
        this.dataOrdine = dataOrdine;
    }

    public void setTotale(BigDecimal totale) {
        this.totale = totale;
    }


    




}
