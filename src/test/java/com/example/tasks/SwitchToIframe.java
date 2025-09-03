package com.example.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.WebDriver;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;

public class SwitchToIframe implements Task {

    private final Target iframe;

    public SwitchToIframe(Target iframe) {
        this.iframe = iframe;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = ThucydidesWebDriverSupport.getDriver();
        driver.switchTo().frame(iframe.resolveFor(actor));
    }

    public static SwitchToIframe on(Target iframe) {
        return Tasks.instrumented(SwitchToIframe.class, iframe);
    }
}
