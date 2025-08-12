
package produtos;

public class Bebidas extends Produtos{
    private String nome;
    private float preco;

    public Bebidas(String nome, float preco, int id, String caminhoImagem) {
        super(nome, preco, id, "Bebida", caminhoImagem);
    }
    
    
}
