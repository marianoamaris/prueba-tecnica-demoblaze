package com.demoblaze.e2e.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class HomePage {

    public static final String URL = "https://www.demoblaze.com/index.html";

    public static final Target PRODUCTO = Target.the("enlace del producto {0}")
            .locatedBy("//a[@class='hrefch' and normalize-space()='{0}']");
    public static final Target MENU_HOME = Target.the("menú Home")
            .locatedBy("//a[@class='nav-link' and contains(normalize-space(),'Home')]");
    public static final Target MENU_CARRITO = Target.the("menú Cart")
            .located(By.id("cartur"));

    private HomePage() {
    }
}
