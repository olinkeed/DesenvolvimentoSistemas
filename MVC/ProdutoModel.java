package MVC;

import java.util.ArrayList;
import java.util.List;

public class ProdutoModel {
    private List<Produto> produtos = new ArrayList<>();

    public ProdutoModel() {
        produtos.add(new Produto(1, "Teclado", 120.50));
        produtos.add(new Produto(2, "Mouse", 75.00));
    }

    public List<Produto> listar() {
        return produtos;
    }

    public Produto buscar(int id) {
        return produtos.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    public Produto adicionar(String nome, double preco) {
        int novoId = produtos.size() + 1;
        Produto novo = new Produto(novoId, nome, preco);
        produtos.add(novo);
        return novo;
    }

    public boolean remover(int id) {
        Produto p = buscar(id);
        if (p != null) {
            produtos.remove(p);
            return true;
        }
        return false;
    }
}