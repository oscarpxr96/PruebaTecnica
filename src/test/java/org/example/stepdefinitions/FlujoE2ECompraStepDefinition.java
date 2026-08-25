package org.example.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.questions.page.TheWebPage;
import org.example.questions.ElTextoDelElemento;
import org.example.tasks.AgregarProductoAlCarritoTask;
import org.example.tasks.LoginTask;
import org.example.tasks.ProcesoCompraTask;
import org.example.utils.Time;
import org.hamcrest.Matchers;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.example.userinterfaces.CartPageUi.*;
import static org.example.userinterfaces.MainPageUI.*;
import static org.hamcrest.Matchers.equalTo;

public class FlujoE2ECompraStepDefinition {

    @Before
    public void setTheStage(){
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("que el usuario ingresa a saucedemo")
    public void que_el_usuario_ingresa_a_saucedemo() {
        OnStage.theActorCalled("Test").attemptsTo(
                Open.url("https://www.saucedemo.com/"));
        theActorInTheSpotlight().should(
                seeThat(
                        TheWebPage.title(),
                        Matchers.containsString("Swag Labs")
                )
        );

    }

    @When("ingresa con el usuario {string} y contraseña {string}")
    public void ingresa_con_el_usuario_y_contraseña(String usuario, String contraseña) {
        theActorInTheSpotlight().attemptsTo(LoginTask.conDatos(usuario, contraseña));
        theActorInTheSpotlight().should(
                seeThat(ElTextoDelElemento.es(LBL_TITULO_PAGINA), equalTo("Swag Labs")
                )
        );
    }
    @When("realiza el proceso de compra, checkout y diligenciamiento de informacion de envio")
    public void realiza_el_proceso_de_compra_checkout_y_diligenciamiento_de_informacion_de_envio() {
        theActorInTheSpotlight().attemptsTo(
                AgregarProductoAlCarritoTask.identificado(),
                ProcesoCompraTask.conDatos("Prueba","Pruebas","1424244")
        );
        Time.waiting(2);

    }

    @Then("el sistema finalizara la compra y se visualizara el mensaje de confirmacion {string}")
    public void el_sistema_finalizara_la_compra_y_se_visualizara_el_mensaje_de_confirmacion(String confirmacion) {
        theActorInTheSpotlight().should(seeThat(ElTextoDelElemento.es(LBL_COMPRA_EXITOSA), equalTo(confirmacion)));

    }


}
