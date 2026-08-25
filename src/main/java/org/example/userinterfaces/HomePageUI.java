package org.example.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class HomePageUI extends PageObject {

    public static final Target TXT_USERNAME = Target.the("Campo para ingresar usuario").
            located(By.id("user-name"));

    public static final Target TXT_PASSWORD = Target.the("Campo para ingresar Contraseña").
            located(By.id("password"));

    public static final Target BTN_LOGIN = Target.the("Boton para Login").
            located(By.id("login-button"));

}
