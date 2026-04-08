package com.miejemplo.tasks;

import com.miejemplo.ui.BarraSuperiorUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class IrAlCarritoTask implements Task {

	@Step("{0} accede al carrito de compras")
	@Override
	public <T extends Actor> void performAs(T actor) {
		actor.attemptsTo(
				Click.on(BarraSuperiorUI.CART)
		);
	}

	public static IrAlCarritoTask desdeLaBarraSuperior() {
		return new IrAlCarritoTask();
	}
}
