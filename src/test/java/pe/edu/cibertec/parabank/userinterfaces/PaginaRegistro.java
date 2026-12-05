package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaRegistro {

    public static final Target INPUT_NOMBRE = Target.the("campo nombre").located(By.id("customer.firstName"));
    public static final Target INPUT_APELLIDO = Target.the("campo apellido").located(By.id("customer.lastName"));
    public static final Target INPUT_DIRECCION = Target.the("campo dirección").located(By.id("customer.address.street"));
    public static final Target INPUT_CIUDAD = Target.the("campo ciudad").located(By.id("customer.address.city"));
    public static final Target INPUT_ESTADO = Target.the("campo estado").located(By.id("customer.address.state"));
    public static final Target INPUT_CODIGO_POSTAL = Target.the("campo código postal").located(By.id("customer.address.zipCode"));
    public static final Target INPUT_TELEFONO = Target.the("campo teléfono").located(By.id("customer.phoneNumber"));
    public static final Target INPUT_SSN = Target.the("campo SSN").located(By.id("customer.ssn"));

    public static final Target INPUT_USUARIO = Target.the("campo usuario").located(By.id("customer.username"));
    public static final Target INPUT_PASSWORD = Target.the("campo contraseña").located(By.id("customer.password"));
    public static final Target INPUT_CONFIRM_PASSWORD = Target.the("campo confirmar contraseña").located(By.id("repeatedPassword"));

    public static final Target BOTON_REGISTRAR = Target.the("botón Register").located(By.xpath("//input[@value='Register']"));

    public static final Target MENSAJE_ERROR = Target.the("mensaje de error").located(By.cssSelector("span.error"));
    public static final Target TITULO_BIENVENIDA = Target.the("título de bienvenida").located(By.cssSelector("#rightPanel h1"));
    public static final Target MENSAJE_EXITO = Target.the("mensaje de éxito").located(By.cssSelector("#rightPanel p"));

    private PaginaRegistro() {
    }
}