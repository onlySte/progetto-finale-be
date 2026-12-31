package it.exolab.progetto_finale_java.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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

    // la classe BigDecimal ha una precisone maggiore rispetto a Double che approssima
    private BigDecimal totale;


    // mappedBy = "ordine" -> rappresenta il campo presente nella classe Entity RigaOrdine
    // una volta che salviamo l'ordine, in automatico vengono salvate anche le righe di quell'ordine ( i campi di RigaOrdine )
    // ( ordineId, prodottoId, quantita, prezzoUnitario)
    // cascade = ALL -> quando salvo l'ordine, si salvano da sole anche le sue righe
    @OneToMany(mappedBy = "ordine", cascade = CascadeType.ALL)
    private List<RigaOrdine> righe = new ArrayList<>();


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

    public List<RigaOrdine> getRighe(){
        return righe;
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

    public void setRighe(List<RigaOrdine> righe){
        this.righe = righe;
    }

    




}
