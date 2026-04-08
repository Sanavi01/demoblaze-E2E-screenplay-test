package com.miejemplo.tasks;

import com.miejemplo.ui.ConfirmacionCompraUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class AceptarConfirmacionCompraTask implements Task {

	@Step("{0} acepta la confirmacion de compra")
	@Override
	public <T extends Actor> void performAs(T actor) {
		actor.attemptsTo(
				Click.on(ConfirmacionCompraUI.BOTON_OK)
		);
	}

	public static AceptarConfirmacionCompraTask conElBotonOk() {
		return new AceptarConfirmacionCompraTask();
	}
}
