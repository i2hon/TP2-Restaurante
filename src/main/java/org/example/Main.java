package org.example;
import accesos.EnviarGmail;
import accesos.FacturasDAO;
import accesos.FacturasDAOJDBC;
import accesos.MailTrap;
import io.mailtrap.client.MailtrapClient;
import io.mailtrap.config.MailtrapConfig;
import io.mailtrap.factory.MailtrapClientFactory;
import io.mailtrap.model.request.emails.Address;
import io.mailtrap.model.request.emails.MailtrapMail;

import java.util.List;

    class Main {
        public static void main(String[] args) {
            Menu menu = new Menu();
            menu.menuInicio();
        }
    }

    class MailtrapJavaSDKTest {

    private static final String TOKEN = "d5c899e3a6d30418c0bafc7d087f0cf8";

    public static void main(String[] args) {
        Tarjeta tarjeta = new Visa();
        final MailtrapConfig config = new MailtrapConfig.Builder()
                .sandbox(true)
                .inboxId(4480239L)
                .token(TOKEN)
                .build();

        final MailtrapClient client = MailtrapClientFactory.createMailtrapClient(config);
        EnviarGmail GmailEnviar = new MailTrap(client);
        //FacturasDAO dao = new FacturasDAOJDBC();
        Bebidas bebida = new Bebidas("Coca", 100);
        Pedido pedido = new Pedido();
        pedido.agregarBebida(bebida, 1);
        Pago pago = new Pago(pedido, tarjeta, 0.02, new RegistroPagoArchivo(), GmailEnviar);
        double total = pago.calcularTotal();
        System.out.println("Total: " + total);
    }
}