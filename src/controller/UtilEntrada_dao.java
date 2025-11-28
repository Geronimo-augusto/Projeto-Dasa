package controller;

import repository.EntradaRepo_db;
import model.Entrada_db;

import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static view.TelaAddEntrada_GUI.*;
import static view.TelaAddEntrada_GUI.nivelEntrada;
import static view.TelaEntrada_GUI.tabelaEntrada;

public class UtilEntrada_dao {
    private int codigo = Integer.parseInt(Objects.requireNonNull(codigoInsumoEn.getSelectedItem()).toString());
    private int quantidadeI = Integer.parseInt(quantidade.getText());
    private double valor = Double.parseDouble(valorUnidade.getText());
    private String lote = loteEntrada.getText();
    private String data = dataVenci.getText();
    private String corredor = Objects.requireNonNull(corredorEntrada.getSelectedItem()).toString();
    private String pratileira = Objects.requireNonNull(pratileiraEntrada.getSelectedItem()).toString();
    private String nivel = Objects.requireNonNull(nivelEntrada.getSelectedItem()).toString();
    private String local = corredor+"-"+pratileira+"-"+nivel;
    private int id= setId();;

    private EntradaRepo_db repo = new EntradaRepo_db();
    private Entrada_db entrada = new Entrada_db(id,codigo, quantidadeI, valor, lote, data, local);


    public void addEntrada() {
        repo.adicionar(entrada);
    }

    public void alterarEntrada(){
        repo.subistituir(entrada);
    }

    private int setId(){
        DefaultTableModel model = (DefaultTableModel) tabelaEntrada.getModel();
        int linhasSelecionada =  tabelaEntrada.getSelectedRow();
        return (int) model.getValueAt(linhasSelecionada,0);
    }

    public List<Object> getValuesEntrada() {
        List<Object> values = new ArrayList<>();

        System.out.println("Id que ta sendo colocando"+id);
        values.add(id);
        values.add(codigo);
        values.add(quantidadeI);
        values.add(valor);
        values.add(lote);
        values.add(data);
        values.add(local);
        return values;

    }


}
