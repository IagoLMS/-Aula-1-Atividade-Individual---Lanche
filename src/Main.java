import java.io.File;
import java.util.Scanner;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import produtos.*;

        

public class Main {
    public static void main(String[] args) throws IOException {
        
        while(true) {
        
            Scanner sc = new Scanner(System.in);

            System.out.println("Bem vindo a Lanchonete do SENAI!");
            System.out.println("=================================");

            //Menu
            System.out.println("1 - Cadastrar produto\n"
                    + "2 - Editar\n"
                    + "3 - Excluir\n"
                    + "4 - Menu\n"
                    + "5 - Criar Pedido\n"
                    + "0 - sair");

            System.out.println("=================================");
            
            System.out.println("Digite uma opcao: ");
            int var = sc.nextInt();

            switch (var) {
                 case 1: // Cadastrar

                    String erro;
                    int tipo;
                    String nome;
                    float preco;
                    String caminhoImagem;
                    int id;
                    
                    
                    do {

                        System.out.println("Cadastramento:");

                        System.out.println("=================================");

                        System.out.println("1 - Lanche\n"
                                + "2 - Bebida\n"
                                + "3 - Acompanhamento");

                        System.out.println("=================================\n");

                        System.out.println("Digite qual tipo voce deseja cadastrar: ");
                        tipo = sc.nextInt();

                        System.out.println("\n=================================");

                        System.out.println("Nome do produto: ");
                        sc.nextLine();
                        nome = sc.nextLine();

                        System.out.println("Valor do produto: ");
                        preco = sc.nextFloat();

                        do {
                            System.out.print("Digite o caminho completo da imagem (ex: C:\\pasta\\hamburguer.jpg): ");
                            sc.nextLine();
                            caminhoImagem = sc.nextLine();

                            if (!new File(caminhoImagem).exists()) {
                                System.out.println("⚠️ Arquivo não encontrado! Digite novamente.");
                            }
                        } while (!new File(caminhoImagem).exists());
                        
                        GerenciadorImagens.salvarImagem(caminhoImagem);

                        System.out.println("ID do produto: ");
                        id = sc.nextInt();

                        erro = Produtos.validarExistenciaID(id);

                        if (erro != null) {

                            System.out.println("Erro: " + erro);
                            System.out.println("Por favor, tente novamente.\n");
                        }

                    } while (erro != null);

                    switch (tipo) {
                        case 1:
                            new Lanches(nome, preco, id, caminhoImagem);
                            break;

                        case 2:
                            new Bebidas(nome, preco, id, caminhoImagem);
                            break;

                        case 3:
                            new Acompanhamento(nome, preco, id, caminhoImagem);
                            break;

                        default:
                            System.out.println("=================================");

                            System.out.println("Opção invalida!");
                    }

                    System.out.println("=================================");

                    System.out.println("Produto cadastrado com sucesso!");
                    break;

                case 2: // Editar
                    System.out.println("Editar Menu:");

                    System.out.println("=================================");

                    System.out.println("Qual ID voce deseja alterar? ");
                    int editID = sc.nextInt();

                    Produtos produtoEditar = Produtos.buscarPorId(editID);

                    if (produtoEditar != null) {
                        System.out.println("Produto encontrado:");

                        System.out.println("=================================");

                        System.out.println("Nome: " + produtoEditar.getNome());
                        System.out.println("Preco: " + produtoEditar.getPreco());

                        System.out.println("Digite o novo nome (enter para manter):");
                        sc.nextLine();
                        String novoNome = sc.nextLine();

                        System.out.println("Digite o novo preço (0 para manter):");
                        float novoPreco = sc.nextFloat();

                        if (!novoNome.isEmpty()) {
                            produtoEditar.setNome(novoNome);
                        }
                        if (novoPreco != 0) {
                            produtoEditar.setPreco(novoPreco);
                        }

                        System.out.println("Produto atualizado com sucesso!");
                    } else {
                        System.out.println("Produto com ID " + editID + " nao encontrado!");
                    }
                    break;

                case 3: // Excluir
                    System.out.println("Exclusao: ");
                        
                    System.out.println("=================================");
                    
                    Produtos.listarProdutos(); 

                    System.out.println("Insira o ID do produto que deseja apagar: ");
                    int idExcluir = sc.nextInt();

                    Produtos produtoExcluir = Produtos.buscarPorId(idExcluir);

                    if (produtoExcluir != null) {
                        
                        System.out.println("=================================");
                        
                        System.out.println("\nProduto Selecionado: ");
                        System.out.println("ID: " + produtoExcluir.getId());
                        System.out.println("Tipo: " + produtoExcluir.getTipo());
                        System.out.println("Nome: " + produtoExcluir.getNome());
                        System.out.println("Preco: R$" + produtoExcluir.getPreco());

                        System.out.println("\nConfirma a exclusao (1-Sim / 2-Nao)");
                        int confirmacao = sc.nextInt();

                        if (confirmacao == 1) {
                            boolean removido = Produtos.removerProduto(idExcluir);
                            
                            if (removido) {
                                System.out.println("Produto excluído com sucesso!");
                                
                            } else {
                                System.out.println("Erro ao excluir produto.");
                            }
                        } else {
                            System.out.println("Exclusao cancelada.");
                            
                        }
                    } else {
                        System.out.println("Produto com ID " + idExcluir + " não encontrado!");
                        
                    }
                    break;

                case 4: // Menu                    
                    Produtos.listarProdutos(); 

                    break;

                case 5: // Pedidos
                    fazerPedido(sc);

                    break;

                case 0: // Fechar
                    System.out.println("Saindo do sistema...");
                    System.exit(0);
                    
                    break;

                default:
                    System.out.println("Escolha Invalida!");
            }

        } // Fechamento do loop   
                
    }
    
    private static void fazerPedido(Scanner sc) {
        System.out.println("Pedido: ");
                        
        System.out.println("=================================\n");
        

        double total = 0;
        int continuar = 1;

        while (continuar == 1) {
            
            Produtos.listarProdutos();
            
            System.out.print("\nDigite o ID do produto (Digite 0 para finalizar): ");
            int id = sc.nextInt();
            
            if(id == 0) break;

            System.out.print("Digite a quantidade: ");
            int quantidade = sc.nextInt();
            sc.nextLine(); 

            Produtos produto = Produtos.buscarPorId(id);

            if (produto != null) {
                double subtotal = produto.getPreco() * quantidade;
                total += subtotal;

                System.out.printf("\nAdicionado: %d x %s = R$ %.2f\n",
                        quantidade, produto.getNome(), subtotal);
            } else {
                System.out.println("Produto não encontrado!");
            }

            System.out.print("\nDeseja adicionar mais itens? (0 - Nao | 1 - Sim): ");  
            continuar = sc.nextInt();
                          
                
        }
        
        System.out.println("=================================");
        
        System.out.printf("\nTotal da conta: R$ %.2f\n", total);
        
        System.out.println("=================================");
        
        System.out.println("\nObrigado pelo pedido, a nota ja vai ser gerada");
    
            
        }

    public static void mostrarImagemProduto(Produtos produto) {
        try {
            JFrame frame = new JFrame();
            frame.setTitle(produto.getNome());

            ImageIcon icon = new ImageIcon(produto.getCaminhoImagem());
            JLabel label = new JLabel(icon);

            frame.add(label);
            frame.pack();
            frame.setVisible(true);
        } catch (Exception e) {
            System.out.println("Não foi possível carregar a imagem: " + e.getMessage());
        }
}
    
}
