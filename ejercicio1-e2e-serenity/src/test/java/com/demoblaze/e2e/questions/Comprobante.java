package com.demoblaze.e2e.questions;

import com.demoblaze.e2e.userinterface.ConfirmacionCompra;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Convierte el detalle de la confirmación ("Id: 123\nAmount: 1180 USD\nCard Number: ...")
 * en un mapa clave -> valor.
 */
public class Comprobante implements Question<Map<String, String>> {

    public static Comprobante deLaCompra() {
        return new Comprobante();
    }

    @Override
    public Map<String, String> answeredBy(Actor actor) {
        String detalle = actor.asksFor(Text.of(ConfirmacionCompra.DETALLE));
        Map<String, String> campos = new LinkedHashMap<>();
        for (String linea : detalle.split("\\R")) {
            int separador = linea.indexOf(':');
            if (separador > 0) {
                campos.put(linea.substring(0, separador).trim(), linea.substring(separador + 1).trim());
            }
        }
        return campos;
    }

    @Override
    public String toString() {
        return "el comprobante de la compra";
    }
}
