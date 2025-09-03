package com.example.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;

public class OpenDatePickerPage implements Task {

    private final String url;

    public OpenDatePickerPage(String url) {
        this.url = url;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        ThucydidesWebDriverSupport.getDriver().get(url);
    }

    public static OpenDatePickerPage at(String url) {
        return Tasks.instrumented(OpenDatePickerPage.class, url);
    }
}
