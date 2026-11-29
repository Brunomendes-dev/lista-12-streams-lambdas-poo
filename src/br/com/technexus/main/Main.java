package br.com.technexus.main;

import br.com.technexus.model.Loja;
import br.com.technexus.model.Produto;

public class Main {

    public static void main(String[] args) {

        Loja loja = new Loja();

        // Cadastro dos 5 produtos variados
        loja.cadastrar(new Produto("The Witcher", "GAMES", 150.0));
        loja.cadastrar(new Produto("FIFA", "GAMES", 200.0));
        loja.cadastrar(new Produto("Java for Dummies", "LIVROS", 100.0));
        loja.cadastrar(new Produto("Clean Code", "LIVROS", 80.0));
        loja.cadastrar(new Produto("Mouse", "HARDWARE", 50.0));

        // Relatorio de categoria: so os games devem aparecer
        System.out.println("=== Produtos da categoria GAMES ===");
        loja.buscarPorCategoria("GAMES").forEach(System.out::println);

        // Patrimonio total do estoque
        System.out.println("Patrimonio total: R$ " + loja.calcularPatrimonioTotal());

        // Total apenas dos livros
        System.out.println("Total em LIVROS: R$ " + loja.calcularTotalPorCategoria("LIVROS"));
    }
}
