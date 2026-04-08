package com.miejemplo.tasks;

import com.miejemplo.ui.FormularioCompraUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.Map;

public class CompletarFormularioCompraTask implements Task {

	private final Map<String, String> datos;

	public CompletarFormularioCompraTask(Map<String, String> datos) {
		this.datos = datos;
	}

	@Step("{0} completa el formulario de compra")
	@Override
	public <T extends Actor> void performAs(T actor) {
		actor.attemptsTo(
				WaitUntil.the(FormularioCompraUI.NAME, WebElementStateMatchers.isVisible()).forNoMoreThan(15).seconds(),
				Enter.theValue(datos.get("nombre")).into(FormularioCompraUI.NAME),
				Enter.theValue(datos.get("pais")).into(FormularioCompraUI.COUNTRY),
				Enter.theValue(datos.get("ciudad")).into(FormularioCompraUI.CITY),
				Enter.theValue(datos.get("tarjeta")).into(FormularioCompraUI.CARD),
				Enter.theValue(datos.get("mes")).into(FormularioCompraUI.MONTH),
				Enter.theValue(datos.get("anio")).into(FormularioCompraUI.YEAR)
		);
	}

	public static CompletarFormularioCompraTask conLosDatos(Map<String, String> datos) {
		return new CompletarFormularioCompraTask(datos);
	}
}
