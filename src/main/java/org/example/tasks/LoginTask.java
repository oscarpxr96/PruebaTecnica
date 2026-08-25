package org.example.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static org.example.userinterfaces.HomePageUI.*;

public class LoginTask implements Task {
    //Variables
    private final String usuario;
    private final String contraseña;

    //Constructor que recibe las variables
    public LoginTask(String usuario, String contraseña) {
        this.usuario = usuario;
        this.contraseña = contraseña;
    }

    //metodo fluent
    public static LoginTask conDatos(String usuario, String contraseña) {
        return Tasks.instrumented(LoginTask.class, usuario, contraseña);
    }

    //Acciones
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(usuario).into(TXT_USERNAME),
                Enter.theValue(contraseña).into(TXT_PASSWORD),
                Click.on(BTN_LOGIN)
        );

    }
}
