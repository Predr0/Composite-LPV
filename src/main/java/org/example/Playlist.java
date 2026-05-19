package org.example;

import java.util.ArrayList;
import java.util.List;

public class Playlist implements ComponenteMusica {
    private String nome;
    private List<ComponenteMusica> componentes = new ArrayList<>();

    public Playlist(String nome) {
        this.nome = nome;
    }

    public void adicionar(ComponenteMusica componente) {
        componentes.add(componente);
    }

    public void remover(ComponenteMusica componente) {
        componentes.remove(componente);
    }

    @Override
    public String tocar() {
        StringBuilder sb = new StringBuilder("Playlist: " + nome + " [ ");
        for (ComponenteMusica c : componentes) {
            sb.append(c.tocar()).append("; ");
        }
        sb.append("]");
        return sb.toString();
    }
}