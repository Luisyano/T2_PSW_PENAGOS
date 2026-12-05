package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.parabank.userinterfaces.PaginaPagos;

public class PreguntasPagos {
    public static Question<String> tituloPago() {
        return Text.of(PaginaPagos.TITULO_PAGO_EXITOSO);
    }

    public static Question<String> mensajePago() {
        return Text.of(PaginaPagos.MENSAJE_PAGO_EXITOSO);
    }

    public static Question<String> mensajeError() {
        return Text.of(PaginaPagos.MENSAJE_ERROR_PAGO);
    }

    private PreguntasPagos() {}
}