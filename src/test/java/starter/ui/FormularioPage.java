package starter.ui;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.DefaultUrl;

@DefaultUrl("https://formulario-re.infinityfreeapp.com/Formulario/?i=2")
public class FormularioPage extends PageObject {

    public static final Target CAMPO_NOMBRE = Target.the("campo nombre")
            .locatedBy("#nombre");

    public static final Target CAMPO_CEDULA = Target.the("campo cédula")
            .locatedBy("#cedula");

    public static final Target CAMPO_TELEFONO = Target.the("campo teléfono")
            .locatedBy("#telefono");

    public static final Target CAMPO_CORREO = Target.the("campo correo")
            .locatedBy("#correo");

    public static final Target CAMPO_FECHA_NACIMIENTO = Target.the("campo fecha de nacimiento")
            .locatedBy("#fechaNacimiento");

    public static final Target CAMPO_PAIS_NACIMIENTO = Target.the("campo país de nacimiento")
            .locatedBy("#paisNacimiento");

    public static final Target CAMPO_CIUDAD = Target.the("campo ciudad")
            .locatedBy("#ciudad");

    public static final Target CAMPO_CARRERA = Target.the("campo carrera")
            .locatedBy("#carrera");

    public static final Target CAMPO_FECHA_INSCRIPCION = Target.the("campo fecha de inscripción")
            .locatedBy("#fechaInscripcion");

    public static final Target BOTON_ENVIAR = Target.the("botón enviar")
            .locatedBy("#enviar");

    public static final Target MENSAJE_CONFIRMACION = Target.the("Formulario enviado con exito")
            .locatedBy("#mensaje");
}
