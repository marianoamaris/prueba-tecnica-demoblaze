package com.demoblaze.e2e.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class CartPage {

    public static final By FILAS_LOCATOR = By.cssSelector("#tbodyid > tr");

    public static final Target FILAS = Target.the("filas del carrito").located(FILAS_LOCATOR);
    public static final Target TOTAL = Target.the("total del carrito").located(By.id("totalp"));
    public static final Target BOTON_PLACE_ORDER = Target.the("botón Place Order")
            .locatedBy("//button[normalize-space()='Place Order']");

    private CartPage() {
    }
}
