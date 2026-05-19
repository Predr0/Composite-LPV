package org.example;

public class Musica implements ComponenteMusica {
    private String nome;

    public Musica(String nome) {
        this.nome = nome;
    }

    @Override
    public String tocar() {
        return "Tocando música: " + nome;
    }
}