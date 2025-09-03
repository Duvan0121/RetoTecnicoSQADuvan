package com.example.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class HomePage {
    public static final Target DEMO_IFRAME = Target.the("Demo Iframe").located(By.className("demo-frame"));
    public static final Target DATE_FIELD = Target.the("Input Date").located(By.id("datepicker"));

    public static final Target DATE_FIELD2 = Target.the("Input Date Xpath")
            .located(By.id("datepicker"));

    public static Target DAY(String day) {
        return Target.the("día " + day + " del calendario")
                .located(By.xpath("//a[@class='ui-state-default' and @data-date='" + day + "']"));
    }

    public static final Target BUTTON_NEXT_MONTH = Target.the("Boton siguiente mes").located(By.xpath("//a[@title = 'Next']"));

}
