package com.miejemplo.stepdefinitions;

import java.util.Map;

import com.miejemplo.questions.CantidadProductosEnCarritoQuestion;
import com.miejemplo.questions.MensajeConfirmacionCompraQuestion;
import com.miejemplo.tasks.AbrirCatalogoTask;
import com.miejemplo.tasks.AgregarProductoAlCarritoTask;
import com.miejemplo.tasks.CompletarFormularioCompraTask;
import com.miejemplo.tasks.ConfirmarCompraTask;
import com.miejemplo.tasks.IniciarCompraTask;
import com.miejemplo.tasks.IrAlCarritoTask;
import com.miejemplo.tasks.SeleccionarProductoTask;
import com.miejemplo.tasks.VolverAlCatalogoTask;
import com.miejemplo.util.Constantes;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.ensure.Ensure;

public class CompraStepDefinitions {

    private Actor cliente;

    @Before
    public void prepararActor() {
    cliente = Actor.named(Constantes.ACTOR);
    cliente.can(BrowseTheWeb.with(Serenity.getDriver()));
    }

    @Given("el usuario navega el catálogo de productos")
    public void elUsuarioNavegaElCatalogoDeProductos() {
    cliente.attemptsTo(
        AbrirCatalogoTask.enLaAplicacion(Constantes.URL_DEMOBLAZE)
    );
    }

    @When("agrega el producto {string} al carrito confirmando la operación")
    public void agregaElProductoAlCarritoConfirmandoLaOperacion(String producto) {
    cliente.attemptsTo(
        SeleccionarProductoTask.enPosicion(producto),
        AgregarProductoAlCarritoTask.yAceptarLaAlerta()
    );
    }

    @When("regresa al catálogo principal")
    public void regresaAlCatalogoPrincipal() {
    cliente.attemptsTo(
        VolverAlCatalogoTask.conElLogo()
    );
    }

    @When("accede al carrito de compras")
    public void accedeAlCarritoDeCompras() {
    cliente.attemptsTo(
        IrAlCarritoTask.desdeLaBarraSuperior()
    );
    }

    @Then("el carrito contiene 2 productos seleccionados")
    public void elCarritoContiene2ProductosSeleccionados() {
    cliente.attemptsTo(
        Ensure.that(CantidadProductosEnCarritoQuestion.cantidad()).isEqualTo(2)
    );
    }

    @When("inicia el proceso de compra")
    public void iniciaElProcesoDeCompra() {
    cliente.attemptsTo(
                IniciarCompraTask.desdeElCarrito()
    );
    }

    @When("completa el formulario con:")
    public void completaElFormularioCon(DataTable dataTable) {
    Map<String, String> datosFormulario = dataTable.asMap(String.class, String.class);

    cliente.attemptsTo(
        CompletarFormularioCompraTask.conLosDatos(datosFormulario)
    );
    }

    @When("confirma la compra")
    public void confirmaLaCompra() {
    cliente.attemptsTo(
        ConfirmarCompraTask.conElBotonPurchase()
    );
    }

    @Then("se muestra el mensaje de confirmación {string}")
    public void seMuestraElMensajeDeConfirmacion(String mensajeConfirmacion) {
    cliente.attemptsTo(
        Ensure.that(MensajeConfirmacionCompraQuestion.delModal()).contains(mensajeConfirmacion)
    );
    }
}