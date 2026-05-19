package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CompositeTest {

    @Test
    void deveTocarMusicaIsolada() {
        ComponenteMusica musica = new Musica("Numb");
        assertEquals("Tocando música: Numb", musica.tocar());
    }

    @Test
    void deveTocarPlaylistComMusicas() {
        Playlist playlist = new Playlist("Anos 2000");
        playlist.adicionar(new Musica("In the End"));
        playlist.adicionar(new Musica("Numb"));

        String resultado = playlist.tocar();
        assertTrue(resultado.contains("Playlist: Anos 2000"));
        assertTrue(resultado.contains("Tocando música: In the End"));
        assertTrue(resultado.contains("Tocando música: Numb"));
    }

    @Test
    void deveTocarPlaylistDentroDePlaylist() {
        Playlist biblioteca = new Playlist("Minha Biblioteca");
        Playlist subPlaylistRock = new Playlist("Rock");

        subPlaylistRock.adicionar(new Musica("Toxicity"));
        biblioteca.adicionar(subPlaylistRock);
        biblioteca.adicionar(new Musica("Billie Jean"));

        String resultado = biblioteca.tocar();
        assertTrue(resultado.contains("Playlist: Minha Biblioteca"));
        assertTrue(resultado.contains("Playlist: Rock"));
        assertTrue(resultado.contains("Tocando música: Toxicity"));
        assertTrue(resultado.contains("Tocando música: Billie Jean"));
    }
}