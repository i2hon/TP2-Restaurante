package org.example;

import accesos.*;
import io.mailtrap.client.MailtrapClient;
import io.mailtrap.config.MailtrapConfig;
import io.mailtrap.factory.MailtrapClientFactory;

import java.util.Scanner;

public class Menu {

    final String TOKEN = "d5c899e3a6d30418c0bafc7d087f0cf8";
    final MailtrapConfig config = new MailtrapConfig.Builder()
            .sandbox(true)
            .inboxId(4480239L)
            .token(TOKEN)
            .build();
    final MailtrapClient client = MailtrapClientFactory.createMailtrapClient(config);
    final EnviarGmail gmail = new MailTrap(client);

    Tarjeta tarjeta = new Visa();

    //investige y este es el scanf de java
    private Scanner scanner = new Scanner(System.in);

    // este es el menu donde escojes el tipo de archivo que vas a crear
    public void menuInicio() {
        int opcion=0;
        while (opcion != 4){
            System.out.println("\nMenu Principal\n1 - Restaurante (Archivo)\n2 - Restaurante (Base de Datos)"+
                    "\n3 - Finalizar\nOpción: ");
            opcion = scanner.nextInt();
            //abre el menu corespondiente al tipo de archivo que hayas escogido
            switch (opcion) {
                case 1:
                    menuArchivo();
                    break;
                case 2:
                    menuDao();
                    break;
                case 3:
                    System.out.println("Finalizando");
                    break;
                default:
                    System.out.println("Opción inválida");
            }

        }
    }

    //menu de archivo
    public void menuArchivo() {
        Pedido pedido = new Pedido();
        int opcion=0;
        while (opcion != 4){
            System.out.println("\nMenu Archivo");
            System.out.println("1 - Agregar bebida\n2 - Agregar Plato\n3 - Confirmar pedido" +
                    "\n4 - Volver\n Opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    pedido.agregarBebida(new Bebidas("Coca", 100), 1);
                    System.out.println("Bebida agregada");
                    break;

                case 2:
                    pedido.agregarPlato(new Platos("Pizza", 150), 1);
                    System.out.println("Plato agregado");
                    break;

                case 3:
                    pedido.confirmarPedido();
                    Pago pago = new Pago(pedido, tarjeta, 0.02,new RegistroPagoArchivo(), gmail);

                    double total = pago.calcularTotal();
                    System.out.println("Total: " + total);
                    return; // vuelve al menú principal

                case 4:
                    System.out.println("Regresando al menu principal");
                    break;

                default:
                    System.out.println("Opción inválida");
            }
        }
    }

    //menu de base de datos
    public void menuDao() {
        Pedido pedido = new Pedido();
        int opcion = 0;

        while (opcion != 4){
            System.out.println("\nMenu Dao");
            System.out.println("1 - Agregar bebida\n2 - Agregar Plato\n3 - Confirmar pedido" +
                    "\n4 - Volver\n Opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    pedido.agregarBebida(new Bebidas("Coca", 100), 1);
                    System.out.println("Bebida agregada");
                    break;

                case 2:
                    pedido.agregarPlato(new Platos("Pizza", 150), 1);
                    System.out.println("Plato agregado");
                    break;

                case 3:
                    pedido.confirmarPedido();
                    RegistroPagoDAO dao = new RegistroPagoDAO(new FacturasDAOJDBC());
                    Pago pago = new Pago(pedido, tarjeta, 0.02, dao, gmail);

                    double total = pago.calcularTotal();
                    System.out.println("Total: " + total);
                    return;

                case 4:
                    System.out.println("Regresando al menu principal");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        }
    }
}
