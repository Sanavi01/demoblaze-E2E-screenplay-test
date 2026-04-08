package com.miejemplo.tasks;

import com.miejemplo.ui.ConfirmacionCompraUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class AceptarConfirmacionCompraTask implements Task {

	@Step("{0} acepta la confirmacion de compra")
	@Override
	public <T extends Actor> void performAs(T actor) {
		actor.attemptsTo(
				WaitUntil.the(ConfirmacionCompraUI.BOTON_OK, WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
				Click.on(ConfirmacionCompraUI.BOTON_OK)
		);
	}

	public static AceptarConfirmacionCompraTask conElBotonOk() {
		return new AceptarConfirmacionCompraTask();
	}
}
