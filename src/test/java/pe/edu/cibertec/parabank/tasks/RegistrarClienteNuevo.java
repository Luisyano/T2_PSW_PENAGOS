package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.PRIMER_ENLACE_CUENTA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.ENLACE_ACCOUNTS_OVERVIEW;

public class RegistrarClienteNuevo implements Task {

    public static Performable enParaBank() {
        return instrumented(RegistrarClienteNuevo.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String usuario = DatosDePrueba.usuarioAleatorio();
        Cliente cliente = new Cliente("Ana", "Perez", "Av. Lima", "Lima", "Lima",
                "15001", "999888777", "123456789", usuario, "Segura123", "Segura123");

        actor.attemptsTo(
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal(),
                Registrarse.conLosDatos(cliente),
                Click.on(ENLACE_ACCOUNTS_OVERVIEW)
        );

        String cuentaPrincipal = Text.of(PRIMER_ENLACE_CUENTA).answeredBy(actor);
        actor.remember(ClavesMemoria.CUENTA_PRINCIPAL, cuentaPrincipal);
        System.out.println(">>> CUENTA PRINCIPAL GUARDADA: " + cuentaPrincipal);
    }
}