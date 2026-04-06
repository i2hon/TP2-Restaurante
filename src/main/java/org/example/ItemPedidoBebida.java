package org.example;

public class ItemPedidoBebida extends ItemPedido{
    private Bebidas bebida;

    public ItemPedidoBebida(Bebidas bebida, int cantidad){
        super(cantidad);
        this.bebida = bebida;
    }

    public double totalBebidas() {
        return calcularTotal();
    }

    public double calcularTotal(){
        return bebida.getPrecio()*cantidad;
    }
}
