package com.demoblaze.e2e.tasks;

import com.demoblaze.e2e.interactions.EsperarFilasDelCarrito;
import com.demoblaze.e2e.userinterface.HomePage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class IrAlCarrito implements Task {

    private final int productosEsperados;

    public IrAlCarrito(int productosEsperados) {
        this.productosEsperados = productosEsperados;
    }

    public static IrAlCarrito conProductos(int productosEsperados) {
        return instrumented(IrAlCarrito.class, productosEsperados);
    }

    @Override
    @Step("{0} abre el carrito")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(HomePage.MENU_CARRITO),
                EsperarFilasDelCarrito.hastaTener(productosEsperados)
        );
    }
}
