package com.demoblaze.e2e.tasks;

import com.demoblaze.e2e.userinterface.HomePage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AbrirTienda implements Task {

    public static AbrirTienda demoblaze() {
        return instrumented(AbrirTienda.class);
    }

    @Override
    @Step("{0} abre la tienda Demoblaze")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url(HomePage.URL),
                WaitUntil.the(HomePage.MENU_CARRITO, isVisible()).forNoMoreThan(20).seconds()
        );
    }
}
