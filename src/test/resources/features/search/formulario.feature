Feature: Envío de formulario completo

  Scenario: Enviar datos válidos en el formulario
    Given que el usuario abre el formulario
    When ingresa sus datos cedula "12345678", nombre "Laura", telefono "3001234567", correo "laura@mail.com", fecha de nacimiento "1995-05-10", pais de nacimiento "Colombia", ciudad "Medellín", carrera "Ingeniería de Sistemas", fecha de inscripcion "2025-08-09"
    Then debería ver un mensaje de confirmación que contiene "Formulario enviado con exito."

