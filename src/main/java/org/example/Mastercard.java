package org.example;

public class Mastercard implements Tarjeta{
    @Override
    public Double descuento(double totalBebida, double totalPlato) {
        return totalPlato * 0.02;
    }
}
