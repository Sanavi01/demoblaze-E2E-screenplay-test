package com.miejemplo.tasks;

import com.miejemplo.ui.CatalogoUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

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
				WaitUntil.the(CatalogoUI.CONTENEDOR_CATALOGO, WebElementStateMatchers.isVisible()).forNoMoreThan(15).seconds()
		);
	}

	public static AbrirCatalogoTask enLaAplicacion(String urlBase) {
		return new AbrirCatalogoTask(urlBase);
	}
}
