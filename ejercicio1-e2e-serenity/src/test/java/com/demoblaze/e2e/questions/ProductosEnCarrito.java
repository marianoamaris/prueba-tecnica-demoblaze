package com.demoblaze.e2e.questions;

import com.demoblaze.e2e.models.Precio;
import com.demoblaze.e2e.userinterface.CartPage;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.openqa.selenium.By;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Lee las filas del carrito como mapa producto -> precio. */
public class ProductosEnCarrito implements Question<Map<String, Integer>> {

    public static ProductosEnCarrito listados() {
        return new ProductosEnCarrito();
    }

    @Override
    public Map<String, Integer> answeredBy(Actor actor) {
        Map<String, Integer> productos = new LinkedHashMap<>();
        List<WebElementFacade> filas = CartPage.FILAS.resolveAllFor(actor);
        for (WebElementFacade fila : filas) {
            List<WebElementFacade> celdas = fila.thenFindAll(By.tagName("td"));
            productos.put(celdas.get(1).getText().trim(), Precio.de(celdas.get(2).getText()));
        }
        return productos;
    }

    @Override
    public String toString() {
        return "los productos del carrito";
    }
}
