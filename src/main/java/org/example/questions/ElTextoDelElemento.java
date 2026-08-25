package org.example.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

public class ElTextoDelElemento implements Question {
    //Variables
    private final Target titulo;

    //Constructor que recibe variables
    public  ElTextoDelElemento (Target titulo){
        this.titulo = titulo;
    }

    //Metodo fluent
    public static ElTextoDelElemento es (Target titulo){
        return new ElTextoDelElemento(titulo);
    }

    //Acciones
    @Override
    public String answeredBy(Actor actor) {
        String texto = Text.of(titulo).answeredBy(actor);
        return texto;
    }
}
