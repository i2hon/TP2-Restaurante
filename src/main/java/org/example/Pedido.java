package org.example;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private List<ItemPedido> pedido;
    private boolean confirmar;

    public Pedido(){
        pedido = new ArrayList<>();
        confirmar = false;
    }

    public void agregarBebida(Bebidas b, int cantidad){
        if(confirmar==false){
            pedido.add(new ItemPedidoBebida(b, cantidad));
        }
        else{
            throw new IllegalStateException("no se puede agregar bebidas a un pedido confirmado");
        }
    }

    public void agregarPlato(Platos p, int cantidad){
        if(confirmar==false) {
            pedido.add(new ItemPedidoPlato(p, cantidad));
        }
        else{
            throw new IllegalStateException("no se puede agregar platos a un pedido confirmado");
        }
    }
    public void confirmarPedido(){
        confirmar=true;
    }


    public double precioBebida(){
        double total=0;
        for(ItemPedido P: pedido){
            total+=P.totalBebidas();

        }
        return  total;
    }
    public double precioPlato(){
        double total=0;
        for(ItemPedido P: pedido){
            total+=P.totalPlatos();

        }
        return  total;
    }

    public double Total(){
        double total=0;
        for(ItemPedido P: pedido){
            total+=P.calcularTotal();

        }
        return  total;
    }

    public

    int cantidadItems(){
        return this.pedido.size();
    }
}