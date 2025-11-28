package model;

import java.util.ArrayList;
import java.util.Objects;

public class Insumo_db {


    private int registro;
    private int matricula_fornecedor;
    private String nome;
    private String categoria;
    private String marca;
    private String descriçao;

    public Insumo_db(int registro, int matricula_fornecedor, String nome, String categoria, String marca, String descriçao) {
        this.registro = registro;
        this.matricula_fornecedor = matricula_fornecedor;
        this.nome = nome;
        this.categoria = categoria;
        this.marca = marca;
        this.descriçao = descriçao;
    }

    public String getNome() {
        return nome;
    }

    public String getcategoria() {
        return categoria;
    }

    public int getRegistro() {
        return registro;
    }

    public int getMatricula_fornecedor() {
        return matricula_fornecedor;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getMarca() {
        return marca;
    }

    public String getDescriçao() {
        return descriçao;
    }

    // PASSO 1: Sobrescreva o método equals()
    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        Insumo_db that = (Insumo_db) o;

        return Objects.equals(registro, that.registro);
    }

    @Override
    public int hashCode() {
        // Gera um hash code baseado no mesmo campo usado no .equals()
        return Objects.hash(nome);
    }

    @Override
    public String toString() {
        return "Registro: "+registro+"\nNome: "+ nome+ "\nCategoria: "+ categoria + "\nDescriçao: "+ descriçao+ "\nMatricula Fornecedor: "+ matricula_fornecedor;
    }


    public void setCodigo(int codigonovo) {
        this.registro = codigonovo;
    }
}
