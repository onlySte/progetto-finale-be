package it.exolab.progetto_finale_java.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "categoria")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Long id;

    // NotBlank -> il valore del campo non può essere nullo, vuoto o di soli spazi
    @NotBlank(message = "il nome della categoria è obbligatorio")
    @Size(max = 50, message = "massimo 50 caratteri")
    @Column
    private String nome;

    public Categoria() {}

    public Long getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    
}
