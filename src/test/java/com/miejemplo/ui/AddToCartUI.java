package com.miejemplo.ui;

import org.openqa.selenium.By;

import net.serenitybdd.screenplay.targets.Target;

public class AddToCartUI {

    public static final Target BOTON_ADD_TO_CART = Target.the("boton Add to cart")
            .located(By.xpath("//a[normalize-space()='Add to cart']"));
}