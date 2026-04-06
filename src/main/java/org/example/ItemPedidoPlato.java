package org.example;

public class ItemPedidoPlato extends ItemPedido{
    private Platos plato;

    public ItemPedidoPlato(Platos plato, int cantidad){
        super(cantidad);
        this.plato = plato;
    }


    public double totalPlatos(){
        return calcularTotal();
    }

    public double calcularTotal(){
        return plato.getPrecio()*cantidad;
    }
}
