package MVC;

import java.util.Scanner;

public class ProdutoController {
    private ProdutoModel model = new ProdutoModel();
    private ProdutoView view = new ProdutoView();
    private Scanner scanner = new Scanner(System.in);

    public void iniciar() {
        int opcao = -1;

        while (opcao != 0) {
            view.mostrarMenu();
            System.out.print("Escolha: ");
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1:
                    view.listarProdutos(model.listar());
                    break;
                case 2:
                    System.out.print("ID do produto: ");
                    int idBuscar = Integer.parseInt(scanner.nextLine());
                    view.mostrarProduto(model.buscar(idBuscar));
                    break;
                case 3:
                    System.out.print("Nome do produto: ");
                    String nome = scanner.nextLine();
                    System.out.print("Preço do produto: ");
                    double preco = Double.parseDouble(scanner.nextLine());
                    Produto novo = model.adicionar(nome, preco);
                    view.mostrarMensagem("Produto " + novo.getNome() + " adicionado!");
                    break;
                case 4:
                    System.out.print("ID do produto a remover: ");
                    int idRemover = Integer.parseInt(scanner.nextLine());
                    Produto p = model.buscar(idRemover);
                    if (p != null) {
                        view.mostrarProduto(p);
                        System.out.print("Confirma remoção? (s/n): ");
                        String confirma = scanner.nextLine();
                        if (confirma.equalsIgnoreCase("s")) {

                            model.remover(idRemover);
                            view.mostrarMensagem("Produto removido!");
                        } else {
                            view.mostrarMensagem("Remoção cancelada!");
                        }
                    } else {
                        view.mostrarMensagem("Produto não encontrado!");
                    }
                    break;
                case 0:
                    view.mostrarMensagem("Até logo!");
                    break;
                default:
                    view.mostrarMensagem("Opção inválida!");
            }
        }
    }

    public static void main(String[] args) {
        new ProdutoController().iniciar();
    }
}