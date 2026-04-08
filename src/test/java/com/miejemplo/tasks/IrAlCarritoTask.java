package com.miejemplo.tasks;

import com.miejemplo.ui.BarraSuperiorUI;
import com.miejemplo.ui.CartUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class IrAlCarritoTask implements Task {

	@Step("{0} accede al carrito de compras")
	@Override
	public <T extends Actor> void performAs(T actor) {
		actor.attemptsTo(
				WaitUntil.the(BarraSuperiorUI.CART, WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
				Click.on(BarraSuperiorUI.CART),
				WaitUntil.the(CartUI.PLACE_ORDER, WebElementStateMatchers.isVisible()).forNoMoreThan(15).seconds()
		);
	}

	public static IrAlCarritoTask desdeLaBarraSuperior() {
		return new IrAlCarritoTask();
	}
}
