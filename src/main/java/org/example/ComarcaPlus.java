package org.example;

public class ComarcaPlus implements Tarjeta{
    @Override
    public Double descuento(double totalBebida, double totalPlato) {
        return (totalBebida + totalPlato) * 0.02;
    }
}
