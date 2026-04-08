package com.miejemplo.tasks;

import com.miejemplo.ui.ConfirmacionCompraUI;
import com.miejemplo.ui.FormularioCompraUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class ConfirmarCompraTask implements Task {

	@Step("{0} confirma la compra")
	@Override
	public <T extends Actor> void performAs(T actor) {
		actor.attemptsTo(
				WaitUntil.the(FormularioCompraUI.PURCHASE, WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
				Click.on(FormularioCompraUI.PURCHASE),
				WaitUntil.the(ConfirmacionCompraUI.MODAL_CONFIRMACION, WebElementStateMatchers.isVisible()).forNoMoreThan(15).seconds()
		);
	}

	public static ConfirmarCompraTask conElBotonPurchase() {
		return new ConfirmarCompraTask();
	}
}
