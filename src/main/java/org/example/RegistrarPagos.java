package org.example;

import java.time.LocalDate;

public interface RegistrarPagos {
    void registrarPago(LocalDate fecha, double total);
}
