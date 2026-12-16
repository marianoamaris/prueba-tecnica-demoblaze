package com.demoblaze.e2e.tasks;

import com.demoblaze.e2e.models.DatosCompra;
import com.demoblaze.e2e.userinterface.CartPage;
import com.demoblaze.e2e.userinterface.OrderModal;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CompletarFormularioDeCompra implements Task {

    private final DatosCompra datos;

    public CompletarFormularioDeCompra(DatosCompra datos) {
        this.datos = datos;
    }

    public static CompletarFormularioDeCompra con(DatosCompra datos) {
        return instrumented(CompletarFormularioDeCompra.class, datos);
    }

    @Override
    @Step("{0} diligencia el formulario de compra")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CartPage.BOTON_PLACE_ORDER),
                WaitUntil.the(OrderModal.NOMBRE, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(datos.nombre()).into(OrderModal.NOMBRE),
                Enter.theValue(datos.pais()).into(OrderModal.PAIS),
                Enter.theValue(datos.ciudad()).into(OrderModal.CIUDAD),
                Enter.theValue(datos.tarjeta()).into(OrderModal.TARJETA),
                Enter.theValue(datos.mes()).into(OrderModal.MES),
                Enter.theValue(datos.anio()).into(OrderModal.ANIO)
        );
    }
}
