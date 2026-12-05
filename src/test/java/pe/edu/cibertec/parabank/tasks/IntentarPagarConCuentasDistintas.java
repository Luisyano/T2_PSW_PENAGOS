package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.*;

public class IntentarPagarConCuentasDistintas implements Task {

    public static Performable enElFormulario() {
        return instrumented(IntentarPagarConCuentasDistintas.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ENLACE_BILL_PAY),
                Enter.theValue("Test").into(INPUT_NOMBRE_BENEFICIARIO),
                Enter.theValue("Test").into(INPUT_DIRECCION_BENEFICIARIO),
                Enter.theValue("Test").into(INPUT_CIUDAD_BENEFICIARIO),
                Enter.theValue("Test").into(INPUT_ESTADO_BENEFICIARIO),
                Enter.theValue("12345").into(INPUT_CODIGO_POSTAL_BENEFICIARIO),
                Enter.theValue("999999999").into(INPUT_TELEFONO_BENEFICIARIO),
                Enter.theValue("12345").into(INPUT_CUENTA_BENEFICIARIO),
                Enter.theValue("54321").into(INPUT_VERIFICAR_CUENTA), // Diferente a propósito
                Enter.theValue("50").into(INPUT_MONTO),
                Click.on(BOTON_ENVIAR_PAGO)
        );
    }
}