package com.miejemplo.tasks;

import com.miejemplo.ui.CatalogoUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class SeleccionarProductoTask implements Task {

	private final String opcionProducto;

	public SeleccionarProductoTask(String opcionProducto) {
		this.opcionProducto = opcionProducto;
	}

	@Step("{0} selecciona el producto en posición #opcionProducto")
	@Override
	public <T extends Actor> void performAs(T actor) {
		actor.attemptsTo(
				WaitUntil.the(CatalogoUI.imagenProductoPorNumero(Integer.parseInt(opcionProducto)), WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
				Click.on(CatalogoUI.imagenProductoPorNumero(Integer.parseInt(opcionProducto)))
		);
	}

	public static SeleccionarProductoTask enPosicion(String opcionProducto) {
		return new SeleccionarProductoTask(opcionProducto);
	}
}
