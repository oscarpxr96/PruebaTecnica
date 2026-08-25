package org.example.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.actions.ScrollTo;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;

import static org.example.userinterfaces.CartPageUi.*;

public class ProcesoCompraTask implements Task {
    private String firstName;
    private String lastName;
    private String postalCode;

    public ProcesoCompraTask (String firstName, String lastName, String postalCode){
        this.firstName = firstName;
        this.lastName = lastName;
        this.postalCode = postalCode;
    }

    public static ProcesoCompraTask conDatos (String firstName, String lastName, String postalCode){
        return Tasks.instrumented(ProcesoCompraTask.class, firstName, lastName, postalCode);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // 1. Recuperar los datos guardados de la sesión del actor
        String nombreEsperado = actor.recall("NOMBRE_PRODUCTO_SELECCIONADO");
        String precioEsperado = actor.recall("PRECIO_PRODUCTO_SELECCIONADO");

        // 2. Extraer el texto visible en la vista del carrusel/checkout
        String nombreEnCarrusel = Text.of(LBL_NOMBRE_PRIMER_ARTICULO_CARRITO).answeredBy(actor);
        String precioEnCarrusel = Text.of(LBL_PRECIO_PRIMER_ARTICULO_CARRITO).answeredBy(actor);

        // 3. Validar con la librería Ensure de Serenity
        actor.attemptsTo(
                Ensure.that(nombreEnCarrusel).isEqualTo(nombreEsperado),
                Ensure.that(precioEnCarrusel).isEqualTo(precioEsperado),
                Click.on(BTN_CHECKOUT),
                Enter.theValue(firstName).into(TXT_NOMBRE),
                Enter.theValue(lastName).into(TXT_APELLIDO),
                Enter.theValue(postalCode).into(TXT_CODIGO_POSTAL),
                Click.on(BTN_CONTINUE)
        );

        String nombreEnCarruselFinal = Text.of(LBL_NOMBRE_PRIMER_ARTICULO_CARRITO_FINAL).answeredBy(actor);
        String precioEnCarruselFinal = Text.of(LBL_PRECIO_PRIMER_ARTICULO_CARRITO_FINAL).answeredBy(actor);

        actor.attemptsTo(
                Ensure.that(nombreEnCarruselFinal).isEqualTo(nombreEsperado),
                Ensure.that(precioEnCarruselFinal).isEqualTo(precioEsperado),
                Scroll.to(BTN_FINISH),
                Click.on(BTN_FINISH)
        );

    }
}
