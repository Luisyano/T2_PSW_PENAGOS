package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.parabank.userinterfaces.PaginaPagos;

public class PreguntasPagos {
    public static Question<String> tituloPago() {
        return Question.about("el título de pago")
                .answeredBy(actor -> PaginaPagos.TITULO_PAGO_EXITOSO.resolveFor(actor).waitUntilVisible().getText());
    }

    public static Question<String> mensajePago() {
        return Question.about("el mensaje de pago")
                .answeredBy(actor -> PaginaPagos.MENSAJE_PAGO_EXITOSO.resolveFor(actor).waitUntilVisible().getText());
    }

    public static Question<String> mensajeError() {
        return Question.about("el mensaje de error de pago")
                .answeredBy(actor -> PaginaPagos.MENSAJE_ERROR_PAGO.resolveFor(actor).waitUntilVisible().getText());
    }

    private PreguntasPagos() {}
}