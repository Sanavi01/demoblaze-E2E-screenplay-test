package com.miejemplo.ui;

import org.openqa.selenium.By;

import net.serenitybdd.screenplay.targets.Target;

public class FormularioCompraUI {

    public static final Target NAME = Target.the("campo Name")
            .located(By.id("name"));

    public static final Target COUNTRY = Target.the("campo Country")
            .located(By.id("country"));

    public static final Target CITY = Target.the("campo City")
            .located(By.id("city"));

    public static final Target CARD = Target.the("campo Credit card")
            .located(By.id("card"));

    public static final Target MONTH = Target.the("campo Month")
            .located(By.id("month"));

    public static final Target YEAR = Target.the("campo Year")
            .located(By.id("year"));

    public static final Target PURCHASE = Target.the("boton Purchase")
            .located(By.xpath("//button[@onclick='purchaseOrder()' and normalize-space()='Purchase']"));
}