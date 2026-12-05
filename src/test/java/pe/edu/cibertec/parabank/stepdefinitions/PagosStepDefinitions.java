package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.questions.PreguntasPagos;
import pe.edu.cibertec.parabank.tasks.IntentarPagarConCuentasDistintas;
import pe.edu.cibertec.parabank.tasks.PagarServicio;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class PagosStepDefinitions {

    @When("realiza un pago de servicios a:")
    public void realizaUnPagoDeServiciosA(DataTable dataTable) {
        Map<String, String> datos = dataTable.asMap(String.class, String.class);

        Beneficiario beneficiario = new Beneficiario(
                datos.get("nombre"),
                datos.get("direccion"),
                datos.get("ciudad"),
                datos.get("estado"),
                datos.get("codigoPostal"),
                datos.get("telefono"),
                datos.get("cuenta"),
                datos.get("verificarCuenta"),
                datos.get("monto")
        );

        theActorInTheSpotlight().attemptsTo(PagarServicio.aNombreDe(beneficiario));
    }

    @When("intenta pagar un servicio con cuentas distintas")
    public void intentaPagarUnServicioConCuentasDistintas() {
        theActorInTheSpotlight().attemptsTo(IntentarPagarConCuentasDistintas.enElFormulario());
    }

    @Then("debería ver el título de pago {string}")
    public void deberiaVerElTituloDePago(String tituloEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(PreguntasPagos.tituloPago()).isEqualTo(tituloEsperado)
        );
    }

    @Then("debería ver el mensaje de pago {string}")
    public void deberiaVerElMensajeDePago(String mensajeEsperado) {
        // Validamos que el mensaje contenga las partes clave
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(PreguntasPagos.mensajePago()).contains(mensajeEsperado)
        );
    }

    @Then("debería ver el mensaje de error de pago {string}")
    public void deberiaVerElMensajeDeErrorDePago(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(PreguntasPagos.mensajeError()).isEqualTo(mensajeEsperado)
        );
    }
}