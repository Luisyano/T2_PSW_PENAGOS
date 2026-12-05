package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.*;

public class PagarServicio implements Task {

    private final Beneficiario beneficiario;

    public PagarServicio(Beneficiario beneficiario) {
        this.beneficiario = beneficiario;
    }

    public static Performable aNombreDe(Beneficiario beneficiario) {
        return instrumented(PagarServicio.class, beneficiario);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        actor.attemptsTo(
                Click.on(ENLACE_BILL_PAY),
                Enter.theValue(beneficiario.nombre()).into(INPUT_NOMBRE_BENEFICIARIO),
                Enter.theValue(beneficiario.direccion()).into(INPUT_DIRECCION_BENEFICIARIO),
                Enter.theValue(beneficiario.ciudad()).into(INPUT_CIUDAD_BENEFICIARIO),
                Enter.theValue(beneficiario.estado()).into(INPUT_ESTADO_BENEFICIARIO),
                Enter.theValue(beneficiario.codigoPostal()).into(INPUT_CODIGO_POSTAL_BENEFICIARIO),
                Enter.theValue(beneficiario.telefono()).into(INPUT_TELEFONO_BENEFICIARIO),
                Enter.theValue(beneficiario.cuenta()).into(INPUT_CUENTA_BENEFICIARIO),
                Enter.theValue(beneficiario.verificarCuenta()).into(INPUT_VERIFICAR_CUENTA),
                Enter.theValue(beneficiario.monto()).into(INPUT_MONTO),
                SelectFromOptions.byValue(cuentaPrincipal).from(SELECT_CUENTA_ORIGEN_PAGO),
                Click.on(BOTON_ENVIAR_PAGO)
        );
    }
}