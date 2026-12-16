package com.demoblaze.e2e.questions;

import com.demoblaze.e2e.models.Precio;
import com.demoblaze.e2e.userinterface.CartPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class TotalDelCarrito implements Question<Integer> {

    public static TotalDelCarrito mostrado() {
        return new TotalDelCarrito();
    }

    @Override
    public Integer answeredBy(Actor actor) {
        return Precio.de(actor.asksFor(Text.of(CartPage.TOTAL)));
    }

    @Override
    public String toString() {
        return "el total del carrito";
    }
}
