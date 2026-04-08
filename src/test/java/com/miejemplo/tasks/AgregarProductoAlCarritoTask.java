package com.miejemplo.tasks;

import com.miejemplo.ui.AddToCartUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AgregarProductoAlCarritoTask implements Task {

	@Step("{0} agrega el producto al carrito y acepta la alerta")
	@Override
	public <T extends Actor> void performAs(T actor) {
		actor.attemptsTo(
				WaitUntil.the(AddToCartUI.BOTON_ADD_TO_CART, WebElementStateMatchers.isClickable()).forNoMoreThan(15).seconds(),
				Click.on(AddToCartUI.BOTON_ADD_TO_CART)
		);

		WebDriver driver = Serenity.getDriver();
		new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.alertIsPresent());
		Alert alerta = driver.switchTo().alert();
		alerta.accept();
	}

	public static AgregarProductoAlCarritoTask yAceptarLaAlerta() {
		return new AgregarProductoAlCarritoTask();
	}
}
