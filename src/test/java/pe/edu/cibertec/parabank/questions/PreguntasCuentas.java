package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas;

public class PreguntasCuentas {
    public static Question<String> tituloCuentaAbierta() { return Text.of(PaginaCuentas.TITULO_CUENTA_ABIERTA); }
    public static Question<String> tituloTransferencia() { return Text.of(PaginaCuentas.TITULO_TRANSFERENCIA); }
    public static Question<String> mensajeTransferencia() { return Text.of(PaginaCuentas.MENSAJE_TRANSFERENCIA); }

    private PreguntasCuentas() {}
}