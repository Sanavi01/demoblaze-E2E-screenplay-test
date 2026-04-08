package com.miejemplo.tasks;

import com.miejemplo.ui.BarraSuperiorUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;

public class AbrirCatalogoTask implements Task {

	private final String urlBase;

	public AbrirCatalogoTask(String urlBase) {
		this.urlBase = urlBase;
	}

	@Step("{0} abre el catalogo de productos")
	@Override
	public <T extends Actor> void performAs(T actor) {
		actor.attemptsTo(
				Open.url(urlBase),
				Click.on(BarraSuperiorUI.PRODUCT_STORE)
		);
	}

	public static AbrirCatalogoTask enLaAplicacion(String urlBase) {
		return new AbrirCatalogoTask(urlBase);
	}
}
