package com.miejemplo.tasks;

import com.miejemplo.ui.CartUI;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class IniciarCompraTask implements Task {

    @Step("{0} inicia el proceso de compra")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CartUI.PLACE_ORDER)
        );
    }

    public static IniciarCompraTask desdeElCarrito() {
        return new IniciarCompraTask();
    }
}