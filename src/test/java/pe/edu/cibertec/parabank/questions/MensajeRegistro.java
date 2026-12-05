package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro;

public class MensajeRegistro {

    public static Question<String> deBienvenida() {
        return Text.of(PaginaRegistro.TITULO_BIENVENIDA);
    }

    public static Question<String> deExito() {
        return Text.of(PaginaRegistro.MENSAJE_EXITO);
    }

    public static Question<String> deError() {
        return Text.of(PaginaRegistro.MENSAJE_ERROR);
    }

    private MensajeRegistro() {
    }
}