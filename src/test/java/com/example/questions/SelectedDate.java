package com.example.questions;

import com.example.ui.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class SelectedDate implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        // Extrae el valor del input #datepicker
        return HomePage.DATE_FIELD2.resolveFor(actor).getValue();
    }

    public static Question<String> value() {
        return new SelectedDate();
    }
}
