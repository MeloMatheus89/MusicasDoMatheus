package br.com.MeloMatheus.musicasdomatheus.modelos;

public class Audio {
    private String titulo;
    private int duracao;
    private int totalDeReproducoes;
    private int totalCurtidas;
    private int classificacao;


//metodos

    public int getClassificacao() {
        return classificacao;
    }


    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracao() {
        return duracao;
    }



    public int getTotalDeReproducoes() {
        return totalDeReproducoes;
    }



    public int getTotalCurtidas() {
        return totalCurtidas;
    }

    public void setTotalCurtidas() {
        this.totalCurtidas = totalCurtidas;
    }

    // Metodos

    public void parar(){} //To be implemented
    public void exibirFichaTecnica(){
        System.out.println("Exibindo a ficha técnica de: "+ this.titulo);
        // Adicionar o restante das informações mais tarde.
    }

    public void curtir(){
        this.totalCurtidas ++;
    }

    public void reproduzir() {
        this.totalDeReproducoes++;
    }
    /*
    * Áudio" com título, duração, total de reproduções, curtidas e classificação, além de métodos encapsulados para curtir, reproduzir e assim por diante, impedindo que a classe Principal tenha acesso a esses atributos.
    * */
}
