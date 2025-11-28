package model;

import java.util.Objects;

public class Entrada_db {
    private int id;
    private int insumo;
    private int quantidade;
    private double valor_unidade;
    private String lote;
    private String data_vencimento;
    private String local_armazenamento;

    public Entrada_db(int id ,int insumo, int quantidade, double valor_unidade, String lote, String data_vencimento, String local_armazenamento) {
        this.id = id;
        this.insumo = insumo;
        this.quantidade = quantidade;
        this.valor_unidade = valor_unidade;
        this.lote = lote;
        this.data_vencimento = data_vencimento;
        this.local_armazenamento = local_armazenamento;
    }

    public Entrada_db( int insumo, int quantidade, double valor_unidade, String lote, String data_vencimento, String local_armazenamento) {
        this.insumo = insumo;
        this.quantidade = quantidade;
        this.valor_unidade = valor_unidade;
        this.lote = lote;
        this.data_vencimento = data_vencimento;
        this.local_armazenamento = local_armazenamento;
    }

    public int getId() {
        return id;
    }

    public int getInsumo() {
        return insumo;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getValor_unidade() {
        return valor_unidade;
    }

    public String getLote() {
        return lote;
    }

    public String getData_vencimento() {
        return data_vencimento;
    }

    public String getLocal_armazenamento() {
        return local_armazenamento;
    }

    public void setId(int id) {
        this.id = id;
    }
    // PASSO 1: Sobrescreva o método equals()
    @Override
    public boolean equals(Object o) {
        // 1. Verifica se é o mesmo objeto em memória
        if (this == o) return true;
        // 2. Verifica se o objeto comparado é nulo ou de uma classe diferente
        if (o == null || getClass() != o.getClass()) return false;

        // 3. Converte o objeto para a nossa classe para podermos acessar os campos
        Entrada_db that = (Entrada_db) o;

        // 4. A REGRA DE NEGÓCIO: Dois usuários são considerados IGUAIS
        //    se seus nomes forem iguais. Use um campo que deve ser único!
        return Objects.equals(id, that.id) && Objects.equals(insumo, that.insumo);
    }

    // PASSO 2: Sobrescreva o método hashCode()
    // A regra é: se dois objetos são .equals(), eles DEVEM ter o mesmo hashCode.
    @Override
    public int hashCode() {
        // Gera um hash code baseado no mesmo campo usado no .equals()
        return Objects.hash(id, insumo);
    }

    @Override
    public String toString() {
        return "Encomenda: "+ id+ "\nInsumo: "+ insumo+"\nQuantidade: "+ quantidade+"\nValor unidade: "+ valor_unidade+
                "\nLote: "+lote+"\nData: "+data_vencimento+ "\nLocal armazem: "+ local_armazenamento;
    }




}
