package org.example;

import accesos.EnviarGmail;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class RegistroPagoGMAIL implements RegistrarPagos{
    private EnviarGmail gmail;

    public RegistroPagoGMAIL(EnviarGmail gmail){
        this.gmail = gmail;
    }

    @Override
    public void registrarPago(LocalDate fecha, double total) {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String mensaje = fecha.format(formato) + " || " + total;
        //llama al costructor MailTrap
        gmail.enviarEmail(
                "ian2honcharuk@gmail.com",
                "pago realizado",
                mensaje);
    }
}
