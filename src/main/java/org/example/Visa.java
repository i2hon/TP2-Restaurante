package org.example;

public class Visa implements Tarjeta{
    @Override
    public Double descuento(double totalBebida, double totalPlato) {
        return totalBebida * 0.03;
    }
}
