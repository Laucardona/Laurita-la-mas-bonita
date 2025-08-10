package starter.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static starter.ui.FormularioPage.*;

public class LlenarFormulario implements Task {

    private final String cedula;
    private final String nombre;
    private final String telefono;
    private final String correo;
    private final String fechaNacimiento;
    private final String paisNacimiento;
    private final String ciudad;
    private final String carrera;
    private final String fechaInscripcion;

    public LlenarFormulario(String cedula, String nombre, String telefono, String correo,
                            String fechaNacimiento, String paisNacimiento, String ciudad,
                            String carrera, String fechaInscripcion) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.telefono = telefono;
        this.correo = correo;
        this.fechaNacimiento = fechaNacimiento;
        this.paisNacimiento = paisNacimiento;
        this.ciudad = ciudad;
        this.carrera = carrera;
        this.fechaInscripcion = fechaInscripcion;
    }

    public static LlenarFormulario conDatos(String cedula, String nombre, String telefono, String correo,
                                            String fechaNacimiento, String paisNacimiento, String ciudad,
                                            String carrera, String fechaInscripcion) {
        return instrumented(LlenarFormulario.class, cedula, nombre, telefono, correo,
                fechaNacimiento, paisNacimiento, ciudad, carrera, fechaInscripcion);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(cedula).into(CAMPO_CEDULA),
                Enter.theValue(nombre).into(CAMPO_NOMBRE),
                Enter.theValue(telefono).into(CAMPO_TELEFONO),
                Enter.theValue(correo).into(CAMPO_CORREO),
                Enter.theValue(fechaNacimiento).into(CAMPO_FECHA_NACIMIENTO),
                Enter.theValue(paisNacimiento).into(CAMPO_PAIS_NACIMIENTO),
                Enter.theValue(ciudad).into(CAMPO_CIUDAD),
                // Si "carrera" es un <select> use SelectFromOptions, si es input usar Enter
                SelectFromOptions.byVisibleText(carrera).from(CAMPO_CARRERA),
                Enter.theValue(fechaInscripcion).into(CAMPO_FECHA_INSCRIPCION),
                Click.on(BOTON_ENVIAR)
        );
    }
}

