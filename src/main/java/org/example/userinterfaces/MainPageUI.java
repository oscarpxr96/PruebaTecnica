package org.example.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class MainPageUI extends PageObject {

    public static final Target LBL_TITULO_PAGINA = Target.the("Titulo de pagina principal").
            located(By.xpath("//*[@id='header_container']/div[1]/div[2]/div"));

    public static final Target LBL_NOMBRE_PRIMER_ARTICULO = Target.the("Titulo del primer item para comprar").
            located(By.xpath("//*[@id='item_4_title_link']/div"));

    public static final Target LBL_PRECIO_PRIMER_ARTICULO = Target.the("Precio del primer item para comprar").
            located(By.xpath("//*[@id='inventory_container']/div/div[1]/div[2]/div[2]/div"));

    public static final Target BTN_AGREGAR_PRIMER_ARTICULO = Target.the("Boton de agregar articulo del primer item para comprar").
            located(By.id("add-to-cart-sauce-labs-backpack"));

    public static final Target BTN_CARRITO_COMPRAS = Target.the("Boton carrito de compras").
            located(By.id("shopping_cart_container"));
}
