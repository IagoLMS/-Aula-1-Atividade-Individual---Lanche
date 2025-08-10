
package produtos;

import java.util.*;


    public class Produtos {
        protected static List<Produtos> listaProdutos = new ArrayList<>();
    
        private String nome;
        private float preco;
        private int id;
        private String tipo;

        public Produtos(String nome, float preco, int id, String tipo) {
            this.nome = nome;
            this.preco = preco;
            this.id = id;
            this.tipo = tipo;
            listaProdutos.add(this);
        }

    public static List<Produtos> getListaProdutos() {
        return listaProdutos;
    }

    public int getId() {
        return id;
    }
    
    public String getNome() {
        return nome;
    }

    public float getPreco() {
        return preco;
    }

    public String getTipo() {
        return tipo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
        
    public static void listarProdutos() {
        System.out.println("Menu: ");
        
        System.out.println("=================================");
        
        for (Produtos produto : listaProdutos) {
            System.out.println("ID: " + produto.getId() + 
                             "Tipo: " + produto.getTipo() + 
                             "Nome: " + produto.getNome() + 
                             "Preço: R$" + produto.getPreco());
        }
        
        System.out.println("=================================");
    }
        
    }

