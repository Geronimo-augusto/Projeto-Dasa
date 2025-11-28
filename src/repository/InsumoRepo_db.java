package repository;

import com.google.gson.reflect.TypeToken;
import controller.Util_dao;
import model.Insumo_db;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class InsumoRepo_db {
    private final String caminhoArquivo = "saves/Insumos.json";
    private List<Insumo_db> insumosEmMemoria;
    Util_dao util = new Util_dao();

    public InsumoRepo_db() {
        this.insumosEmMemoria = carregarDoArquivo();
    }

    private List<Insumo_db> carregarDoArquivo() {
        Type tipoLista = new TypeToken<ArrayList<Insumo_db>>() {}.getType();
        List<Insumo_db> insumos = util.carregarJson(caminhoArquivo, tipoLista);
        return (insumos != null) ? insumos : new ArrayList<>();
    }

    private int calcularProximoRegistro() {
        if (insumosEmMemoria.isEmpty()) {
            return 1;
        }
        return insumosEmMemoria.stream()
                .mapToInt(Insumo_db::getRegistro)
                .max()
                .orElse(0) + 1;
    }

    public void substituir(Insumo_db insumo, int codigonovo) {
        if (this.insumosEmMemoria.contains(insumo)) {
            int index = this.insumosEmMemoria.indexOf(insumo);
            insumo.setCodigo(codigonovo);
            this.insumosEmMemoria.set(index, insumo);
            util.salvarListaCompletaJson(this.insumosEmMemoria, caminhoArquivo);
        }
    }

    public void adicionar(Insumo_db insumo) {
        // O equals de Insumo é baseado no NOME, então a checagem de duplicado será pelo nome.
        if (this.insumosEmMemoria.contains(insumo)) {
            System.out.println("AVISO: Tentativa de adicionar um insumo com nome duplicado: " + insumo.getNome());
            return;
        }
        this.insumosEmMemoria.add(insumo);
        util.salvarListaCompletaJson(this.insumosEmMemoria, caminhoArquivo);
    }

    public List<Insumo_db> getTodos() {
        return this.insumosEmMemoria;
    }


}
