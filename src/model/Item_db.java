package model;

import java.util.ArrayList;
import java.util.Objects;

public class Item_db {


    private int numero_pedido;
    private int insumo;
    private int quantidade;

    public Item_db(int numero_pedido, int insumo, int quantidade) {
        this.numero_pedido = numero_pedido;
        this.insumo = insumo;
        this.quantidade = quantidade;
    }

    public int getNumero_pedido() {
        return numero_pedido;
    }

    public int getInsumo() {
        return insumo;
    }

    public int getQuantidade() {
        return quantidade;
    }

    // PASSO 1: Sobrescreva o método equals()
    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        Item_db that = (Item_db) o;

        return Objects.equals(numero_pedido, that.numero_pedido) && Objects.equals(insumo,that.insumo);
    }

    // PASSO 2: Sobrescreva o método hashCode()
    // A regra é: se dois objetos são .equals(), eles DEVEM ter o mesmo hashCode.
    @Override
    public int hashCode() {
        // Gera um hash code baseado no mesmo campo usado no .equals()
        return Objects.hash(numero_pedido, insumo);
    }
    @Override
    public String toString() {
        return "Numero Pedido: "+numero_pedido+"\nInsumo: "+ insumo+ "\nQuantidade: "+ quantidade;
    }



}
