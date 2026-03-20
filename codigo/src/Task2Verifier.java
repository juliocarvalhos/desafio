import java.io.*;
import java.nio.file.*;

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
        Path entrada = Paths.get(dirDados, FileNames.SERIE_PARA_VERIFICAR);
        Path saida = Paths.get(dirDados, FileNames.SERIE_VERIFICADA);

        try (BufferedReader reader = Files.newBufferedReader(entrada);
             BufferedWriter writer = Files.newBufferedWriter(saida)) {
            String linha;
            while ((linha = reader.readLine()) != null) {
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
