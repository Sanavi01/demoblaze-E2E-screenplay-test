package com.miejemplo.tasks;

import com.miejemplo.ui.FormularioCompraUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class ConfirmarCompraTask implements Task {

	@Step("{0} confirma la compra")
	@Override
	public <T extends Actor> void performAs(T actor) {
		actor.attemptsTo(
				Click.on(FormularioCompraUI.PURCHASE)
		);
	}

	public static ConfirmarCompraTask conElBotonPurchase() {
		return new ConfirmarCompraTask();
	}
}
