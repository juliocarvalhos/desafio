import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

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
        Path entradaSeries = Paths.get(dirDados, FileNames.SERIE_PARA_RELATORIO);
        Path entradaPaises = Paths.get(dirDados, FileNames.PAISES);
        Path saida = Paths.get(dirDados, FileNames.LISTA_TOTAIS);

        // Carrega mapa sigla -> nome do país (pula cabeçalho se existir)
        Map<String, String> mapaPaises = carregarPaises(entradaPaises);

        // Conta automóveis por nome do país (resolve sigla imediatamente), ordenado pelo nome
        Map<String, Integer> contagemPorNome = new TreeMap<>();
        try (BufferedReader reader = Files.newBufferedReader(entradaSeries, StandardCharsets.UTF_8)) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.isBlank()) continue;
                String serie = linha.trim();
                if (service.extrairTipo(serie) != 'A') continue; // filtra apenas automóveis
                String sigla = service.extrairPais(serie);
                String nome = mapaPaises.getOrDefault(sigla, sigla);
                contagemPorNome.merge(nome, 1, Integer::sum);
            }
        }

        // Gera arquivo de saída
        try (BufferedWriter writer = Files.newBufferedWriter(saida, StandardCharsets.UTF_8)) {
            for (Map.Entry<String, Integer> entry : contagemPorNome.entrySet()) {
                writer.write(entry.getKey() + "-" + entry.getValue());
                writer.newLine();
            }
        }

        System.out.println("Tarefa 3 concluída: " + saida);
    }

    private Map<String, String> carregarPaises(Path arquivo) throws IOException {
        Map<String, String> mapa = new HashMap<>();
        try (BufferedReader reader = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8)) {
            reader.readLine(); // pula cabeçalho ("Alpha-3 code;English short name")
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.isBlank()) continue;
                String[] partes = linha.split(";", 2);
                if (partes.length != 2) continue;
                mapa.put(partes[0].trim(), partes[1].trim());
            }
        }
        return mapa;
    }
}
