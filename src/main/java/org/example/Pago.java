package org.example;

import accesos.EnviarGmail;


import java.time.LocalDate;



public class Pago {
    private Pedido pedido;
    private Tarjeta tarjeta;//Visa, Mastercard, ComarcaPlus, Otra
    private double propina;//0.02(2%), 0.03(3%) o 0.05(5%)
    private RegistrarPagos registro;
    private RegistrarPagos gmail;


    public Pago(Pedido pedido, Tarjeta tarjeta, double propina, RegistrarPagos registro, EnviarGmail gmail){
        validarPropina(propina);
        this.pedido = pedido;
        this.tarjeta = tarjeta;
        this.propina = propina;
        this.registro = registro;
        this.gmail = new RegistroPagoGMAIL(gmail);
    }


    public double calcularTotal(){
        LocalDate hoy = LocalDate.now();
        double bebidas = pedido.precioBebida();
        double platos = pedido.precioPlato();
        double total = bebidas + platos;

        //Descuento
        total -= tarjeta.descuento(bebidas, platos);

        //total con propina
        total += total * propina;

        //se carga en la base de datos o el archivo
        registro.registrarPago(hoy, total);
        //se envia el gmail
        gmail.registrarPago(hoy, total);

        return total;
    }

    private void validarPropina(double propina){
        if(propina != 0.02 && propina != 0.03 && propina != 0.05){
            throw new IllegalArgumentException("Propina inválida: " + propina);
        }
    }

}