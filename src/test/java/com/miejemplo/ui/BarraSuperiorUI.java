package com.miejemplo.ui;

import org.openqa.selenium.By;

import net.serenitybdd.screenplay.targets.Target;

public class BarraSuperiorUI {

    public static final Target PRODUCT_STORE = Target.the("enlace PRODUCT STORE")
            .located(By.id("nava"));

    public static final Target CART = Target.the("enlace Cart")
            .located(By.id("cartur"));
}