package com.miejemplo.ui;

import org.openqa.selenium.By;

import net.serenitybdd.screenplay.targets.Target;

public class CartUI {

    public static final Target PLACE_ORDER = Target.the("boton Place Order")
            .located(By.xpath("//button[@data-target='#orderModal' and normalize-space()='Place Order']"));
}