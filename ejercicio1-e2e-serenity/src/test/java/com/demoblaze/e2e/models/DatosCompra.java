package com.demoblaze.e2e.models;

import java.util.Map;

/** Datos que se diligencian en el formulario "Place order". */
public record DatosCompra(String nombre, String pais, String ciudad,
                          String tarjeta, String mes, String anio) {

    public static DatosCompra desde(Map<String, String> fila) {
        return new DatosCompra(fila.get("nombre"), fila.get("pais"), fila.get("ciudad"),
                fila.get("tarjeta"), fila.get("mes"), fila.get("anio"));
    }
}
