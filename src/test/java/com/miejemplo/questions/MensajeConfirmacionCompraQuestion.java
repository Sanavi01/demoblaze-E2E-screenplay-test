package com.miejemplo.questions;

import com.miejemplo.ui.ConfirmacionCompraUI;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class MensajeConfirmacionCompraQuestion implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return ConfirmacionCompraUI.MENSAJE_CONFIRMACION.resolveFor(actor).getText();
    }

    public static MensajeConfirmacionCompraQuestion delModal() {
        return new MensajeConfirmacionCompraQuestion();
    }
}