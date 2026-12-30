package it.exolab.progetto_finale_java.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "utente")
public class Utente {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "il nome è obbligatorio")
    @Size(max=50, message = "il nome può avere massimo 50 caratteri")
    private String nome;

    @NotBlank(message = "il cognome è obbligatorio")
    @Size(max= 50, message = "il cognome può avere massimo 50 caratteri")
    private String cognome;

    @NotBlank(message = "l'email è obbligatoria")
    @Size(max = 100, message = "l'email può avere massimo 100 caratteri")
    @Email(message = "email non valida")
    private String email;

    // Nel database il campo password è VARCHAR(255), ma il backend cifra la password con BCrypt.
    // BCrypt è un algoritmo che accetta password di massimo 72 caratteri, da lì max = 72
    @NotBlank(message = "la password è obbligatoria")
    @Size(min = 8, max = 72, message = "la password deve avere da 8 a 72 caratteri")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    // JsonProperty -> Dice a Spring -> la password la puoi ricevere, ma non inviare
    // WRITE_ONLY infatti specifica solo in scrittura (nel momento in cui andiamo a creare l'utente)
    // infatti quando, ad esempio con Postman, andremo a chiedere i dati di un utente, tra i dati la password non comparirà
    private String password;

    private String ruolo = "CLIENTE";


    // @JsonIgnore dice a Spring: "quando trasformi questo oggetto in JSON, salta questo campo"
    // cosi nel momento che viene fatto il login i "prodotti" non vengono passati, perchè non devono viaggiare insieme ai 
    // dati dell'utente, i prodotti (wishlist) devono essere richiesti a parte quando l'utente apre quella pagina
    @JsonIgnore
    @ManyToMany
    @JoinTable(
        name = "wishlist",
        joinColumns = @JoinColumn(name = "utente_id"),
        inverseJoinColumns = @JoinColumn(name = "prodotto_id")
    )
    private List<Prodotto> wishlist;


    public Utente() {}


    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getRuolo() {
        return ruolo;
    }

    public List<Prodotto> getWishlist(){
        return wishlist;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRuolo(String ruolo) {
        this.ruolo = ruolo;
    }

    public void setWishlist(List<Prodotto> wishlist){
        this.wishlist = wishlist;
    }


    
    

}
