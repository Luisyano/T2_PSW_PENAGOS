package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.*;

public class TransferirFondos implements Task {

    private final String monto;

    public TransferirFondos(String monto) {
        this.monto = monto;
    }

    public static Performable porMonto(String monto) {
        return instrumented(TransferirFondos.class, monto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);

        actor.attemptsTo(
                Click.on(ENLACE_TRANSFER_FUNDS),
                Enter.theValue(monto).into(INPUT_MONTO_TRANSFERENCIA),
                SelectFromOptions.byValue(cuentaPrincipal).from(SELECT_CUENTA_ORIGEN),
                SelectFromOptions.byValue(nuevaCuenta).from(SELECT_CUENTA_DESTINO),
                Click.on(BOTON_TRANSFERIR)
        );
    }
}