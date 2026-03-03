package com.SGP.modelos;

public class Livro {

    private String titulo;
    private String autor;
    private int numeroPaginas;

    public Livro() {
    }

    public Livro(String titulo, String autor, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    public void virarPagina() {
        System.out.println("Voce virou uma pagina do livro: " + titulo);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public String toString() {
        return "Titulo: " + titulo +
               ", Autor: " + autor +
               ", Numero de paginas: " + numeroPaginas;
    }
}