package com.demoblaze.e2e.tasks;

import com.demoblaze.e2e.userinterface.ConfirmacionCompra;
import com.demoblaze.e2e.userinterface.OrderModal;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class FinalizarCompra implements Task {

    public static FinalizarCompra ahora() {
        return instrumented(FinalizarCompra.class);
    }

    @Override
    @Step("{0} confirma la compra con el botón Purchase")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(OrderModal.BOTON_PURCHASE),
                WaitUntil.the(ConfirmacionCompra.TITULO, isVisible()).forNoMoreThan(15).seconds()
        );
    }
}
