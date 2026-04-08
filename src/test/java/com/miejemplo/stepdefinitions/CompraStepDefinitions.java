package com.miejemplo.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CompraStepDefinitions {

    @Given("el usuario navega el catálogo de productos")
    public void elUsuarioNavegaElCatalogoDeProductos() {
    }

    @When("agrega el producto {string} al carrito confirmando la operación")
    public void agregaElProductoAlCarritoConfirmandoLaOperacion(String producto) {
    }

    @When("regresa al catálogo principal")
    public void regresaAlCatalogoPrincipal() {
    }

    @When("accede al carrito de compras")
    public void accedeAlCarritoDeCompras() {
    }

    @Then("el carrito contiene 2 productos seleccionados")
    public void elCarritoContiene2ProductosSeleccionados() {
    }

    @When("inicia el proceso de compra")
    public void iniciaElProcesoDeCompra() {
    }

    @When("completa el formulario con:")
    public void completaElFormularioCon(DataTable dataTable) {
    }

    @When("confirma la compra")
    public void confirmaLaCompra() {
    }

    @Then("se muestra el mensaje de confirmación {string}")
    public void seMuestraElMensajeDeConfirmacion(String mensajeConfirmacion) {
    }
}