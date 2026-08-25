package org.example.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CartPageUi extends PageObject {

    public static final Target LBL_NOMBRE_PRIMER_ARTICULO_CARRITO = Target.the("Titulo del primer item para comprar en el carrito").
            located(By.xpath("//*[@id='item_4_title_link']/div"));

    public static final Target LBL_PRECIO_PRIMER_ARTICULO_CARRITO = Target.the("Precio del primer item para comprar en el carrito").
            located(By.xpath("//*[@id='cart_contents_container']/div/div[1]/div[3]/div[2]/div[2]/div"));

    public static final Target BTN_CHECKOUT = Target.the("Boton de checkout").
            located(By.id("checkout"));

    public static final Target TXT_NOMBRE = Target.the("Campo nombre carrito de compras").
            located(By.id("first-name"));

    public static final Target TXT_APELLIDO = Target.the("Campo apellido carrito de compras").
            located(By.id("last-name"));

    public static final Target TXT_CODIGO_POSTAL = Target.the("Campo codigo postal carrito de compras").
            located(By.id("postal-code"));


    public static final Target BTN_CONTINUE = Target.the("Boton de continuar").
            located(By.id("continue"));

    public static final Target LBL_NOMBRE_PRIMER_ARTICULO_CARRITO_FINAL = Target.the("Titulo del primer item para comprar en el carrito AL FINAL").
            located(By.xpath("//*[@id='item_4_title_link']/div"));

    public static final Target LBL_PRECIO_PRIMER_ARTICULO_CARRITO_FINAL = Target.the("Precio del primer item para comprar en el carrito AL FINAL").
            located(By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[1]/div[3]/div[2]/div[2]/div"));

    public static final Target BTN_FINISH = Target.the("Boton de finish").
            located(By.id("finish"));

    public static final Target LBL_COMPRA_EXITOSA = Target.the("Titulo de compra exitosa").
            located(By.xpath("//*[@id='checkout_complete_container']/h2"));
}
