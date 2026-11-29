package br.com.technexus.model;

import java.util.ArrayList;
import java.util.List;

// "Banco de dados" em memoria da loja, com relatorios via Streams API
public class Loja {

    private List<Produto> catalogo = new ArrayList<>();

    public void cadastrar(Produto p) {
        this.catalogo.add(p);
    }

    // Exercicio 3: filtra produtos pela categoria desejada (sem for/if)
    public List<Produto> buscarPorCategoria(String catDesejada) {
        return this.catalogo.stream()
                .filter(p -> p.getCategoria().equalsIgnoreCase(catDesejada))
                .toList();
    }

    // Exercicio 4: soma o preco de todos os produtos do catalogo
    public double calcularPatrimonioTotal() {
        return this.catalogo.stream()
                .mapToDouble(Produto::getPreco)
                .sum();
    }

    // Exercicio 5: pipeline que filtra por categoria e soma apenas esses precos
    public double calcularTotalPorCategoria(String catDesejada) {
        return this.catalogo.stream()
                .filter(p -> p.getCategoria().equalsIgnoreCase(catDesejada))
                .mapToDouble(Produto::getPreco)
                .sum();
    }
}
