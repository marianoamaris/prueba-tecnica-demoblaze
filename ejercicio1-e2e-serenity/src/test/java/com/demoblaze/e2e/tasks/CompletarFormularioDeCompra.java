package com.demoblaze.e2e.tasks;

import com.demoblaze.e2e.models.DatosCompra;
import com.demoblaze.e2e.userinterface.CartPage;
import com.demoblaze.e2e.userinterface.OrderModal;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.targets.Target;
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
                diligenciar(OrderModal.NOMBRE, datos.nombre()),
                diligenciar(OrderModal.PAIS, datos.pais()),
                diligenciar(OrderModal.CIUDAD, datos.ciudad()),
                diligenciar(OrderModal.TARJETA, datos.tarjeta()),
                diligenciar(OrderModal.MES, datos.mes()),
                diligenciar(OrderModal.ANIO, datos.anio())
        );
    }

    /** Los campos vacíos se dejan en blanco (útil para los casos negativos). */
    private static Performable diligenciar(Target campo, String valor) {
        return (valor == null || valor.isEmpty())
                ? Clear.field(campo)
                : Enter.theValue(valor).into(campo);
    }
}
