package com.demoblaze.e2e.interactions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Demoblaze confirma "Product added." con un alert() nativo de JavaScript que aparece
 * de forma asíncrona (después de la llamada AJAX). Esta interacción espera la alerta,
 * valida su texto y la acepta para que el flujo pueda continuar.
 */
public class AceptarAlerta implements Interaction {

    private static final Duration ESPERA_MAXIMA = Duration.ofSeconds(15);

    private final String textoEsperado;

    public AceptarAlerta(String textoEsperado) {
        this.textoEsperado = textoEsperado;
    }

    public static AceptarAlerta conTexto(String textoEsperado) {
        return instrumented(AceptarAlerta.class, textoEsperado);
    }

    @Override
    @Step("{0} acepta la alerta del navegador con el texto '#textoEsperado'")
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        Alert alerta = new WebDriverWait(driver, ESPERA_MAXIMA).until(ExpectedConditions.alertIsPresent());
        String texto = alerta.getText();
        alerta.accept();
        if (!texto.contains(textoEsperado)) {
            throw new AssertionError("Se esperaba una alerta con '" + textoEsperado + "' pero decía '" + texto + "'");
        }
    }
}
