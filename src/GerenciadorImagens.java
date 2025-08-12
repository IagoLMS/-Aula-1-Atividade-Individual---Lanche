import produtos.Produtos;

import java.io.IOException;
import java.nio.file.*;

public class GerenciadorImagens {

    // Pasta onde as imagens serão salvas (relativa ao projeto)
    private static final String PASTA_IMAGENS = "produto_imagens/";

    // Método para salvar a imagem e retornar o novo caminho
    public static String salvarImagem(String caminhoOriginal) throws IOException {
        // Cria a pasta se não existir
        Files.createDirectories(Paths.get(PASTA_IMAGENS));

        // Extrai o nome do arquivo (ex: "hamburguer.jpg")
        String nomeArquivo = Paths.get(caminhoOriginal).getFileName().toString();

        // Define o caminho de destino (ex: "produto_imagens/hamburguer.jpg")
        Path destino = Paths.get(PASTA_IMAGENS + nomeArquivo);

        // Copia a imagem para a pasta do projeto
        Files.copy(Paths.get(caminhoOriginal), destino, StandardCopyOption.REPLACE_EXISTING);

        // Retorna o caminho relativo (para uso no sistema)
        return destino.toString();
    }
}
