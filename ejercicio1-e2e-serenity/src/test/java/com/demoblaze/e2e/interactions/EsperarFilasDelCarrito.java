package com.demoblaze.e2e.interactions;

import com.demoblaze.e2e.userinterface.CartPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** El carrito se pinta por AJAX: espera hasta que tenga la cantidad de filas esperada. */
public class EsperarFilasDelCarrito implements Interaction {

    private final int cantidad;

    public EsperarFilasDelCarrito(int cantidad) {
        this.cantidad = cantidad;
    }

    public static EsperarFilasDelCarrito hastaTener(int cantidad) {
        return instrumented(EsperarFilasDelCarrito.class, cantidad);
    }

    @Override
    @Step("{0} espera a que el carrito muestre #cantidad productos")
    public <T extends Actor> void performAs(T actor) {
        new WebDriverWait(BrowseTheWeb.as(actor).getDriver(), Duration.ofSeconds(20))
                .withMessage("El carrito no mostró " + cantidad + " productos")
                .until(driver -> driver.findElements(CartPage.FILAS_LOCATOR).size() >= cantidad
                        && !driver.findElement(org.openqa.selenium.By.id("totalp")).getText().isBlank());
    }
}
