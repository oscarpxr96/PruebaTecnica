package org.example.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.questions.Text;

import static org.example.userinterfaces.MainPageUI.*;
import static org.example.userinterfaces.CartPageUi.*;

public class AgregarProductoAlCarritoTask implements Task {
    //variables

    //Constructor para recibir variables

    //Metodo fluent
    public static AgregarProductoAlCarritoTask identificado(){
        return Tasks.instrumented(AgregarProductoAlCarritoTask.class);
    }

    //Acciones
    @Override
    public <T extends Actor> void performAs(T actor) {
        String nombreProducto = Text.of(LBL_NOMBRE_PRIMER_ARTICULO).answeredBy(actor);
        String precioProducto = Text.of(LBL_PRECIO_PRIMER_ARTICULO).answeredBy(actor);

        actor.remember("NOMBRE_PRODUCTO_SELECCIONADO", nombreProducto);
        actor.remember("PRECIO_PRODUCTO_SELECCIONADO", precioProducto);

        actor.attemptsTo(
                Click.on(BTN_AGREGAR_PRIMER_ARTICULO),
                Click.on(BTN_CARRITO_COMPRAS)
        );

    }
}
