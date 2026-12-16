package com.demoblaze.e2e.stepdefinitions;

import com.demoblaze.e2e.interactions.AceptarAlerta;
import com.demoblaze.e2e.models.DatosCompra;
import com.demoblaze.e2e.questions.Comprobante;
import com.demoblaze.e2e.questions.CompraCompletada;
import com.demoblaze.e2e.tasks.CompletarFormularioDeCompra;
import com.demoblaze.e2e.tasks.IntentarFinalizarCompra;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.assertj.core.api.Assertions.assertThat;

public class ValidacionesStepDefinitions {

    /** Formato en que demoblaze muestra la fecha: día/mes/año sin ceros a la izquierda. */
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("d/M/yyyy");

    @Cuando("intenta comprar con nombre {string} y tarjeta {string}")
    public void intentaComprarCon(String nombre, String tarjeta) {
        DatosCompra datos = new DatosCompra(nombre, "", "", tarjeta, "", "");
        theActorInTheSpotlight().attemptsTo(
                CompletarFormularioDeCompra.con(datos),
                IntentarFinalizarCompra.ahora()
        );
    }

    @Y("intenta finalizar la compra")
    public void intentaFinalizarLaCompra() {
        theActorInTheSpotlight().attemptsTo(IntentarFinalizarCompra.ahora());
    }

    @Entonces("el sistema muestra la alerta {string}")
    public void elSistemaMuestraLaAlerta(String mensaje) {
        theActorInTheSpotlight().attemptsTo(AceptarAlerta.conTexto(mensaje));
    }

    @Y("la compra no se completa")
    public void laCompraNoSeCompleta() {
        assertThat(theActorInTheSpotlight().asksFor(CompraCompletada.enPantalla()))
                .as("Se esperaba que la compra fuera rechazada, pero se generó una orden")
                .isFalse();
    }

    @Entonces("el comprobante muestra la fecha de hoy")
    public void elComprobanteMuestraLaFechaDeHoy() {
        Actor cliente = theActorInTheSpotlight();
        Map<String, String> comprobante = cliente.asksFor(Comprobante.deLaCompra());
        String hoy = LocalDate.now().format(FORMATO_FECHA);
        Serenity.recordReportData().withTitle("Fecha esperada vs. mostrada")
                .andContents("Esperada: " + hoy + " | Mostrada: " + comprobante.get("Date"));

        assertThat(comprobante.get("Date")).as("Fecha del comprobante").isEqualTo(hoy);
    }
}
