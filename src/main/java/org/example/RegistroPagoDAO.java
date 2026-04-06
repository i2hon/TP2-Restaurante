package org.example;

import accesos.EnviarGmail;
import accesos.FacturasDAO;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class RegistroPagoDAO implements RegistrarPagos{
    private FacturasDAO dao;

    public RegistroPagoDAO (FacturasDAO dao){
        this.dao = dao;
    }

    @Override
    public void registrarPago(LocalDate fecha, double total) {

        dao.crearFactura(fecha, total);
    }
}
