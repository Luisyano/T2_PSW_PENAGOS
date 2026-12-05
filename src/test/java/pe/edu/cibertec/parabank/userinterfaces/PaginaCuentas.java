package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaCuentas {

    // Enlaces del menú principal
    public static final Target ENLACE_OPEN_NEW_ACCOUNT = Target.the("enlace Open New Account").located(By.linkText("Open New Account"));
    public static final Target ENLACE_TRANSFER_FUNDS = Target.the("enlace Transfer Funds").located(By.linkText("Transfer Funds"));
    public static final Target ENLACE_ACCOUNTS_OVERVIEW = Target.the("enlace Accounts Overview").located(By.linkText("Accounts Overview"));

    // Pantalla de Apertura de Cuenta
    public static final Target SELECT_TIPO_CUENTA = Target.the("selector de tipo de cuenta").located(By.id("type"));
    public static final Target SELECT_CUENTA_ORIGEN = Target.the("selector de cuenta origen").located(By.id("fromAccountId"));
    public static final Target BOTON_ABRIR_CUENTA = Target.the("botón Open New Account").located(By.xpath("//input[@value='Open New Account']"));

    // Resultados de Apertura
    public static final Target TITULO_CUENTA_ABIERTA = Target.the("título de cuenta abierta").located(By.cssSelector("#openAccountResult h1"));
    public static final Target NUEVO_NUMERO_CUENTA = Target.the("nuevo número de cuenta").located(By.id("newAccountId"));

    // Pantalla de Transferencia
    public static final Target INPUT_MONTO_TRANSFERENCIA = Target.the("campo monto a transferir").located(By.id("amount"));
    public static final Target SELECT_CUENTA_DESTINO = Target.the("selector de cuenta destino").located(By.id("toAccountId"));
    public static final Target BOTON_TRANSFERIR = Target.the("botón Transfer").located(By.xpath("//input[@value='Transfer']"));

    // Resultados de Transferencia
    public static final Target TITULO_TRANSFERENCIA = Target.the("título de transferencia").located(By.cssSelector("#showResult h1"));
    public static final Target MENSAJE_TRANSFERENCIA = Target.the("mensaje de transferencia").located(By.cssSelector("#showResult p"));

    // Tabla de resumen de cuentas (Accounts Overview)
    public static final Target PRIMER_ENLACE_CUENTA = Target.the("primer enlace de cuenta").located(By.xpath("//table[@id='accountTable']//a"));
    public static final Target SALDO_CUENTA = Target.the("saldo de la cuenta").locatedBy("//table[@id='accountTable']//tr[td/a[text()='{0}']]/td[2]");

    private PaginaCuentas() {
    }
}