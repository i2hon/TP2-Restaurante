package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FakeArchivo implements RegistrarPagos {
    private LocalDate fecha;
    private double total;

    @Override
    public void registrarPago(LocalDate fecha, double total) {
        this.fecha = fecha;
        this.total = total;
    }

    LocalDate recuperarFecha() {
        return fecha;
    }

    double getTotal() {

        return total;
    }
}
