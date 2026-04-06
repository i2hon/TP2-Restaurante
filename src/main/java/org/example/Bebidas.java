package org.example;

public class Bebidas {
    private String nombre;
    private double precio=0.0;

    public Bebidas(String nombre, double precio){
        validarPrecio(precio);
        this.nombre=nombre;
        this.precio=precio;
    }

    public void validarPrecio(double precio){
        if(precio<=0.0){
            throw new IllegalStateException("El precio no pede ser menor o ser 0");
        }
    }
    public double getPrecio(){

        return precio;
    }

}
