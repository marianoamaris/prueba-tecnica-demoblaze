package com.demoblaze.e2e.tasks;

import com.demoblaze.e2e.interactions.AceptarAlerta;
import com.demoblaze.e2e.models.Precio;
import com.demoblaze.e2e.userinterface.HomePage;
import com.demoblaze.e2e.userinterface.ProductPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.LinkedHashMap;
import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Desde el home: abre el producto, guarda su precio en la memoria del actor,
 * lo agrega al carrito, acepta la alerta y vuelve al home.
 */
public class AgregarAlCarrito implements Task {

    public static final String PRODUCTOS_AGREGADOS = "productosAgregados";

    private final String producto;

    public AgregarAlCarrito(String producto) {
        this.producto = producto;
    }

    public static AgregarAlCarrito elProducto(String producto) {
        return instrumented(AgregarAlCarrito.class, producto);
    }

    @Override
    @Step("{0} agrega '#producto' al carrito")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(HomePage.PRODUCTO.of(producto), isVisible()).forNoMoreThan(20).seconds(),
                Click.on(HomePage.PRODUCTO.of(producto)),
                WaitUntil.the(ProductPage.NOMBRE, containsText(producto)).forNoMoreThan(20).seconds()
        );

        int precio = Precio.de(actor.asksFor(Text.of(ProductPage.PRECIO)));
        Map<String, Integer> agregados = actor.recall(PRODUCTOS_AGREGADOS);
        if (agregados == null) {
            agregados = new LinkedHashMap<>();
        }
        agregados.put(producto, precio);
        actor.remember(PRODUCTOS_AGREGADOS, agregados);

        actor.attemptsTo(
                Click.on(ProductPage.BOTON_AGREGAR),
                AceptarAlerta.conTexto("Product added"),
                Click.on(HomePage.MENU_HOME)
        );
    }
}
