package br.com.MeloMatheus.musicasdomatheus.modelos;

public class MinhasPreferidas {

    public void incluir( Audio audio) {
        if (audio.getClassificacao() >=8){
            System.out.println(audio.getTitulo()+ " é considerado sucesso absoluto e preferido por todos.");
        } else {
            System.out.println(audio.getTitulo() +" está em crescente na boca do povo");
        }
    }
}
