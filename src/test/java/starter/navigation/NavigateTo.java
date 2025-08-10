package starter.navigation;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import starter.ui.FormularioPage;

public class NavigateTo {
    public static Performable elFormulario() {
        return Task.where("{0} abre el formulario",
                Open.browserOn().the(FormularioPage.class));
    }
}
