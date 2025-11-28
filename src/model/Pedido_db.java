package model;

import java.util.ArrayList;

public class Pedido_db {


    private int numero_pedido;
    private String data;
    private String grau_urgencia;
    private String unidade_destino;

    public Pedido_db(int numero_pedido, String data, String grau_urgencia, String unidade_destino) {
        this.numero_pedido = numero_pedido;
        this.data = data;
        this.grau_urgencia = grau_urgencia;
        this.unidade_destino = unidade_destino;
    }

    public int getNumero_pedido() {
        return numero_pedido;
    }

    public String getData() {
        return data;
    }

    public String getGrau_urgencia() {
        return grau_urgencia;
    }

    public String getUnidade_destino() {
        return unidade_destino;
    }



}


