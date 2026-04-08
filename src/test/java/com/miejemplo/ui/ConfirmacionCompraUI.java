package com.miejemplo.ui;

import org.openqa.selenium.By;

import net.serenitybdd.screenplay.targets.Target;

public class ConfirmacionCompraUI {

    public static final Target MODAL_CONFIRMACION = Target.the("modal de confirmacion de compra")
            .located(By.cssSelector("div.sweet-alert.showSweetAlert.visible"));

    public static final Target MENSAJE_CONFIRMACION = Target.the("mensaje de confirmacion de compra")
            .located(By.cssSelector("div.sweet-alert.showSweetAlert.visible h2"));

    public static final Target DETALLE_CONFIRMACION = Target.the("detalle de la confirmacion de compra")
            .located(By.cssSelector("div.sweet-alert.showSweetAlert.visible p.lead.text-muted"));

    public static final Target BOTON_OK = Target.the("boton OK de confirmacion")
            .located(By.cssSelector("div.sweet-alert.showSweetAlert.visible button.confirm"));
}