package com.demoblaze.e2e.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/** Ventana (SweetAlert) que aparece al finalizar la compra. */
public final class ConfirmacionCompra {

    public static final Target TITULO = Target.the("título de la confirmación")
            .located(By.cssSelector(".sweet-alert.visible h2"));
    public static final Target DETALLE = Target.the("detalle de la compra")
            .located(By.cssSelector(".sweet-alert.visible p.lead"));
    public static final Target BOTON_OK = Target.the("botón OK de la confirmación")
            .located(By.cssSelector(".sweet-alert.visible button.confirm"));

    private ConfirmacionCompra() {
    }
}
