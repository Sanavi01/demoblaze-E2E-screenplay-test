package com.miejemplo.ui;

import org.openqa.selenium.By;

import net.serenitybdd.screenplay.targets.Target;

public class CatalogoUI {

    public static final Target CONTENEDOR_CATALOGO = Target.the("contenedor del catalogo de productos")
            .located(By.id("tbodyid"));

    public static Target productoPorNumero(int numeroProducto) {
        return Target.the("producto numero " + numeroProducto + " del catalogo")
                .located(By.xpath("//div[@id='tbodyid']//a[contains(@href,'idp_=" + numeroProducto + "')]"));
    }

    public static Target imagenProductoPorNumero(int numeroProducto) {
        return Target.the("imagen del producto numero " + numeroProducto)
                .located(By.xpath("//div[@id='tbodyid']//a[contains(@href,'idp_=" + numeroProducto + "')]/img"));
    }
}