package br.com.MeloMatheus.musicasdomatheus.modelos;

public class Musicas extends Audio{
    private String banda;
    private String compositor;
    private String arranjos;
    private String album;
    private String genero;

    public String getBanda() {
        return banda;
    }

    public void setBanda(String banda) {
        this.banda = banda;
    }

    public String getCompositor() {
        return compositor;
    }

    public void setCompositor(String compositor) {
        this.compositor = compositor;
    }

    public String getArranjos() {
        return arranjos;
    }

    public void setArranjos(String arranjos) {
        this.arranjos = arranjos;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    @Override
    public int getClassificacao() {
        if (this.getTotalDeReproducoes() > 2000) {
            return 10;
        } else {
            return 7;
        }
    }
}
