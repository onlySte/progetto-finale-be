package it.exolab.progetto_finale_java.models;

import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "prodotto")
public class Prodotto {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "inserire il nome del prodotto")
    @Size(max= 100, message = "il nome del prodotto deve avere massimo 100 caratteri")
    private String nome;

    // columnDefinition = "text" -> indica che questa colonna è di tipo TEXT, vuol dire che può contenere testi più lunghi 
    // rispetto a un classico VARCHAR che arriva fino a 255 caratteri
    @Column(columnDefinition = "text")
    private String descrizione;
    private String regista;

    @Min(value = 1880, message = "anno non valido")
    private Integer anno;

    @Positive(message = "la durata deve essere maggiore di zero")
    private Integer durata; 

    // BigDecimal accetta anche numeri decimali, ed è più preciso rispetto a Double 
    @NotNull(message = "inserire il prezzo del prodotto")
    @Positive(message = "il prezzo deve essere maggiore di zero")
    private BigDecimal prezzo;

    @NotNull(message = "inserire il numero di giacenza del prodotto")
    @PositiveOrZero(message = "il numero di giacenza non può essere negativo")
    private Integer giacenza;

    @Column(name = "immagine_url")
    private String immagineUrl;

    private Boolean attivo = true;

    @NotEmpty(message = "inserire almeno una categoria")
    @ManyToMany
    @JoinTable(
        name = "prodotto_categoria",
        joinColumns = @JoinColumn( name = "prodotto_id"),
        inverseJoinColumns = @JoinColumn( name = "categoria_id")
    )
    private List<Categoria> categorie;


    public Prodotto() {}


    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public String getRegista() {
        return regista;
    }

    public Integer getAnno() {
        return anno;
    }

    public Integer getDurata() {
        return durata;
    }

    public BigDecimal getPrezzo() {
        return prezzo;
    }

    public Integer getGiacenza() {
        return giacenza;
    }

    public String getImmagineUrl() {
        return immagineUrl;
    }

    public Boolean getAttivo() {
        return attivo;
    }

    public List<Categoria> getCategorie() {
        return categorie;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public void setRegista(String regista) {
        this.regista = regista;
    }

    public void setAnno(Integer anno) {
        this.anno = anno;
    }

    public void setDurata(Integer durata) {
        this.durata = durata;
    }

    public void setPrezzo(BigDecimal prezzo) {
        this.prezzo = prezzo;
    }

    public void setGiacenza(Integer giacenza) {
        this.giacenza = giacenza;
    }

    public void setImmagineUrl(String immagineUrl) {
        this.immagineUrl = immagineUrl;
    }

    public void setAttivo(Boolean attivo) {
        this.attivo = attivo;
    }

    public void setCategorie(List<Categoria> categorie) {
        this.categorie = categorie;
    }


    

}
