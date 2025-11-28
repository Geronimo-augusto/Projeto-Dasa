package controller;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import model.Usuario_db;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import static view.TelaLogin_GUI.senha;
import static view.TelaLogin_GUI.usuario;

public class Util_dao {
    Gson gson = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE).setPrettyPrinting().create();
    public boolean Verificar(String caminhoArquivo, Type tipo){
        List<Usuario_db> usuarios = carregarJson(caminhoArquivo, tipo);
        String nomeNovo = usuario.getText();
        String senhaNovo = senha.getText();
        for (Usuario_db u: usuarios){
            if (nomeNovo.equals(u.getNome())||senhaNovo.equals(u.getSenha())){
                return true;
            }
        }
        return false;
    }

    public <T> void salvarListaCompletaJson(List<T> listaParaSalvar, String caminhoArquivo) {
        try (FileWriter writer = new FileWriter(caminhoArquivo)) {
            gson.toJson(listaParaSalvar, writer);
            System.out.println("Arquivo '" + caminhoArquivo + "' salvo com sucesso com " + listaParaSalvar.size() + " itens.");
        } catch (IOException e) {
            System.err.println("Erro ao salvar o arquivo JSON: " + e.getMessage());
            e.printStackTrace();
        }

    }

    public <T> T carregarJson(String caminhoArquivo, Type tipo){

        try (FileReader reader = new FileReader(caminhoArquivo)) {
            List<T> listaDeObjetos = new ArrayList<>();

            JsonElement elemento = JsonParser.parseReader(reader);

            if (elemento.isJsonArray()) {
                if (tipo instanceof ParameterizedType) {
                    listaDeObjetos = gson.fromJson(elemento, tipo);
                }
                if (tipo instanceof Class) {
                    Class<?> classe = (Class<?>) tipo;
                    if (!classe.isArray()) {
                        Type tipoDaLista = TypeToken.getParameterized(List.class, tipo).getType();
                        listaDeObjetos = gson.fromJson(elemento, tipoDaLista);
                    }else {
                        listaDeObjetos = gson.fromJson(elemento, tipo);
                    }
                }
            } else if (elemento.isJsonObject()) {
                Type tipoDoObjetoInterno = ((java.lang.reflect.ParameterizedType) tipo).getActualTypeArguments()[0];
                Object objetoExistente = gson.fromJson(elemento, tipoDoObjetoInterno);
                listaDeObjetos.add((T) objetoExistente);
            }
            return (T) listaDeObjetos;
        } catch (IOException e) {
            System.err.println("Ocorreu um erro ao carregar o arquivo JSON: " + e.getMessage());
            e.printStackTrace();
            return null;
        }

    }
}
