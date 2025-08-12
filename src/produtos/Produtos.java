
package produtos;

import java.util.*;


    public class Produtos {

    /**
     *
     */
    protected static List<Produtos> listaProdutos = new ArrayList<>();
    
        private String nome;
        private float preco;
        private int id;
        private String tipo;
        private String caminhoImagem;

    /**
     *
     * @param nome
     * @param preco
     * @param id
     * @param tipo
     * @param caminhoImagem
     */
    public Produtos(String nome, float preco, int id, String tipo,String caminhoImagem) {
            this.nome = nome;
            this.preco = preco;
            this.id = id;
            this.tipo = tipo;
            this.caminhoImagem = caminhoImagem;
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

    public String getCaminhoImagem() {
        return caminhoImagem;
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
                             "\nTipo: " + produto.getTipo() + 
                             "\nNome: " + produto.getNome() + 
                             "\nPreco: R$" + produto.getPreco() +
                             "Imagem: " + produto.getCaminhoImagem() + "\n");
        }
        
        System.out.println("=================================");
    }
    
    public static Produtos buscarPorId(int id) {
        for (Produtos produto : listaProdutos){
            if (produto.getId() == id) {
                return produto;
            }
        }
        return null; 
    }
    
    public static String validarExistenciaID(int id) {
        if (buscarPorId(id) != null) {
            return "Já existe um produto com este ID!";
        }
     
        if (id <= 0) {
            return "ID deve ser maior que zero!";
        }
        return null;
    }
        
        public static boolean removerProduto(int id) {
        Iterator<Produtos> iterator = listaProdutos.iterator();
        
        while (iterator.hasNext()) {
            
            Produtos produto = iterator.next();
            if (produto.getId() == id) {
                iterator.remove(); 
                
                return true;    
            }
        }
        
        return false;
    } 
        
        
}
    
    
    

