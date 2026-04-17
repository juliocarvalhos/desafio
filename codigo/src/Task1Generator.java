import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class Task1Generator {

    private final SerialNumberService service;

    public Task1Generator(SerialNumberService service) {
        this.service = service;
    }

    /**
     * Lê serieSemDV.txt e gera serieComDV.txt com o dígito verificador calculado.
     */
    public void executar(String dirDados) throws IOException {
        Path entrada = Paths.get(dirDados, FileNames.SERIE_SEM_DV);
        Path saida = Paths.get(dirDados, FileNames.SERIE_COM_DV);

        try (BufferedReader reader = Files.newBufferedReader(entrada, StandardCharsets.UTF_8);
             BufferedWriter writer = Files.newBufferedWriter(saida, StandardCharsets.UTF_8)) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.isBlank()) continue;
                String serie = linha.trim();
                if (!service.validarFormatoSemDV(serie)) {
                    System.err.println("Aviso: série ignorada (formato inválido): \"" + serie + "\"");
                    continue;
                }
                char dv = service.calcularDV(serie);
                writer.write(serie + "-" + dv);
                writer.newLine();
            }
        }

        System.out.println("Tarefa 1 concluída: " + saida);
    }
}
