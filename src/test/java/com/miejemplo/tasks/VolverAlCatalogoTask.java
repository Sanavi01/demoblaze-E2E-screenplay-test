package com.miejemplo.tasks;

import com.miejemplo.ui.BarraSuperiorUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class VolverAlCatalogoTask implements Task {

	@Step("{0} regresa al catalogo principal")
	@Override
	public <T extends Actor> void performAs(T actor) {
		actor.attemptsTo(
				Click.on(BarraSuperiorUI.PRODUCT_STORE)
		);
	}

	public static VolverAlCatalogoTask conElLogo() {
		return new VolverAlCatalogoTask();
	}
}
