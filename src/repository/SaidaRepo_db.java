package repository;

import com.google.gson.reflect.TypeToken;
import controller.Util_dao;
import model.Saida_db;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class SaidaRepo_db {
    private final String caminhoArquivo = "saves/Saidas.json";
    private List<Saida_db> saidasEmMemoria;
    private int proximoId;
    Util_dao util = new Util_dao();

    public SaidaRepo_db() {
        this.saidasEmMemoria = carregarDoArquivo();
    }

    private List<Saida_db> carregarDoArquivo() {
        Type tipoLista = new TypeToken<ArrayList<Saida_db>>() {}.getType();
        List<Saida_db> saidas = util.carregarJson(caminhoArquivo, tipoLista);
        return (saidas != null) ? saidas : new ArrayList<>();
    }

    private int calcularProximoId() {
        if (saidasEmMemoria.isEmpty()) {
            return 1;
        }
        // OBS: O getter getNumero_pedido() em Saida_db retorna 'entrega'.
        // Se isso for um erro, ajuste o nome do método em Saida_db.java.
        return saidasEmMemoria.stream()
                .mapToInt(Saida_db::getNumero_pedido) // Este método retorna 'entrega'
                .max()
                .orElse(0) + 1;
    }

    public void substituir(Saida_db saida, int entregaNova) {
        if (this.saidasEmMemoria.contains(saida)) {
            int index = this.saidasEmMemoria.indexOf(saida);
            saida.setEntrega(entregaNova);
            this.saidasEmMemoria.set(index, saida);
            util.salvarListaCompletaJson(this.saidasEmMemoria, caminhoArquivo);
        }
    }

    public void adicionar(Saida_db saida) {
        // O equals de Saida_db é composto por (entrega, pedido).
        if (this.saidasEmMemoria.contains(saida)) {
            System.out.println("AVISO: Tentativa de adicionar uma saida duplicada: " + saida.getNumero_pedido());
            return;
        }

        // Assumindo que o número da entrega é manual.
        // Se precisar ser automático, adicione um setEntrega(int entrega) em Saida_db
        // e use a lógica de calcularProximoId().

        this.saidasEmMemoria.add(saida);
        util.salvarListaCompletaJson(this.saidasEmMemoria, caminhoArquivo);
    }

    public List<Saida_db> getTodos() {
        return this.saidasEmMemoria;
    }
}
