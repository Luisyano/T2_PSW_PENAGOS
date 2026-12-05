package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import pe.edu.cibertec.parabank.interactions.EscribirSiHayValor;
import pe.edu.cibertec.parabank.models.Cliente;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.*;

public class Registrarse implements Task {

    private final Cliente cliente;

    public Registrarse(Cliente cliente) {
        this.cliente = cliente;
    }

    public static Performable conLosDatos(Cliente cliente) {
        return instrumented(Registrarse.class, cliente);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                EscribirSiHayValor.en(INPUT_NOMBRE, cliente.nombre()),
                EscribirSiHayValor.en(INPUT_APELLIDO, cliente.apellido()),
                EscribirSiHayValor.en(INPUT_DIRECCION, cliente.direccion()),
                EscribirSiHayValor.en(INPUT_CIUDAD, cliente.ciudad()),
                EscribirSiHayValor.en(INPUT_ESTADO, cliente.estado()),
                EscribirSiHayValor.en(INPUT_CODIGO_POSTAL, cliente.codigoPostal()),
                EscribirSiHayValor.en(INPUT_TELEFONO, cliente.telefono()),
                EscribirSiHayValor.en(INPUT_SSN, cliente.ssn()),
                EscribirSiHayValor.en(INPUT_USUARIO, cliente.usuario()),
                EscribirSiHayValor.en(INPUT_PASSWORD, cliente.clave()),
                EscribirSiHayValor.en(INPUT_CONFIRM_PASSWORD, cliente.confirmacion()),
                Click.on(BOTON_REGISTRAR)
        );
    }
}