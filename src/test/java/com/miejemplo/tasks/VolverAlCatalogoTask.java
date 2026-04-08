package com.miejemplo.tasks;

import com.miejemplo.ui.BarraSuperiorUI;
import com.miejemplo.ui.CatalogoUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class VolverAlCatalogoTask implements Task {

	@Step("{0} regresa al catalogo principal")
	@Override
	public <T extends Actor> void performAs(T actor) {
		actor.attemptsTo(
				WaitUntil.the(BarraSuperiorUI.PRODUCT_STORE, WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
				Click.on(BarraSuperiorUI.PRODUCT_STORE),
				WaitUntil.the(CatalogoUI.CONTENEDOR_CATALOGO, WebElementStateMatchers.isVisible()).forNoMoreThan(15).seconds()
		);
	}

	public static VolverAlCatalogoTask conElLogo() {
		return new VolverAlCatalogoTask();
	}
}
