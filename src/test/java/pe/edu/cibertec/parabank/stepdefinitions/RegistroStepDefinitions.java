package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.MensajeRegistro;
import pe.edu.cibertec.parabank.tasks.AbrirParaBank;
import pe.edu.cibertec.parabank.tasks.IrAlRegistro;
import pe.edu.cibertec.parabank.tasks.Registrarse;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class RegistroStepDefinitions {

    private String usuarioGenerado;

    @Given("que {actor} está en la página de registro de ParaBank")
    public void estaEnLaPaginaDeRegistro(Actor actor) {
        actor.wasAbleTo(
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal()
        );
    }

    @When("se registra con los siguientes datos:")
    public void seRegistraConLosSiguientesDatos(DataTable dataTable) {
        Cliente cliente = convertirCliente(dataTable);

        if (cliente.usuario() == null || cliente.usuario().isEmpty() || cliente.usuario().equals("(dinamico)")) {
            usuarioGenerado = DatosDePrueba.usuarioAleatorio();
            cliente = new Cliente(cliente.nombre(), cliente.apellido(), cliente.direccion(),
                    cliente.ciudad(), cliente.estado(), cliente.codigoPostal(), cliente.telefono(),
                    cliente.ssn(), usuarioGenerado, cliente.clave(), cliente.confirmacion());
            System.out.println(">>> USUARIO GENERADO: " + usuarioGenerado);
        } else {
            usuarioGenerado = cliente.usuario();
        }
        theActorInTheSpotlight().attemptsTo(Registrarse.conLosDatos(cliente));
    }

    @When("intenta registrarse con los siguientes datos:")
    public void intentaRegistrarseConLosSiguientesDatos(DataTable dataTable) {
        Cliente cliente = convertirCliente(dataTable);

        if (cliente.usuario() == null || cliente.usuario().isEmpty() || cliente.usuario().equals("(dinamico)")) {
            String usuarioAleatorio = DatosDePrueba.usuarioAleatorio();
            cliente = new Cliente(cliente.nombre(), cliente.apellido(), cliente.direccion(),
                    cliente.ciudad(), cliente.estado(), cliente.codigoPostal(), cliente.telefono(),
                    cliente.ssn(), usuarioAleatorio, cliente.clave(), cliente.confirmacion());
        }
        theActorInTheSpotlight().attemptsTo(Registrarse.conLosDatos(cliente));
    }

    @Then("debería ver el título {string}")
    public void deberiaVerElTitulo(String tituloEsperado) {
        String tituloReal = tituloEsperado.replace("(dinamico)", usuarioGenerado);
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeRegistro.deBienvenida()).isEqualTo(tituloReal)
        );
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeRegistro.deExito()).isEqualTo(mensajeEsperado)
        );
    }

    @Then("debería ver el mensaje de error {string}")
    public void deberiaVerElMensajeDeError(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeRegistro.deError()).isEqualTo(mensajeEsperado)
        );
    }

    // Método auxiliar para convertir la tabla vertical a un Cliente
    private Cliente convertirCliente(DataTable dataTable) {
        Map<String, String> datos = dataTable.asMap(String.class, String.class);
        return new Cliente(
                datos.get("nombre"),
                datos.get("apellido"),
                datos.get("direccion"),
                datos.get("ciudad"),
                datos.get("estado"),
                datos.get("codigoPostal"),
                datos.get("telefono"),
                datos.get("ssn"),
                datos.get("usuario"),
                datos.get("clave"),
                datos.get("confirmacion")
        );
    }
}