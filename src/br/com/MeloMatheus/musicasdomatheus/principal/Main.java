package br.com.MeloMatheus.musicasdomatheus.principal;

import br.com.MeloMatheus.musicasdomatheus.modelos.MinhasPreferidas;
import br.com.MeloMatheus.musicasdomatheus.modelos.Musicas;
import br.com.MeloMatheus.musicasdomatheus.modelos.Podcast;

public class Main {
    public static void main(String[] args) {
        Musicas minhaMusica = new Musicas();
        minhaMusica.setTitulo("Late Redemption");
        minhaMusica.setBanda("Angra");

        for (int i = 0; i < 1000; i++) {
            minhaMusica.reproduzir();
        }

        for (int i = 0; i < 50; i++) {
            minhaMusica.curtir();
        }

        Podcast meuPodcast = new Podcast();
        meuPodcast.setTitulo("Sala dos Professores");
        meuPodcast.setParticipantes("Tiago, Fabricio, Matheus");

        for (int i = 0; i < 1000; i++) {
            meuPodcast.reproduzir();
        }

        for (int i = 0; i < 50; i++) {
            meuPodcast.curtir();
        }

        MinhasPreferidas minhasFavoritas = new MinhasPreferidas();

        minhasFavoritas.incluir(meuPodcast);
        MinhasPreferidas soPauleira = new MinhasPreferidas();
        soPauleira.incluir(minhaMusica);

    }
}
