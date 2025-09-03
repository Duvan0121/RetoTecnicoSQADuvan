package com.example.stepdefinitions;

import com.example.questions.SelectedDate;
import com.example.tasks.*;
import com.example.ui.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import static org.hamcrest.Matchers.equalTo;


import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;


public class DatePickerSteps {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("Duvan");
    }

    // ======================================================
    // Compartidos
    // ======================================================

    @Given("que estoy en la página principal de JQuery Datepicker")
    public void abrirPaginaPrincipal() {
        theActorInTheSpotlight().attemptsTo(
                OpenDatePickerPage.at("https://jqueryui.com/datepicker/")
        );
    }

    @And("cambio al iframe donde se encuentra el calendario")
    public void cambiarAlIframe() {
        theActorInTheSpotlight().attemptsTo(
                SwitchToIframe.on(HomePage.DEMO_IFRAME)
        );
    }

    @When("hago clic en el campo de selección de fecha")
    public void seleccionarCampoFecha() {
        theActorInTheSpotlight().attemptsTo(
                SelectDateField.click()
        );
    }

    @Then("la fecha seleccionada debería aparecer en el campo de texto como {string}")
    public void la_fecha_seleccionada_deberia_aparecer_en_el_campo_de_texto_como(String fechaEsperada) {
        theActorInTheSpotlight().should(
                seeThat(SelectedDate.value(), equalTo(fechaEsperada))
        );
    }

    // ======================================================
    // Scenario 1: Reserva de una cita seleccionando una fecha
    // ======================================================
    @And("selecciono el día {int} del mes actual")
    public void selecciono_el_dia_del_mes_actual(Integer dia) {
        theActorInTheSpotlight().attemptsTo(
                SelectDay.number(String.valueOf(dia))
        );
    }

    // ======================================================
    // Scenario 2: Selección de una fecha específica en un mes diferente
    // ======================================================
    @And("navego al próximo mes")
    public void clic_siguiente_mes() {
        theActorInTheSpotlight().attemptsTo(
                NavigateToNextMonth.now()
        );
    }

    @And("selecciono el día {int} del próximo mes")
    public void selecciono_el_dia_del_mes_siguiente(Integer dia) {
        theActorInTheSpotlight().attemptsTo(
                SelectDay.number(String.valueOf(dia))
        );
    }


    // ======================================================
    // Scenario 3: Validación de campo bloqueado
    // ======================================================
    @When("intento ingresar una fecha manualmente en el campo de texto")
    public void intento_ingresar_fecha_manual() {
        theActorInTheSpotlight().attemptsTo(
                Enter.theValue("01/01/2025").into(HomePage.DATE_FIELD)
        );
    }

    @Then("el campo de texto no debería permitir la edición manual")
    public void campo_no_editable() {
        theActorInTheSpotlight().should(
                seeThat("Campo editable?", actor ->
                        // Esto siempre va a fallar porque el campo acepta texto
                        HomePage.DATE_FIELD.resolveFor(actor).getAttribute("value").isEmpty()
                )
        );
    }
}
