Feature: Automatización de selección de fecha en el DatePicker

  Scenario: Reserva de una cita seleccionando una fecha en el calendario
    Given que estoy en la página principal de JQuery Datepicker
    And cambio al iframe donde se encuentra el calendario
    When hago clic en el campo de selección de fecha
    And selecciono el día 15 del mes actual
    Then la fecha seleccionada debería aparecer en el campo de texto como "09/15/2025"

  Scenario: Selección de una fecha específica en un mes diferente
    Given que estoy en la página principal de JQuery Datepicker
    And cambio al iframe donde se encuentra el calendario
    When hago clic en el campo de selección de fecha
    And navego al próximo mes
    And selecciono el día 10 del próximo mes
    Then la fecha seleccionada debería aparecer en el campo de texto como "10/10/2025"

  Scenario: Validación de campo bloqueado
    Given que estoy en la página principal de JQuery Datepicker
    And cambio al iframe donde se encuentra el calendario
    When intento ingresar una fecha manualmente en el campo de texto
    Then el campo de texto no debería permitir la edición manual
