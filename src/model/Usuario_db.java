package model;


import java.util.ArrayList;
import java.util.Objects;

public class Usuario_db {
    private int id;
    private String  nome;
    private String senha;

    public Usuario_db(String nome, String senha){
        this.nome = nome;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public String getSenha() {
        return senha;
    }

    public int getId() {
        return id;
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
        Usuario_db that = (Usuario_db) o;

        // 4. A REGRA DE NEGÓCIO: Dois usuários são considerados IGUAIS
        //    se seus nomes forem iguais. Use um campo que deve ser único!
        return Objects.equals(nome, that.nome);
    }

    // PASSO 2: Sobrescreva o método hashCode()
    // A regra é: se dois objetos são .equals(), eles DEVEM ter o mesmo hashCode.
    @Override
    public int hashCode() {
        // Gera um hash code baseado no mesmo campo usado no .equals()
        return Objects.hash(nome);
    }

    @Override
    public String toString() {
        return "Nome: "+ nome+ "\nSenha: "+ senha;
    }
}
