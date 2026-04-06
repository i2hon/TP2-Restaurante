package org.example;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

public class RestauranteTest {
    @Test
    void calculoConVisa() {
        Bebidas bebida = new Bebidas("Coca", 100);
        Platos plato = new Platos("Pizza", 200);
        Pedido pedido = new Pedido();
        pedido.agregarBebida(bebida, 2);
        pedido.agregarPlato(plato, 1);
        pedido.confirmarPedido();

        Pago pago = new Pago(pedido, new Visa(), 0.02, new FakeArchivo(), new FakeGmail());

        /*coca = 2*100 = 200
        pizza = 200
        visa = total - (precioBebidas * 0.03)
        propina = (visa) * 0.02
        total = visa + propina = 394.0 + 7.88 = 401.88
        */

        double total = pago.calcularTotal();
        assertEquals(401.88, total);
    }

    @Test
    void calculoConMastercard() {
        Bebidas bebida = new Bebidas("Coca", 100);
        Platos plato = new Platos("Pizza", 200);
        Pedido pedido = new Pedido();
        pedido.agregarBebida(bebida, 2);
        pedido.agregarPlato(plato, 1);
        pedido.confirmarPedido();

        Pago pago = new Pago(pedido, new Mastercard(), 0.03, new FakeArchivo(), new FakeGmail());

        /*coca = 2*100 = 200
        pizza = 200
        Mastercard = total - (precioPlato * 0.02)
        propina = (Mastercard) * 0.03
        total = Mastercard + propina = 396.0 + 11.88 = 407.88
        */

        double total = pago.calcularTotal();
        assertEquals(407.88, total);
    }

    @Test
    void calculoConComarcaPlus() {
        Bebidas bebida = new Bebidas("Coca", 100);
        Platos plato = new Platos("Pizza", 200);
        Pedido pedido = new Pedido();
        pedido.agregarBebida(bebida, 2);
        pedido.agregarPlato(plato, 1);
        pedido.confirmarPedido();

        Pago pago = new Pago(pedido, new ComarcaPlus(), 0.05, new FakeArchivo(), new FakeGmail());

        /*coca = 2*100 = 200
        pizza = 200
        ComarcaPlus = total - ((precioBebidas + precioPlato) * 0.02)
        propina = (ComarcaPlus) * 0.05
        total = ComarcaPlus + propina = 392.0 + 19.6 = 411.6
        */

        double total = pago.calcularTotal();
        assertEquals(411.6, total);
    }

    @Test

    void calculoConOtro() {
        Bebidas bebida = new Bebidas("Coca", 100);
        Platos plato = new Platos("Pizza", 200);
        Pedido pedido = new Pedido();
        pedido.agregarBebida(bebida, 2);
        pedido.agregarPlato(plato, 1);
        pedido.confirmarPedido();

        Pago pago = new Pago(pedido, new Viedma(), 0.02, new FakeArchivo(), new FakeGmail());

        /*coca = 2*100 = 200
        pizza = 200
        propina = total * 0.02
        total = (precioBebidas + precioPlato) + propina = 400 + 8 = 408.0
        */

        double total = pago.calcularTotal();
        assertEquals(408.0, total);
    }

    @Test
    void comprobarPrecioPlatos() {
        assertThrows(IllegalStateException.class, () -> {
            new Platos("Pizza", 0);
        });
    }

    @Test
    void comprobarPrecioBebidas() {
        assertThrows(IllegalStateException.class, () -> {
            new Bebidas("Coca", -123);
        });
    }

    @Test
    void comprobarCantidadBebidas() {
        Bebidas bebidaP = new Bebidas("Coca", 12);
        assertThrows(IllegalStateException.class, () -> {
            new ItemPedidoBebida(bebidaP, 0);
        });
    }

    @Test
    void comprobarCantidadPlatos() {
        Platos platoP = new Platos("Pizza", 23);
        assertThrows(IllegalStateException.class, () -> {
            new ItemPedidoPlato(platoP, -1);
        });
    }

    @Test
    void comprobarPropinaPago() {
        Pedido pedido = new Pedido();
        pedido.confirmarPedido();

        assertThrows(IllegalArgumentException.class, () -> {
            new Pago(pedido, new Visa(), 0.0, new FakeArchivo(), new FakeGmail());
        });
    }

    @Test
    void agregarBebidaPedido(){
        Bebidas bebidaP = new Bebidas("coca", 23);
        Pedido pedido = new Pedido();
        //se comprobara el espacio inicial con el espacio despues de intentar agregar la bebida
        int inicio = pedido.cantidadItems();
        pedido.agregarBebida(bebidaP,1);
        assertEquals(inicio+1, pedido.cantidadItems());
    }

    @Test
    void agregarPlatoPedido(){
        Platos platoP= new Platos("Pastel", 23);
        Pedido pedido = new Pedido();
        //se comprobara el espacio inicial con el espacio despues de intentar agregar el plato
        int inicio = pedido.cantidadItems();
        pedido.agregarPlato(platoP,1);
        assertEquals(inicio+1, pedido.cantidadItems());
    }

    @Test
    void PagoFakeArchivo() throws Exception {
        FakeArchivo fake = new FakeArchivo();

        Pedido pedido = new Pedido();
        pedido.agregarBebida(new Bebidas("Coca", 100), 1);
        pedido.confirmarPedido();

        Pago pago = new Pago(pedido, new Visa(), 0.02, fake, new FakeGmail());

        double total = pago.calcularTotal();

        assertEquals(fake.recuperarFecha(), LocalDate.now());
        assertEquals(total, fake.getTotal());
    }

    @Test
    void PagoConFakeDAO() {
        FakeFacturaDAO fake = new FakeFacturaDAO();
        RegistroPagoDAO falso = new RegistroPagoDAO(fake);
        //creoo el pedido
        Pedido pedido = new Pedido();
        pedido.agregarBebida(new Bebidas("Coca", 100), 1);
        pedido.confirmarPedido();
        Pago pago = new Pago(pedido, new Visa(), 0.02, falso, new FakeGmail());
        //lo uso para comprobar si se guardo el datos y el registro en true
        double total = pago.calcularTotal();

        assertEquals(fake.recuperarFecha(), LocalDate.now());
        assertEquals(total, fake.recuperarTotal());
    }

    @Test
    void EnviarGmailFake() {
        FakeGmail fakeMail = new FakeGmail();
        //creo el pedido
        Pedido pedido = new Pedido();
        pedido.agregarBebida(new Bebidas("Coca", 100), 1);
        pedido.confirmarPedido();

        Pago pago = new Pago(pedido, new Visa(), 0.02, new FakeArchivo(), fakeMail);
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String mensaje = LocalDate.now().format(formato) + " || " + pago.calcularTotal();

        //calculo total crea el mensaje
        pago.calcularTotal();
        //compruebo si se envio el mensaje
        assertEquals("pago realizado", fakeMail.cualAsunto());
        assertEquals("ian2honcharuk@gmail.com", fakeMail.cualDestinatario());
        assertEquals(fakeMail.cualMensaje(), mensaje);
    }
}