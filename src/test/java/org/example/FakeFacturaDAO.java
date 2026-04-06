package org.example;

import accesos.FacturasDAO;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FakeFacturaDAO implements FacturasDAO {
    private LocalDate fecha;
    private double total;

    public void crearFactura(LocalDate fecha, double total){
        this.fecha = fecha;
        this.total = total;
    }

    double recuperarTotal(){
        return total;
    }

    LocalDate recuperarFecha(){
        return fecha;
    }
}
