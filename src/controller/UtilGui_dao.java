package controller;

import model.Fornecedor_db;
import model.Insumo_db;

import javax.swing.*;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import static view.TelaAddEntrada_GUI.codigoInsumoEn;
import static view.TelaAddInsumo_GUI.matriculaFornecedorBox;

public class UtilGui_dao {
    // Centraliza a dependência do DAO
    private final Util_dao util = new Util_dao();

    private <T> String[] parametrosComboBox(String nomeDoCampo, String caminhoArquivo , Type tipo){
        List<T> busca = util.carregarJson(caminhoArquivo, tipo);

        if (busca == null || busca.isEmpty()) {
            return new String[0];
        }
        List<String> valoresExtraidos = new ArrayList<>();

        for (T b : busca ){
            try{
                String nomeDoMetodoGetter = "get" + nomeDoCampo.substring(0, 1).toUpperCase() + nomeDoCampo.substring(1);
                Method metodo = b.getClass().getMethod(nomeDoMetodoGetter);

                Object valorRetornado = metodo.invoke(b);
                valoresExtraidos.add(String.valueOf(valorRetornado));
            } catch (Exception e){
                System.err.println("Erro de Reflection: Não foi possível encontrar ou acessar o método para o campo '" + nomeDoCampo + "' na classe " + b.getClass().getName());
                e.printStackTrace();
            }
        }
        return valoresExtraidos.toArray(new String[0]);
    }

    public void carregarBoxInsumo() {
        matriculaFornecedorBox.setModel(new DefaultComboBoxModel<>(parametrosComboBox("matricula", "saves/Fornecedores.json", Fornecedor_db.class)));
    }

    public void carregarBoxEntrada() {
        codigoInsumoEn.setModel(new DefaultComboBoxModel<>(parametrosComboBox("registro", "saves/Insumos.json", Insumo_db.class)));
    }

    private <T> boolean isDuplicado(T aVerificar, String caminhoArquivo, Class<T> tipoDoObjeto) {
        List<T> existentes = util.carregarJson(caminhoArquivo, tipoDoObjeto);
        return existentes != null && existentes.contains(aVerificar);
    }
}
