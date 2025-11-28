package repository;

import com.google.gson.reflect.TypeToken;
import controller.Util_dao;
import model.Fornecedor_db;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class FornecedorRepo_db {
    private final String caminhoArquivo = "saves/Fornecedores.json";
    private List<Fornecedor_db> fornecedoresEmMemoria;
    private int proximoId;
    Util_dao util = new Util_dao();

    public FornecedorRepo_db() {
        this.fornecedoresEmMemoria = carregarDoArquivo();
    }

    private List<Fornecedor_db> carregarDoArquivo() {
        Type tipoLista = new TypeToken<ArrayList<Fornecedor_db>>() {}.getType();
        List<Fornecedor_db> fornecedores = util.carregarJson(caminhoArquivo, tipoLista);
        return (fornecedores != null) ? fornecedores : new ArrayList<>();
    }

    private int calcularProximaMatricula() {
        if (fornecedoresEmMemoria.isEmpty()) {
            return 1;
        }
        return fornecedoresEmMemoria.stream()
                .mapToInt(Fornecedor_db::getMatricula)
                .max()
                .orElse(0) + 1;
    }

    public void substituir(Fornecedor_db fornecedor, int matriculaAntiga) {
        if (this.fornecedoresEmMemoria.contains(fornecedor)) {
            int index = this.fornecedoresEmMemoria.indexOf(fornecedor);
            fornecedor.setMatricula(matriculaAntiga);
            this.fornecedoresEmMemoria.set(index, fornecedor);
            util.salvarListaCompletaJson(this.fornecedoresEmMemoria, caminhoArquivo);
        }
    }

    public void adicionar(Fornecedor_db fornecedor) {
        // Para Fornecedor, a matrícula provavelmente é inserida manualmente.
        // Se a matrícula precisar ser automática, descomente as linhas abaixo
        // e adicione um método setMatricula(int matricula) em Fornecedor_db.
        /*
        this.proximoId = calcularProximaMatricula();
        fornecedor.setMatricula(this.proximoId++);
        */

        if (this.fornecedoresEmMemoria.contains(fornecedor)) {
            System.out.println("AVISO: Tentativa de adicionar um fornecedor duplicado: " + fornecedor.getMatricula());
            return;
        }

        this.fornecedoresEmMemoria.add(fornecedor);
        util.salvarListaCompletaJson(this.fornecedoresEmMemoria, caminhoArquivo);
    }

    public List<Fornecedor_db> getTodos() {
        return this.fornecedoresEmMemoria;
    }

}
