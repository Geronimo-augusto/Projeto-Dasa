package repository;

import com.google.gson.reflect.TypeToken;
import controller.Util_dao;
import model.Entrada_db;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class EntradaRepo_db {
    private final String caminhoArquivo = "saves/Entradas.json";
    private List<Entrada_db> entradaEmMemoria;
    private int proximoId;
    Util_dao util = new Util_dao();

    public EntradaRepo_db() {
        this.entradaEmMemoria = carregarDoArquivo();
    }

    private List<Entrada_db> carregarDoArquivo() {
        Type tipoLista = new TypeToken<ArrayList<Entrada_db>>() {}.getType();
        List<Entrada_db> entrada = util.carregarJson(caminhoArquivo, tipoLista);
        return (entrada != null) ? entrada : new ArrayList<>();
    }

    private int calcularProximoId() {
        if (entradaEmMemoria.isEmpty()) {
            return 1;
        }
        // Encontra o maior ID na lista carregada e retorna o próximo número
        return entradaEmMemoria.stream()
                .mapToInt(Entrada_db::getId)
                .max()
                .orElse(0) + 1;
    }

    public void subistituir(Entrada_db entrada){

        if (this.entradaEmMemoria.contains(entrada)) {
            int index = this.entradaEmMemoria.indexOf(entrada);
            this.entradaEmMemoria.set(index ,entrada);
            System.out.println("aki2");
            util.salvarListaCompletaJson(this.entradaEmMemoria, caminhoArquivo);
        }

    }

    public void adicionar(Entrada_db entrada ) {
        this.proximoId = calcularProximoId();
        if (this.entradaEmMemoria.contains(entrada)) {
            System.out.println("AVISO: Tentativa de adicionar um usuário duplicado: " + entrada.getId());
            return;
        }

        entrada.setId(this.proximoId++); // Usa e incrementa o ID
        this.entradaEmMemoria.add(entrada);
        util.salvarListaCompletaJson(this.entradaEmMemoria, caminhoArquivo);
    }



    public List<Entrada_db> getTodos() {
        return this.entradaEmMemoria;
    }

    public int getProximoId() {
        return this.proximoId;
    }
}
