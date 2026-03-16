package MVC;

import java.util.List;

public class ProdutoView {

    public void mostrarMenu() {
        System.out.println("\n1) Listar produtos");
        System.out.println("2) Buscar produto");
        System.out.println("3) Adicionar produto");
        System.out.println("4) Remover produto");
        System.out.println("0) Sair");
    }

    public void listarProdutos(List<Produto> produtos) {
        System.out.println("\n--- PRODUTOS ---");
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
        } else {
            produtos.forEach(System.out::println);
        }
    }

    public void mostrarProduto(Produto produto) {
        if (produto != null) {
            System.out.println("\nID: " + produto.getId());
            System.out.println("Nome: " + produto.getNome());
            System.out.println("Preço: R$ " + produto.getPreco());
        } else {
            System.out.println("\nProduto não encontrado!");
        }
    }

    public void mostrarMensagem(String msg) {
        System.out.println("\n" + msg);
    }
}