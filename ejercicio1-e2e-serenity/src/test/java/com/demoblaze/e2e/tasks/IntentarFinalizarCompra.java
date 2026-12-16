package com.demoblaze.e2e.tasks;

import com.demoblaze.e2e.userinterface.OrderModal;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Presiona "Purchase" sin asumir que la compra va a ser exitosa (casos negativos). */
public class IntentarFinalizarCompra implements Task {

    public static IntentarFinalizarCompra ahora() {
        return instrumented(IntentarFinalizarCompra.class);
    }

    @Override
    @Step("{0} presiona el botón Purchase")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(OrderModal.BOTON_PURCHASE));
    }
}
