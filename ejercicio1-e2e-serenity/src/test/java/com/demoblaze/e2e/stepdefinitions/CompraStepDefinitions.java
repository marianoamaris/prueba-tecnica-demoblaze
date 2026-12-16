package com.demoblaze.e2e.stepdefinitions;

import com.demoblaze.e2e.models.DatosCompra;
import com.demoblaze.e2e.questions.Comprobante;
import com.demoblaze.e2e.questions.ProductosEnCarrito;
import com.demoblaze.e2e.questions.TotalDelCarrito;
import com.demoblaze.e2e.tasks.AbrirTienda;
import com.demoblaze.e2e.tasks.AgregarAlCarrito;
import com.demoblaze.e2e.tasks.CompletarFormularioDeCompra;
import com.demoblaze.e2e.tasks.FinalizarCompra;
import com.demoblaze.e2e.tasks.IrAlCarrito;
import com.demoblaze.e2e.userinterface.ConfirmacionCompra;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;

import java.util.List;
import java.util.Map;

import static com.demoblaze.e2e.tasks.AgregarAlCarrito.PRODUCTOS_AGREGADOS;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.assertj.core.api.Assertions.assertThat;

public class CompraStepDefinitions {

    private static final String DATOS_COMPRA = "datosCompra";

    @Before
    public void prepararEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que el cliente abre la tienda Demoblaze")
    public void abreLaTienda() {
        theActorCalled("Cliente").attemptsTo(AbrirTienda.demoblaze());
    }

    @Cuando("agrega los siguientes productos al carrito")
    public void agregaProductos(List<String> productos) {
        Actor cliente = theActorInTheSpotlight();
        productos.forEach(producto -> cliente.attemptsTo(AgregarAlCarrito.elProducto(producto)));
    }

    @Y("visualiza el carrito")
    public void visualizaElCarrito() {
        Actor cliente = theActorInTheSpotlight();
        Map<String, Integer> agregados = cliente.recall(PRODUCTOS_AGREGADOS);
        cliente.attemptsTo(IrAlCarrito.conProductos(agregados.size()));
    }

    @Entonces("el carrito contiene los productos agregados con su precio")
    public void elCarritoContieneLosProductos() {
        Actor cliente = theActorInTheSpotlight();
        Map<String, Integer> agregados = cliente.recall(PRODUCTOS_AGREGADOS);
        Map<String, Integer> enCarrito = cliente.asksFor(ProductosEnCarrito.listados());

        Serenity.recordReportData().withTitle("Productos en el carrito").andContents(enCarrito.toString());
        assertThat(enCarrito)
                .as("Productos y precios del carrito vs. los vistos en el detalle de cada producto")
                .containsExactlyInAnyOrderEntriesOf(agregados);
    }

    @Y("el total del carrito es la suma de los precios")
    public void elTotalEsLaSuma() {
        Actor cliente = theActorInTheSpotlight();
        Map<String, Integer> agregados = cliente.recall(PRODUCTOS_AGREGADOS);
        int sumaEsperada = agregados.values().stream().mapToInt(Integer::intValue).sum();

        assertThat(cliente.asksFor(TotalDelCarrito.mostrado()))
                .as("Total del carrito")
                .isEqualTo(sumaEsperada);
    }

    @Cuando("completa el formulario de compra con los datos")
    public void completaElFormulario(List<Map<String, String>> filas) {
        DatosCompra datos = DatosCompra.desde(filas.get(0));
        Actor cliente = theActorInTheSpotlight();
        cliente.remember(DATOS_COMPRA, datos);
        cliente.attemptsTo(CompletarFormularioDeCompra.con(datos));
    }

    @Y("finaliza la compra")
    public void finalizaLaCompra() {
        theActorInTheSpotlight().attemptsTo(FinalizarCompra.ahora());
    }

    @Entonces("ve el mensaje de confirmación {string}")
    public void veElMensajeDeConfirmacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ConfirmacionCompra.TITULO).text().isEqualTo(mensaje)
        );
    }

    @Y("el comprobante muestra el monto total, la tarjeta y el nombre ingresados")
    public void elComprobanteEsCorrecto() {
        Actor cliente = theActorInTheSpotlight();
        DatosCompra datos = cliente.recall(DATOS_COMPRA);
        Map<String, Integer> agregados = cliente.recall(PRODUCTOS_AGREGADOS);
        int total = agregados.values().stream().mapToInt(Integer::intValue).sum();

        Map<String, String> comprobante = cliente.asksFor(Comprobante.deLaCompra());
        Serenity.recordReportData().withTitle("Comprobante de compra").andContents(comprobante.toString());

        assertThat(comprobante.get("Id")).as("Id de la orden").isNotBlank();
        assertThat(comprobante.get("Amount")).as("Monto").isEqualTo(total + " USD");
        assertThat(comprobante.get("Card Number")).as("Tarjeta").isEqualTo(datos.tarjeta());
        assertThat(comprobante.get("Name")).as("Nombre").isEqualTo(datos.nombre());

        cliente.attemptsTo(Click.on(ConfirmacionCompra.BOTON_OK));
    }
}
