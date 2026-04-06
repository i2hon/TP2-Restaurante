package org.example;

public abstract class ItemPedido {
    int cantidad;

    public ItemPedido(int cantidad){
        validadrCantidad(cantidad);
        this.cantidad=cantidad;
    }

    private void validadrCantidad(int cantidad) {
        if(cantidad<=0){
            throw new IllegalStateException("la cantidad no puede ser negativa o 0");
        }
    }

    public abstract double calcularTotal();

    public double totalBebidas(){
        return 0.0;
    }

    public double totalPlatos(){

        return 0.0;
    }


}