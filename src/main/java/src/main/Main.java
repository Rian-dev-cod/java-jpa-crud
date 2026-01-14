package src.main;

import java.math.BigDecimal;
import java.util.Scanner;

import src.model.Pedido;
import src.service.ClienteService;
import src.service.PedidoService;
import src.service.ProdutoService;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ClienteService clienteService = new ClienteService();
        ProdutoService produtoService = new ProdutoService();
        PedidoService pedidoService = new PedidoService();

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\n===== MENU =====");
            System.out.println("1  - Cadastrar Cliente");
            System.out.println("2  - Listar Clientes");
            System.out.println("3  - Editar Cliente");
            System.out.println("4  - Excluir Cliente");

            System.out.println("5  - Cadastrar Produto");
            System.out.println("6  - Listar Produtos");
            System.out.println("7  - Editar Produto");
            System.out.println("8  - Excluir Produto");

            System.out.println("9  - Criar Pedido");
            System.out.println("10 - Buscar Pedido");
            System.out.println("11 - Excluir Pedido");

            System.out.println("0  - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); 

            try {

                switch (opcao) {

                    // ===== CLIENTE =====
                    case 1:
                        System.out.print("Nome do cliente: ");
                        String nomeCliente = scanner.nextLine();

                        System.out.print("Email do cliente: ");
                        String emailCliente = scanner.nextLine();

                        clienteService.cadastrarCliente(nomeCliente, emailCliente);
                        System.out.println("Cliente cadastrado com sucesso!");
                        break;

                    case 2:
                        clienteService.listarTodos().forEach(c ->
                            System.out.println(
                                c.getId() + " - " + c.getNome() + " | " + c.getEmail()
                            )
                        );
                        break;

                    case 3:
                        System.out.print("ID do cliente: ");
                        Long idCliente = scanner.nextLong();
                        scanner.nextLine();

                        System.out.print("Novo nome: ");
                        String novoNomeCliente = scanner.nextLine();

                        System.out.print("Novo email: ");
                        String novoEmailCliente = scanner.nextLine();

                        clienteService.atualizarCliente(idCliente, novoNomeCliente, novoEmailCliente);
                        System.out.println("Cliente atualizado!");
                        break;

                    case 4:
                        System.out.print("ID do cliente: ");
                        Long idExcluirCliente = scanner.nextLong();
                        scanner.nextLine();

                        clienteService.removerCliente(idExcluirCliente);
                        System.out.println("Cliente removido!");
                        break;

                    // ===== PRODUTO =====
                    case 5:
                        System.out.print("Nome do produto: ");
                        String nomeProduto = scanner.nextLine();

                        System.out.print("Preço do produto (use ponto): ");
                        BigDecimal preco = scanner.nextBigDecimal();
                        scanner.nextLine();

                        produtoService.cadastrarProduto(nomeProduto, preco);
                        System.out.println("Produto cadastrado!");
                        break;

                    case 6:
                        produtoService.listarTodos().forEach(p ->
                            System.out.println(
                                p.getId() + " - " + p.getNome() + " | R$ " + p.getPreco()
                            )
                        );
                        break;

                    case 7:
                        System.out.print("ID do produto: ");
                        Long idProduto = scanner.nextLong();
                        scanner.nextLine();

                        System.out.print("Novo nome: ");
                        String novoNomeProduto = scanner.nextLine();

                        System.out.print("Novo preço (Não use ponto): ");
                        BigDecimal novoPreco = scanner.nextBigDecimal();
                        scanner.nextLine();

                        produtoService.atualizarProduto(idProduto, novoNomeProduto, novoPreco);
                        System.out.println("Produto atualizado!");
                        break;

                    case 8:
                        System.out.print("ID do produto: ");
                        Long idExcluirProduto = scanner.nextLong();
                        scanner.nextLine();

                        produtoService.removerProduto(idExcluirProduto);
                        System.out.println("Produto removido!");
                        break;

                    // ===== PEDIDO =====
                    case 9:
                        System.out.print("ID do cliente: ");
                        Long clienteId = scanner.nextLong();

                        System.out.print("ID do produto: ");
                        Long produtoId = scanner.nextLong();

                        System.out.print("Quantidade: ");
                        Integer quantidade = scanner.nextInt();
                        scanner.nextLine();

                        Pedido pedido = pedidoService.criarPedido(clienteId, produtoId, quantidade);

                        System.out.println("Pedido criado com sucesso!");
                        System.out.println("ID do pedido: " + pedido.getId());
                        System.out.println("Total: R$ " + pedido.getTotal());
                        break;

                    case 10:
                        System.out.print("ID do pedido: ");
                        Long pedidoId = scanner.nextLong();
                        scanner.nextLine();

                        Pedido pedidoBuscado = pedidoService.buscarPedido(pedidoId);

                        if (pedidoBuscado == null) {
                            System.out.println("Pedido não encontrado.");
                        } else {
                            System.out.println("Pedido ID: " + pedidoBuscado.getId());
                            System.out.println("Cliente: " + pedidoBuscado.getCliente().getNome());
                            System.out.println("Total: R$ " + pedidoBuscado.getTotal());

                            System.out.println("Itens:");
                            pedidoBuscado.getItens().forEach(item ->
                                System.out.println(
                                    "- Produto: " + item.getProduto().getNome()
                                    + " | Quantidade: " + item.getQuantidade()
                                    + " | Preço: " + item.getPrecoUnitario()
                                )
                            );
                        }
                        break;

                    case 11:
                        System.out.print("ID do pedido: ");
                        Long idExcluirPedido = scanner.nextLong();
                        scanner.nextLine();

                        pedidoService.removePedido(idExcluirPedido);
                        System.out.println("Pedido removido!");
                        break;

                    case 0:
                        System.out.println("Encerrando sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        scanner.close();
        clienteService.fechar();
        produtoService.fechar();
        pedidoService.fechar();
    }
}
