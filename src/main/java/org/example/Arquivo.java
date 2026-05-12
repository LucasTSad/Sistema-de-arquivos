package org.example;

public class Arquivo implements ComponenteSistema {

    private final String nome;
    private final long tamanhoBytes;

    public Arquivo(String nome, long tamanhoBytes) {
        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("Nome do arquivo nao pode ser vazio");
        if (tamanhoBytes < 0)
            throw new IllegalArgumentException("Tamanho nao pode ser negativo");
        this.nome          = nome;
        this.tamanhoBytes  = tamanhoBytes;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public long getTamanhoBytes() {
        return tamanhoBytes;
    }

    @Override
    public void exibir(String indentacao) {
        System.out.println(indentacao + "- " + nome + " (" + tamanhoBytes + " bytes)");
    }
}