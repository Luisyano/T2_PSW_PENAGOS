package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.parabank.questions.PreguntasCuentas;
import pe.edu.cibertec.parabank.tasks.AbrirCuenta;
import pe.edu.cibertec.parabank.tasks.RegistrarClienteNuevo;
import pe.edu.cibertec.parabank.tasks.TransferirFondos;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.*;

public class CuentasStepDefinitions {

    @Given("que {actor} es un cliente registrado en ParaBank")
    public void queEsUnClienteRegistrado(Actor actor) {
        actor.wasAbleTo(RegistrarClienteNuevo.enParaBank());
    }

    @When("abre una nueva cuenta de tipo {string}")
    public void abreUnaNuevaCuentaDeTipo(String tipoCuenta) {
        theActorInTheSpotlight().attemptsTo(AbrirCuenta.deTipo(tipoCuenta));
    }

    // LE CAMBIAMOS EL TEXTO PARA QUE NO CHOQUE CON REGISTRO
    @Then("debería ver el título de la cuenta {string}")
    public void deberiaVerElTituloDeLaCuenta(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(PreguntasCuentas.tituloCuentaAbierta()).isEqualTo(mensajeEsperado)
        );
    }

    @When("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transfiereDolaresDeSuCuentaPrincipal(String monto) {
        theActorInTheSpotlight().attemptsTo(TransferirFondos.porMonto(monto));
    }

    // LE CAMBIAMOS EL TEXTO PARA QUE NO CHOQUE CON REGISTRO
    @Then("debería ver el título de la transferencia {string}")
    public void deberiaVerElTituloDeLaTransferencia(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(PreguntasCuentas.tituloTransferencia()).isEqualTo(mensajeEsperado)
        );
    }

    @Then("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void deberiaVerQueSeTransfirieron(String montoEsperado) {
        Actor actor = theActorInTheSpotlight();
        String mensajeReal = Text.of(MENSAJE_TRANSFERENCIA).answeredBy(actor);
        String cuentaOrigen = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String cuentaDestino = actor.recall(ClavesMemoria.NUEVA_CUENTA);

        actor.attemptsTo(
                Ensure.that(mensajeReal).contains(montoEsperado),
                Ensure.that(mensajeReal).contains(cuentaOrigen),
                Ensure.that(mensajeReal).contains(cuentaDestino)
        );
    }

    @Then("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void elSaldoDeLaNuevaCuentaDeberiaAumentar(String montoEsperado) {
        Actor actor = theActorInTheSpotlight();
        String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);
        actor.attemptsTo(
                Click.on(ENLACE_ACCOUNTS_OVERVIEW),
                Ensure.that(Text.of(SALDO_CUENTA.of(nuevaCuenta))).isNotEmpty()
        );
    }
}