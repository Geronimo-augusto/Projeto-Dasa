package controller;

import model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.List;

import static view.TelaEntrada_GUI.tabelaEntrada;
import static view.TelaMercadoria_GUI.tabelaFornecedor;
import static view.TelaMercadoria_GUI.tabelaInsumo;
import static view.TelaPedidos_GUI.tabelaItens;
import static view.TelaPedidos_GUI.tabelaPedido;
import static view.TelaSaida_GUI.TabelaSaida;

public class UtilTabela_dao {
    private final Util_dao util = new Util_dao();


    private <T> Object[][] infosTabela(String caminhoArquivo, Type tipoDaLista) {
        List<T> listaDeObjetos = util.carregarJson(caminhoArquivo, tipoDaLista);

        // lista vazia ou nula, retorna uma tabela vazia
        if (listaDeObjetos == null || listaDeObjetos.isEmpty()) {
            return new Object[0][0]; // Formato correto para uma JTable sem dados
        }
        // Reflection para descobrir os campos da classe e determinar o número de colunas
        T primeiroObjeto = listaDeObjetos.getFirst();
        Field[] campos = primeiroObjeto.getClass().getDeclaredFields();
        int numeroDeColunas = campos.length;
        int numeroDeLinhas = listaDeObjetos.size();

        Object[][] tabelaDeDados = new Object[numeroDeLinhas][numeroDeColunas];

        try {
            for (int i = 0; i < numeroDeLinhas; i++) {
                T objetoAtual = listaDeObjetos.get(i);
                for (int j = 0; j < numeroDeColunas; j++) {
                    Field campoAtual = campos[j];
                    campoAtual.setAccessible(true);
                    Object valorDoCampo = campoAtual.get(objetoAtual);
                    tabelaDeDados[i][j] = valorDoCampo;
                }
            }
        } catch (IllegalAccessException e) {
            System.err.println("Erro de Reflection ao acessar o valor de um campo.");
            e.printStackTrace();
            return new Object[0][0]; // Retorna tabela vazia em caso de erro
        }

        return tabelaDeDados;
    }

    public void carregarTabelaEntrada(){
        tabelaEntrada.setModel(new javax.swing.table.DefaultTableModel(infosTabela("saves/Entradas.Json", Entrada_db.class), new String [] {
                "encomenda", "insumo", "quantidade", "valor_unidade", "lote", "data vencimento", "local armazenamento"
        }));
        tabelaEntrada.setSelectionMode((ListSelectionModel.MULTIPLE_INTERVAL_SELECTION));
    }

    public void carregarTabelaInsumos(){
        tabelaInsumo.setModel(new javax.swing.table.DefaultTableModel(infosTabela("saves/Insumos.Json", Insumo_db.class), new String [] {
                "registro", "nome", "categoria", "marca", "descriçao", "matricula_fornecedor"}));
        tabelaInsumo.setSelectionMode((ListSelectionModel.MULTIPLE_INTERVAL_SELECTION));
    }

    public void carregarTabelaFornecedores(){
        tabelaFornecedor.setModel(new javax.swing.table.DefaultTableModel(infosTabela("saves/Fornecedores.Json", Fornecedor_db.class), new String [] {"matricula", "nome", "Telefone", "email"}));
        tabelaFornecedor.setSelectionMode((ListSelectionModel.MULTIPLE_INTERVAL_SELECTION));
    }

    public void carregarTabelaPedidos(){
        tabelaPedido.setModel(new javax.swing.table.DefaultTableModel(infosTabela("saves/Pedidos.Json", Pedido_db.class), new String [] {"numero", "data pedido", "grau urgencia", "unidade de destino"}));
        tabelaPedido.setSelectionMode((ListSelectionModel.MULTIPLE_INTERVAL_SELECTION));
    }

    public void carregarTabelaItens(){
        tabelaItens.setModel(new javax.swing.table.DefaultTableModel(infosTabela("saves/Itens.Json", Item_db.class), new String [] {"numero pedido", "insumo", "quantidade"}));
        tabelaItens.setSelectionMode((ListSelectionModel.MULTIPLE_INTERVAL_SELECTION));
    }

    public void carregarTabelaSaida(){
        TabelaSaida.setModel(new javax.swing.table.DefaultTableModel(infosTabela("saves/Saidas.Json", Saida_db.class), new String [] {"entrega", "pedido", "Data Saída", "Status"}));
        TabelaSaida.setSelectionMode((ListSelectionModel.MULTIPLE_INTERVAL_SELECTION));
    }


    public void remover(JTable tabela) {
        DefaultTableModel model = (DefaultTableModel) tabela.getModel();
        int [] linhasSelecionadas = tabela.getSelectedRows();

        if(linhasSelecionadas.length > 0 ){
            int confirmacao = JOptionPane.showConfirmDialog(
                    null,
                    "Tem certeza que deseja remover " + linhasSelecionadas.length + " linha(s)?",
                    "Confirmar Exclusão",
                    JOptionPane.YES_NO_OPTION
            );
            if(confirmacao == JOptionPane.YES_OPTION){
                for (int i  = linhasSelecionadas.length-1; i>=0;i--){
                    model.removeRow(linhasSelecionadas[i]);
                }
            }
        }
    }
    public void filtrarTabela(JTable tabela){
        String filtro =JOptionPane.showInputDialog(null,"digite o filtro: ");
        DefaultTableModel model = (DefaultTableModel) tabela.getModel();
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        tabela.setRowSorter(sorter);
        if (filtro.trim().isEmpty()) {
            // Se o campo estiver vazio, remove o filtro
            sorter.setRowFilter(null);
        } else {
            // Aplica um filtro que ignora maiúsculas/minúsculas
            // O filtro busca o texto em TODAS as colunas
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + filtro));
        }
    }


    public void setRowData(List<Object> values, TableModel model, int rowIndex) {
        int columnCount = model.getColumnCount();
        for (int i = 0; i < columnCount; i++) {
            model.setValueAt(values.get(i),rowIndex, i);
        }

    }

    public void alterarTabela(List<Object> values,JTable tabela ){

        DefaultTableModel model = (DefaultTableModel) tabela.getModel();
        int [] linhasSelecionadas = tabela.getSelectedRows();
        if(linhasSelecionadas.length > 0 ){
            int confirmacao = JOptionPane.showConfirmDialog(
                    null,
                    "Tem certeza que deseja mudar " + linhasSelecionadas.length + " linha(s)?",
                    "Confirmar mudança",
                    JOptionPane.YES_NO_OPTION
            );
            if(confirmacao == JOptionPane.YES_OPTION){

                for (int i  = linhasSelecionadas.length-1; i>=0;i--){
                    // Object[] rowdata = getRowData(model, linhasSelecionadas[i]);
                    setRowData(values,model, linhasSelecionadas[i]);
                }
            }
        }

    }

}
