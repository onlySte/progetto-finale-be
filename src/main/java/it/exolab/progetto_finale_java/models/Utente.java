package it.exolab.progetto_finale_java.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
    // (quindi c'è nella richiesta, ma non la vedremo nella risposta), WRITE_ONLY infatti specifica solo in lettura
    private String password;

    private String ruolo = "CLIENTE";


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



    
    

}
