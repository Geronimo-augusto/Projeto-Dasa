package model;

import java.util.Objects;

public class Fornecedor_db {


    private int matricula;
    private String nome;
    private String telefone;
    private String email;
    private String foto;

    public Fornecedor_db(int matricula, String nome, String telefone, String email,String foto) {
        this.matricula = matricula;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.foto = foto;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        Fornecedor_db that = (Fornecedor_db) o;

        return Objects.equals(matricula, that.matricula);
    }

    @Override
    public int hashCode() {
        // Gera um hash code baseado no mesmo campo usado no .equals()
        return Objects.hash(matricula);
    }


    @Override
    public String toString() {
        return "Matricula: "+matricula+"\nNome: "+ nome+ "\nTelefone: "+ telefone+"\nEmail: "+email;
    }


    public void setMatricula(int matriculaAntiga) {
        this.matricula = matriculaAntiga;
    }
}
