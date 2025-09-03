package com.example.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import com.example.ui.HomePage;

public class SelectDateField implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(HomePage.DATE_FIELD)
        );
    }

    public static SelectDateField click() {
        return Tasks.instrumented(SelectDateField.class);
    }
}
