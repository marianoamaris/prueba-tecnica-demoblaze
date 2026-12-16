package com.demoblaze.e2e.models;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Convierte los textos de precio de la página ("$360 *includes tax", "360") a entero. */
public final class Precio {

    private static final Pattern NUMERO = Pattern.compile("(\\d+)");

    private Precio() {
    }

    public static int de(String texto) {
        Matcher m = NUMERO.matcher(texto == null ? "" : texto);
        if (!m.find()) {
            throw new IllegalArgumentException("No se encontró un precio en el texto: '" + texto + "'");
        }
        return Integer.parseInt(m.group(1));
    }
}
