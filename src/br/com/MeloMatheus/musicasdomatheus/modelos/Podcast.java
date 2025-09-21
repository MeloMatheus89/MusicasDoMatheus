package br.com.MeloMatheus.musicasdomatheus.modelos;

public class Podcast extends Audio {
    private String participantes;
    private int resumeOnPause; //Usado para salvar o tempo onde o podcast foi pausado para retomar depois
    private int downloads;
    private String assunto;

    public String getAssunto() {
        return assunto;
    }

    public void setAssunto(String assunto) {
        this.assunto = assunto;
    }

    public String getParticipantes() {
        return participantes;
    }

    public void setParticipantes(String participantes) {
        this.participantes = participantes;
    }

    public int getResumeOnPause() {
        return resumeOnPause;
    }

    public void setResumeOnPause(int resumeOnPause) {
        this.resumeOnPause = resumeOnPause;
    }

    public int getDownloads() {
        return downloads;
    }

    public void setDownloads(int downloads) {
        this.downloads = downloads;
    }

    @Override
    public int getClassificacao() {
        if(this.getTotalCurtidas() >50){
            return 10;
        } else {
            return 8;
        }

    }
}
