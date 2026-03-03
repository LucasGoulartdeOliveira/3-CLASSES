package com.SGP.testes;

import com.SGP.modelos.Celular;
import com.SGP.modelos.Filme;
import com.SGP.modelos.Livro;

public class Teste {

    public static void main(String[] args) {

        // ===== TESTANDO CELULAR =====
        System.out.println("=== TESTE CELULAR ===");

        Celular celular = new Celular("Samsung", "S23", 50);
        System.out.println(celular);

        celular.carregar();
        System.out.println("Após carregar:");
        System.out.println(celular);

        celular.setMarca("Apple");
        celular.setModelo("iPhone 15");
        celular.setBateria(80);

        System.out.println("Após modificações:");
        System.out.println(celular);


        // ===== TESTANDO FILME =====
        System.out.println("\n=== TESTE FILME ===");

        Filme filme = new Filme("Vingadores", 120, "14 anos");
        System.out.println(filme);

        filme.assistir();

        filme.setTitulo("Batman");
        filme.setDuracao(150);
        filme.setClassificacao("16 anos");

        System.out.println("Após modificações:");
        System.out.println(filme);


        // ===== TESTANDO LIVRO =====
        System.out.println("\n=== TESTE LIVRO ===");

        Livro livro = new Livro("Java Básico", "Carlos Silva", 200);
        System.out.println(livro);

        livro.virarPagina();

        livro.setTitulo("POO na Prática");
        livro.setAutor("Ana Souza");
        livro.setNumeroPaginas(350);

        System.out.println("Após modificações:");
        System.out.println(livro);
    }
}