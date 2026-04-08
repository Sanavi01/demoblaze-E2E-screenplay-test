package com.miejemplo.questions;

import org.openqa.selenium.By;

import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class CantidadProductosEnCarritoQuestion implements Question<Integer> {

    @Override
    public Integer answeredBy(Actor actor) {
        return Serenity.getDriver().findElements(By.cssSelector("#tbodyid tr")).size();
    }

    public static CantidadProductosEnCarritoQuestion cantidad() {
        return new CantidadProductosEnCarritoQuestion();
    }
}