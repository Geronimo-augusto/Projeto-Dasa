package controller;

import model.Insumo_db;
import repository.InsumoRepo_db;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static view.TelaAddInsumo_GUI.*;
import static view.TelaAddInsumo_GUI.descricao;
import static view.TelaMercadoria_GUI.tabelaInsumo;

public class UtilInsumo_dao {
    UtilGui_dao utilGui = new UtilGui_dao();
    private static final String INSUMOS_PATH = "saves/Insumos.json";
    private int codigonovo = Integer.parseInt(codigoInsumo.getText());
    private int matricula = Integer.parseInt(Objects.requireNonNull(matriculaFornecedorBox.getSelectedItem()).toString());
    private String nome = nomeInsumo.getText();
    private String categoria = Objects.requireNonNull(categoriaInsumo.getSelectedItem()).toString();
    private String marca = marcaInsumo.getText();
    private String descricaoT = descricao.getText();
    private int codigoAntigo = setcodigo();

    private InsumoRepo_db repo = new InsumoRepo_db();

    private int setcodigo() {
        DefaultTableModel model = (DefaultTableModel) tabelaInsumo.getModel();
        int linhasSelecionada =  tabelaInsumo.getSelectedRow();
        return (int) model.getValueAt(linhasSelecionada,0);
    }

    public void addInsumo()  {
        Insumo_db insumo = new Insumo_db(codigonovo, matricula, nome, categoria, marca, descricaoT);
        repo.adicionar(insumo);
    }
    public void subistituirInsumo(){
        Insumo_db insumo = new Insumo_db(codigoAntigo, matricula, nome, categoria, marca, descricaoT);
        repo.substituir(insumo, codigonovo);
    }

    public List<Object> getValuesInsumo() {
        List<Object> values = new ArrayList<>();

        values.add(codigonovo);
        values.add(matricula);
        values.add(nome);
        values.add(categoria);
        values.add(marca);
        values.add(descricaoT);
        return values;
    }

}
