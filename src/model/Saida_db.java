package model;

import java.util.Objects;

public class Saida_db {
    private int entrega;
    private int pedido;
    private String dataSaida;
    private String status;

    public Saida_db(int entrega, int pedido, String dataSaida, String status) {
        this.entrega = entrega;
        this.pedido = pedido;
        this.dataSaida = dataSaida;
        this.status = status;
    }

    public int getNumero_pedido() {
        return entrega;
    }

    public int getInsumo() {
        return pedido;
    }

    public String getQuantidade() {
        return dataSaida;
    }

    public String getStatus() {
        return status;
    }

    // PASSO 1: Sobrescreva o método equals()
    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        Saida_db that = (Saida_db) o;

        return Objects.equals(entrega, that.entrega) && Objects.equals(pedido,that.pedido);
    }

    // PASSO 2: Sobrescreva o método hashCode()
    // A regra é: se dois objetos são .equals(), eles DEVEM ter o mesmo hashCode.
    @Override
    public int hashCode() {
        // Gera um hash code baseado no mesmo campo usado no .equals()
        return Objects.hash(entrega, pedido);
    }
    @Override
    public String toString() {
        return "Numero Pedido: "+entrega+"\nInsumo: "+ pedido+ "\nQuantidade: "+ dataSaida;
    }

    public void setEntrega(int entregaNova) {
        this.entrega = entregaNova;
    }
}
