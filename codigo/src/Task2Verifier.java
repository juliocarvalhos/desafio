import java.io.*;
import java.nio.file.*;
import java.util.List;

public class Task2Verifier {

    private final SerialNumberService service;

    public Task2Verifier(SerialNumberService service) {
        this.service = service;
    }

    /**
     * Lê serieParaVerificar.txt e gera serieVerificada.txt com "verdadeiro" ou "falso"
     * ao lado de cada número de série, indicando se o dígito verificador é válido.
     */
    public void executar(String dirDados) throws IOException {
        Path entrada = Paths.get(dirDados, "serieParaVerificar.txt");
        Path saida = Paths.get(dirDados, "serieVerificada.txt");

        List<String> linhas = Files.readAllLines(entrada);

        try (BufferedWriter writer = Files.newBufferedWriter(saida)) {
            for (String linha : linhas) {
                if (linha.isBlank()) continue;
                String serie = linha.trim();
                String resultado = service.verificarDV(serie) ? "verdadeiro" : "falso";
                writer.write(serie + " " + resultado);
                writer.newLine();
            }
        }

        System.out.println("Tarefa 2 concluída: " + saida);
    }
}
