package com.demoblaze.e2e.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Indica si apareció la confirmación de compra ("Thank you for your purchase!").
 * Espera unos segundos porque la confirmación llega después de una llamada AJAX.
 * Si en su lugar aparece una alerta de validación, la acepta y responde false.
 */
public class CompraCompletada implements Question<Boolean> {

    private static final By CONFIRMACION = By.cssSelector(".sweet-alert.visible h2");
    private static final Duration ESPERA = Duration.ofSeconds(5);

    public static CompraCompletada enPantalla() {
        return new CompraCompletada();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        try {
            new WebDriverWait(driver, ESPERA)
                    .ignoring(org.openqa.selenium.UnhandledAlertException.class)
                    .until(d -> {
                        aceptarAlertaSiExiste(d);
                        return ExpectedConditions.visibilityOfElementLocated(CONFIRMACION).apply(d);
                    });
            return true;
        } catch (TimeoutException sinConfirmacion) {
            return false;
        }
    }

    private static void aceptarAlertaSiExiste(WebDriver driver) {
        try {
            Alert alerta = driver.switchTo().alert();
            alerta.accept();
        } catch (NoAlertPresentException ignorada) {
            // no hay alerta: se sigue esperando la confirmación
        }
    }

    @Override
    public String toString() {
        return "si la compra se completó";
    }
}
