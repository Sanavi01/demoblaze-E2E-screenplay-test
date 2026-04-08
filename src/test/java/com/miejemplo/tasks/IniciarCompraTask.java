package com.miejemplo.tasks;

import com.miejemplo.ui.CartUI;
import com.miejemplo.ui.FormularioCompraUI;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class IniciarCompraTask implements Task {

    @Step("{0} inicia el proceso de compra")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CartUI.PLACE_ORDER, WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
                Click.on(CartUI.PLACE_ORDER),
                WaitUntil.the(FormularioCompraUI.NAME, WebElementStateMatchers.isVisible()).forNoMoreThan(15).seconds()
        );
    }

    public static IniciarCompraTask desdeElCarrito() {
        return new IniciarCompraTask();
    }
}