package service;
import model.Produto;
import java.util.*;
import java.util.stream.Collectors;

public class PedidoService {

    public Set<String> nomesSemDuplicados(List<Produto> produtos) {
        return produtos.stream()
                .map(Produto::getDescricao)
                .collect(Collectors.toSet());
    }


    public Map<String, Double> nomeEPreco(List<Produto> produtos) {
        return produtos.stream()
                .collect(Collectors.toMap(
                        Produto::getDescricao,
                        Produto::getPreco,
                        (p1, p2) -> p1
                ));
    }


    public List<Produto> produtosAcimaDe(List<Produto> produtos, double valor) {
        return produtos.stream()
                .filter(p -> p.getPreco() > valor)
                .collect(Collectors.toList());
    }


    public Optional<Produto> produtoMaisCaro(List<Produto> produtos) {
        return produtos.stream()
                .max(Comparator.comparingDouble(Produto::getPreco));
    }


    public Optional<Produto> produtoMaisBarato(List<Produto> produtos) {
        return produtos.stream()
                .min(Comparator.comparingDouble(Produto::getPreco));
    }


    public double somaPrecos(List<Produto> produtos) {
        return produtos.stream()
                .mapToDouble(Produto::getPreco)
                .sum();
    }

    public double mediaPrecos(List<Produto> produtos) {
        return produtos.stream()
                .mapToDouble(Produto::getPreco)
                .average()
                .orElse(0.0);
    }


    public Map<String, List<Produto>> agruparPorCategoria(List<Produto> produtos) {
        return produtos.stream()
                .collect(Collectors.groupingBy(Produto::getCategoria));
    }
}
