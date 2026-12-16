package com.demoblaze.e2e.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class ProductPage {

    public static final Target NOMBRE = Target.the("nombre del producto")
            .located(By.cssSelector("#tbodyid h2.name"));
    public static final Target PRECIO = Target.the("precio del producto")
            .located(By.cssSelector("#tbodyid h3.price-container"));
    public static final Target BOTON_AGREGAR = Target.the("botón Add to cart")
            .locatedBy("//a[normalize-space()='Add to cart']");

    private ProductPage() {
    }
}
