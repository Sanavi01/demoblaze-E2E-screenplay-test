package com.miejemplo.tasks;

import com.miejemplo.ui.AddToCartUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import org.openqa.selenium.Alert;

public class AgregarProductoAlCarritoTask implements Task {

	@Step("{0} agrega el producto al carrito y acepta la alerta")
	@Override
	public <T extends Actor> void performAs(T actor) {
		actor.attemptsTo(
				Click.on(AddToCartUI.BOTON_ADD_TO_CART)
		);

		Alert alerta = Serenity.getDriver().switchTo().alert();
		alerta.accept();
	}

	public static AgregarProductoAlCarritoTask yAceptarLaAlerta() {
		return new AgregarProductoAlCarritoTask();
	}
}
