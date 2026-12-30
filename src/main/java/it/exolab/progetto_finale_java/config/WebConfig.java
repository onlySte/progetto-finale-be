package it.exolab.progetto_finale_java.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// @Configuration -> annotazione che indica a Spring di andare a leggere questa classe quando il progetto viene avviato 
@Configuration
public class WebConfig implements WebMvcConfigurer{
    

    // addInterceptors() -> metodo chiamato all'avvio dell'applicazione
    // elencoControlli   -> rappresenta l'enlenco dei controlli, dove aggiungeremo il nostro controllo (ControlloAdmin)
    @Override
    public void addInterceptors(InterceptorRegistry elencoControlli) {

        ControlloAdmin controlloAdmin = new ControlloAdmin();

        // elencoControlli.addInterceptor() -> aggiungo controlloAdmin all'elenco dei controlli
        // addPathPatterns()                -> gli indichiamo quali indirizzi deve sorvegliare 
        // ( ** -> indicano tutto quello che viene dopo quell'indirizzo )
        elencoControlli.addInterceptor(controlloAdmin).addPathPatterns("/api/categorie/**", "/api/prodotti/**");


        ControlloLogin controlloLogin = new ControlloLogin();

        elencoControlli.addInterceptor(controlloLogin).addPathPatterns("/api/wishlist/**");


    }

// a ogni richiesta verso quegli indirizzi ("/api/categorie/**", "/api/prodotti/**"), 
// Spring chiama preHandle() (metodo di ControlloAdmin), prima del controller.
}
