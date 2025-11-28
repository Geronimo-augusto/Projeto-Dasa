package repository;

import com.google.gson.reflect.TypeToken;
import controller.Util_dao;
import model.Usuario_db;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepo_db {
    Util_dao util = new Util_dao();
    private final String caminhoArquivo = "saves/Usuarios.json";
    private List<Usuario_db> usuariosEmMemoria;
    private int proximoId;

    public UsuarioRepo_db() {
        this.usuariosEmMemoria = carregarDoArquivo();
        this.proximoId = calcularProximoId();
    }

    private List<Usuario_db> carregarDoArquivo() {
        Type tipoLista = new TypeToken<ArrayList<Usuario_db>>() {}.getType();
        List<Usuario_db> usuarios = util.carregarJson(caminhoArquivo, tipoLista);
        return (usuarios != null) ? usuarios : new ArrayList<>();
    }

    private int calcularProximoId() {
        if (usuariosEmMemoria.isEmpty()) {
            return 1;
        }
        // Encontra o maior ID na lista carregada e retorna o próximo número
        return usuariosEmMemoria.stream()
                .mapToInt(Usuario_db::getId)
                .max()
                .orElse(0) + 1;
    }


    public void adicionar(Usuario_db user) {

        if (this.usuariosEmMemoria.contains(user)) {
            System.out.println("AVISO: Tentativa de adicionar um usuário duplicado: " + user.getNome());
            return;
        }
        user.setId(this.proximoId++); // Usa e incrementa o ID
        this.usuariosEmMemoria.add(user);

        util.salvarListaCompletaJson(this.usuariosEmMemoria, caminhoArquivo);

    }



    public List<Usuario_db> getTodos() {
        return this.usuariosEmMemoria;
    }





}
