package starter.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.questions.WebElementQuestion.the;

public class MensajeConfirmacion implements Question<String> {

    public static MensajeConfirmacion texto() {
        return new MensajeConfirmacion();
    }

    @Override
    public String answeredBy(Actor actor) {
        return the(By.id("Formulario enviado con exito.")).answeredBy(actor).getText();
    }
}
