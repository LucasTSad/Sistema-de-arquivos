package org.example;

import java.util.ArrayList;
import java.util.List;

public class Pasta implements ComponenteSistema {

    private final String nome;
    private final List<ComponenteSistema> filhos = new ArrayList<>();

    public Pasta(String nome) {
        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("Nome da pasta nao pode ser vazio");
        this.nome = nome;
    }

    public void adicionar(ComponenteSistema componente) {
        filhos.add(componente);
    }

    public void remover(ComponenteSistema componente) {
        filhos.remove(componente);
    }

    public List<ComponenteSistema> getFilhos() {
        return filhos;
    }

    public int totalFilhos() {
        return filhos.size();
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public long getTamanhoBytes() {
        long total = 0;
        for (ComponenteSistema filho : filhos) {
            total += filho.getTamanhoBytes();
        }
        return total;
    }

    @Override
    public void exibir(String indentacao) {
        System.out.println(indentacao + "+ " + nome + "/");
        for (ComponenteSistema filho : filhos) {
            filho.exibir(indentacao + "  ");
        }
    }
}