import java.util.Scanner;
import produtos.*;

        

public class Main {
    public static void main(String[] args) {
        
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
                    System.out.println("Cadastramento:");
                    
                    System.out.println("=================================");
                    
                    System.out.println("1 - Lanche\n" +
                                     "2 - Bebida\n" +
                                     "3 - Acompanhamento");
                    
                    System.out.println("=================================\n");
                    
                    System.out.println("Digite qual tipo voce deseja cadastrar: ");
                    int tipo = sc.nextInt();
                    
                    System.out.println("\n=================================");
                    
                    System.out.println("Nome do produto: ");
                    sc.nextLine(); 
                    String nome = sc.nextLine();
                    
                    System.out.println("Valor do produto: ");
                    float preco = sc.nextFloat();
                    
                    System.out.println("ID do produto: ");
                    int id = sc.nextInt();
                    
                    switch(tipo) {
                        case 1:
                            new Lanches(nome, preco, id);
                            break;
                     
                        case 2:
                            new Bebidas(nome, preco, id);
                            break;
                       
                        case 3:
                            new Acompanhamento(nome, preco, id);
                            break;
                            
                        default:
                            System.out.println("=================================");
                            
                            System.out.println("Opção inválida!");
                    }
                    
                    System.out.println("=================================");
                    
                    System.out.println("Produto cadastrado com sucesso!");
                    break;

                case 2: // Editar

                    break;

                case 3: // Excluir

                    break;

                case 4: // Menu

                    break;

                case 5: // Pedidos

                    break;

                case 0: // Fechar

                    break;

                default:
                    System.out.println("Escolha Invalida!");
            }

        } // Fechamento do loop   
                
    }
}
