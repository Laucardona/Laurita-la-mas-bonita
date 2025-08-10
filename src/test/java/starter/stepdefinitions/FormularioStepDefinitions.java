package starter.stepdefinitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import starter.navigation.NavigateTo;
import starter.tasks.LlenarFormulario;
import starter.questions.MensajeConfirmacion;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class FormularioStepDefinitions {

    @Dado("que el usuario abre el formulario")
    public void queElUsuarioAbreElFormulario() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("Usuario").attemptsTo(
                NavigateTo.elFormulario()
        );
    }

    @Cuando("ingresa sus datos cedula {string}, nombre {string}, telefono {string}, correo {string}, fecha de nacimiento {string}, pais de nacimiento {string}, ciudad {string}, carrera {string}, fecha de inscripcion {string}")
    public void ingresaTodosLosDatos(String cedula, String nombre, String telefono, String correo,
                                     String fechaNacimiento, String paisNacimiento, String ciudad,
                                     String carrera, String fechaInscripcion) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                LlenarFormulario.conDatos(cedula, nombre, telefono, correo,
                        fechaNacimiento, paisNacimiento, ciudad, carrera, fechaInscripcion)
        );
    }

    @Entonces("debería ver un mensaje de confirmación que contiene {string}")
    public void deberiaVerUnMensajeDeConfirmacionQueContiene(String mensaje) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(MensajeConfirmacion.texto(), containsString(mensaje))
        );
    }
}
