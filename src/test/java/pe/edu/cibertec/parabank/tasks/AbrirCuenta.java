package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.*;

public class AbrirCuenta implements Task {

    private final String tipoCuenta;

    public AbrirCuenta(String tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public static Performable deTipo(String tipoCuenta) {
        return instrumented(AbrirCuenta.class, tipoCuenta);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ENLACE_OPEN_NEW_ACCOUNT),
                SelectFromOptions.byVisibleText(tipoCuenta).from(SELECT_TIPO_CUENTA),
                SelectFromOptions.byIndex(0).from(SELECT_CUENTA_ORIGEN),
                Click.on(BOTON_ABRIR_CUENTA),
                WaitUntil.the(NUEVO_NUMERO_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(10))
        );
        String numeroCuenta = Text.of(NUEVO_NUMERO_CUENTA).answeredBy(actor);
        actor.remember(ClavesMemoria.NUEVA_CUENTA, numeroCuenta);
        System.out.println(">>> NUEVA CUENTA GUARDADA: " + numeroCuenta);
    }
}