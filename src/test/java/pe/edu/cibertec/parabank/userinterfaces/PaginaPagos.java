package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaPagos {

    public static final Target ENLACE_BILL_PAY = Target.the("enlace Bill Pay").located(By.linkText("Bill Pay"));

    // Campos del beneficiario
    public static final Target INPUT_NOMBRE_BENEFICIARIO = Target.the("nombre del beneficiario").located(By.name("payee.name"));
    public static final Target INPUT_DIRECCION_BENEFICIARIO = Target.the("dirección del beneficiario").located(By.name("payee.address.street"));
    public static final Target INPUT_CIUDAD_BENEFICIARIO = Target.the("ciudad del beneficiario").located(By.name("payee.address.city"));
    public static final Target INPUT_ESTADO_BENEFICIARIO = Target.the("estado del beneficiario").located(By.name("payee.address.state"));
    public static final Target INPUT_CODIGO_POSTAL_BENEFICIARIO = Target.the("código postal del beneficiario").located(By.name("payee.address.zipCode"));
    public static final Target INPUT_TELEFONO_BENEFICIARIO = Target.the("teléfono del beneficiario").located(By.name("payee.phoneNumber"));
    public static final Target INPUT_CUENTA_BENEFICIARIO = Target.the("cuenta del beneficiario").located(By.name("payee.accountNumber"));
    public static final Target INPUT_VERIFICAR_CUENTA = Target.the("verificar cuenta del beneficiario").located(By.name("verifyAccount"));
    public static final Target INPUT_MONTO = Target.the("monto del pago").located(By.name("amount"));

    // Selector de cuenta origen
    public static final Target SELECT_CUENTA_ORIGEN_PAGO = Target.the("selector de cuenta origen").located(By.name("fromAccountId"));

    public static final Target BOTON_ENVIAR_PAGO = Target.the("botón Send Payment").located(By.xpath("//input[@value='Send Payment']"));

    // Resultados
    public static final Target TITULO_PAGO_EXITOSO = Target.the("título de pago exitoso").located(By.cssSelector("#billpayResult h1"));
    public static final Target MENSAJE_PAGO_EXITOSO = Target.the("mensaje de pago exitoso").located(By.cssSelector("#billpayResult p"));
    public static final Target MENSAJE_ERROR_PAGO = Target.the("mensaje de error de pago").locatedBy("//span[contains(@class,'error') and contains(text(),'The account numbers do not match')]");

    private PaginaPagos() {
    }
}