package com.SGP.modelos;

public class Filme {

    private String titulo;
    private int duracao;
    private String classificacao;

    public Filme() {
    }

    public Filme(String titulo, int duracao, String classificacao) {
        this.titulo = titulo;
        this.duracao = duracao;
        this.classificacao = classificacao;
    }

    public void assistir() {
        System.out.println("Assistindo o filme: " + titulo);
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

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public String getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(String classificacao) {
        this.classificacao = classificacao;
    }

    public String toString() {
        return "Titulo: " + titulo +
               ", Duracao: " + duracao +
               ", Classificacao: " + classificacao;
    }
}