package com.example.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import org.openqa.selenium.By;

public class SelectDay implements Task {

    private final String day;

    public SelectDay(String day) {
        this.day = day;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(By.xpath("//a[@class='ui-state-default' and @data-date='" + day + "']"))
        );
    }

    public static SelectDay number(String day) {
        return Tasks.instrumented(SelectDay.class, day);
    }
}
