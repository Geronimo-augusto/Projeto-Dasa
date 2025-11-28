package controller;

import model.Fornecedor_db;
import repository.FornecedorRepo_db;

import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;

import static view.TelaAddFornecedor_GUI.*;
import static view.TelaMercadoria_GUI.tabelaFornecedor;

public class UtilFornecedor_dao {
    private static final String FORNECEDORES_PATH = "saves/Fornecedores.json";

    private int matricula = Integer.parseInt(matriculaFornecedor.getText());
    private String nome = nomeFornecedor.getText();
    private String emailf = email.getText();
    private String telfo = telefone.getText();
    private String foto = fotoFornecedor.getText();
    private int matriculaAntiga = setMatricula();

    private FornecedorRepo_db repo = new FornecedorRepo_db();

    private int setMatricula() {
        DefaultTableModel model = (DefaultTableModel) tabelaFornecedor.getModel();
        int linhasSelecionada =  tabelaFornecedor.getSelectedRow();
        return (int) model.getValueAt(linhasSelecionada,0);
    }

    public void addFornecedor() {
        Fornecedor_db fornecedor = new Fornecedor_db(matricula, nome, emailf, telfo, foto);
        repo.adicionar(fornecedor);
    }

    public void alterarFornecedor() {
        Fornecedor_db fornecedor = new Fornecedor_db(matriculaAntiga, nome, emailf, telfo, foto);
        repo.substituir(fornecedor, matriculaAntiga);
    }

    public List<Object> getValuesFornecedor() {
        List<Object> values = new ArrayList<>();

        values.add(matricula);
        values.add(nome);
        values.add(emailf);
        values.add(telfo);
        values.add(foto);

        return values;
    }

}
