package com.example.tasks;

import com.example.ui.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class NavigateToNextMonth implements Task {

    public static NavigateToNextMonth now() {
        return Tasks.instrumented(NavigateToNextMonth.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(HomePage.BUTTON_NEXT_MONTH)
        );
    }
}
