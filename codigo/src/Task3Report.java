import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Task3Report {

    private final SerialNumberService service;

    public Task3Report(SerialNumberService service) {
        this.service = service;
    }

    /**
     * Lê serieParaRelatorio.txt e paises.txt.
     * Gera listaTotais.txt com contagem de automóveis por país, ordenado pelo nome do país.
     */
    public void executar(String dirDados) throws IOException {
        Path entradaSeries = Paths.get(dirDados, "serieParaRelatorio.txt");
        Path entradaPaises = Paths.get(dirDados, "paises.txt");
        Path saida = Paths.get(dirDados, "listaTotais.txt");

        // Carrega mapa sigla -> nome do país (pula cabeçalho se existir)
        Map<String, String> mapaPaises = carregarPaises(entradaPaises);

        // Conta automóveis por sigla de país
        Map<String, Integer> contagemPorSigla = new LinkedHashMap<>();
        List<String> series = Files.readAllLines(entradaSeries);

        for (String linha : series) {
            if (linha.isBlank()) continue;
            String serie = linha.trim();
            if (service.extrairTipo(serie) != 'A') continue; // filtra apenas automóveis

            String sigla = service.extrairPais(serie);
            contagemPorSigla.merge(sigla, 1, Integer::sum);
        }

        // Resolve nomes e ordena por nome do país
        Map<String, Integer> contagemPorNome = new TreeMap<>();
        for (Map.Entry<String, Integer> entry : contagemPorSigla.entrySet()) {
            String nome = mapaPaises.getOrDefault(entry.getKey(), entry.getKey());
            contagemPorNome.merge(nome, entry.getValue(), Integer::sum);
        }

        // Gera arquivo de saída
        try (BufferedWriter writer = Files.newBufferedWriter(saida)) {
            for (Map.Entry<String, Integer> entry : contagemPorNome.entrySet()) {
                writer.write(entry.getKey() + "-" + entry.getValue());
                writer.newLine();
            }
        }

        System.out.println("Tarefa 3 concluída: " + saida);
    }

    private Map<String, String> carregarPaises(Path arquivo) throws IOException {
        Map<String, String> mapa = new HashMap<>();
        List<String> linhas = Files.readAllLines(arquivo);

        for (String linha : linhas) {
            if (linha.isBlank()) continue;
            String[] partes = linha.split(";", 2);
            if (partes.length != 2) continue;
            String sigla = partes[0].trim();
            String nome = partes[1].trim();
            // Pula linha de cabeçalho (ex: "Alpha-3 code;English short name")
            if (sigla.length() != 3 || !sigla.equals(sigla.toUpperCase())) continue;
            mapa.put(sigla, nome);
        }

        return mapa;
    }
}
