import java.io.*;
import java.nio.file.*;
import java.util.List;

public class Task1Generator {

    private final SerialNumberService service;

    public Task1Generator(SerialNumberService service) {
        this.service = service;
    }

    /**
     * Lê serieSemDV.txt e gera serieComDV.txt com o dígito verificador calculado.
     */
    public void executar(String dirDados) throws IOException {
        Path entrada = Paths.get(dirDados, "serieSemDV.txt");
        Path saida = Paths.get(dirDados, "serieComDV.txt");

        List<String> linhas = Files.readAllLines(entrada);

        try (BufferedWriter writer = Files.newBufferedWriter(saida)) {
            for (String linha : linhas) {
                if (linha.isBlank()) continue;
                char dv = service.calcularDV(linha.trim());
                writer.write(linha.trim() + "-" + dv);
                writer.newLine();
            }
        }

        System.out.println("Tarefa 1 concluída: " + saida);
    }
}
