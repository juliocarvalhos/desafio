import java.io.*;
import java.nio.file.*;
import java.util.List;

/**
 * Testes de integração para Task1Generator, Task2Verifier e Task3Report.
 * Cada teste cria um diretório temporário, escreve arquivos de entrada,
 * executa a task e verifica o conteúdo do arquivo de saída gerado.
 * Sem dependências externas.
 */
public class TasksTest {

    private static int passed = 0;
    private static int failed = 0;

    @FunctionalInterface
    private interface TestRunnable {
        void run() throws Exception;
    }

    private static void runTest(String nome, TestRunnable teste) {
        try {
            teste.run();
            System.out.println("[OK] " + nome);
            passed++;
        } catch (AssertionError e) {
            System.out.println("[FALHA] " + nome + " — " + e.getMessage());
            failed++;
        } catch (Exception e) {
            System.out.println("[ERRO] " + nome + " — exceção inesperada: " + e);
            failed++;
        }
    }

    public static void main(String[] args) {
        TasksTest tests = new TasksTest();

        runTest("task1_geraDVCorretoParaExemplosDoEnunciado", tests::task1_geraDVCorretoParaExemplosDoEnunciado);
        runTest("task1_ignoraLinhasEmBranco",                tests::task1_ignoraLinhasEmBranco);
        runTest("task1_serieUnica",                          tests::task1_serieUnica);

        runTest("task2_verificaExemplosDoEnunciado",         tests::task2_verificaExemplosDoEnunciado);
        runTest("task2_ignoraLinhasEmBranco",                tests::task2_ignoraLinhasEmBranco);
        runTest("task2_todasValidas",                        tests::task2_todasValidas);
        runTest("task2_todasInvalidas",                      tests::task2_todasInvalidas);

        runTest("task3_filtraApenasAutomoveis",              tests::task3_filtraApenasAutomoveis);
        runTest("task3_ordenaByNomePais",                    tests::task3_ordenaByNomePais);
        runTest("task3_usaNomeDoPaisDoArquivo",              tests::task3_usaNomeDoPaisDoArquivo);
        runTest("task3_siglaDesconhecidaUsaPropriasSigla",    tests::task3_siglaDesconhecidaUsaPropriasSigla);
        runTest("task3_semAutomoveis",                       tests::task3_semAutomoveis);

        runTest("task2_ignoraSerieComFormatoInvalido",        tests::task2_ignoraSerieComFormatoInvalido);

        runTest("task1_ignoraSerieComTamanhoErrado",         tests::task1_ignoraSerieComTamanhoErrado);
        runTest("task1_arquivoVazio",                        tests::task1_arquivoVazio);
        runTest("task2_arquivoVazio",                        tests::task2_arquivoVazio);
        runTest("task3_arquivoSeriesVazio",                  tests::task3_arquivoSeriesVazio);

        System.out.println("\nResultado: " + passed + " passou(ram), " + failed + " falhou(ram).");
        if (failed > 0) System.exit(1);
    }

    // =========================================================
    // Task1Generator
    // =========================================================

    private void task1_geraDVCorretoParaExemplosDoEnunciado() throws Exception {
        Path dir = tmpDir();
        escreverArquivo(dir, FileNames.SERIE_SEM_DV,
                "0505INDXXA6198",
                "0303PNGXXM1831",
                "1617SLBXXA1088");

        new Task1Generator(new SerialNumberService()).executar(dir.toString());

        List<String> linhas = lerSaida(dir, FileNames.SERIE_COM_DV);
        assertEquals(3, linhas.size(), "task1_enunciado: número de linhas");
        assertEquals("0505INDXXA6198-E", linhas.get(0), "task1_enunciado: linha 1");
        assertEquals("0303PNGXXM1831-5", linhas.get(1), "task1_enunciado: linha 2");
        assertEquals("1617SLBXXA1088-2", linhas.get(2), "task1_enunciado: linha 3");
        deleteTmpDir(dir);
    }

    private void task1_ignoraLinhasEmBranco() throws Exception {
        Path dir = tmpDir();
        escreverArquivo(dir, FileNames.SERIE_SEM_DV,
                "",
                "2122BRAXXA3348",
                "");

        new Task1Generator(new SerialNumberService()).executar(dir.toString());

        List<String> linhas = lerSaida(dir, FileNames.SERIE_COM_DV);
        assertEquals(1, linhas.size(), "task1_linhasEmBranco: apenas 1 linha na saída");
        assertEquals("2122BRAXXA3348-F", linhas.get(0), "task1_linhasEmBranco: DV correto");
        deleteTmpDir(dir);
    }

    private void task1_serieUnica() throws Exception {
        Path dir = tmpDir();
        escreverArquivo(dir, FileNames.SERIE_SEM_DV, "1920ROUXXA2578");

        new Task1Generator(new SerialNumberService()).executar(dir.toString());

        List<String> linhas = lerSaida(dir, FileNames.SERIE_COM_DV);
        assertEquals(1, linhas.size(), "task1_serieUnica: 1 linha");
        assertEquals("1920ROUXXA2578-9", linhas.get(0), "task1_serieUnica: DV correto");
        deleteTmpDir(dir);
    }

    // =========================================================
    // Task2Verifier
    // =========================================================

    private void task2_verificaExemplosDoEnunciado() throws Exception {
        Path dir = tmpDir();
        escreverArquivo(dir, FileNames.SERIE_PARA_VERIFICAR,
                "1920ROUXXA2578-9",
                "0505MEXXXM5282-4",
                "0910AUSXXM2065-A",
                "0102SAUXXC3327-E");

        new Task2Verifier(new SerialNumberService()).executar(dir.toString());

        List<String> linhas = lerSaida(dir, FileNames.SERIE_VERIFICADA);
        assertEquals(4, linhas.size(), "task2_enunciado: número de linhas");
        assertEquals("1920ROUXXA2578-9 verdadeiro", linhas.get(0), "task2_enunciado: linha 1");
        assertEquals("0505MEXXXM5282-4 falso",      linhas.get(1), "task2_enunciado: linha 2");
        assertEquals("0910AUSXXM2065-A falso",       linhas.get(2), "task2_enunciado: linha 3");
        assertEquals("0102SAUXXC3327-E verdadeiro",  linhas.get(3), "task2_enunciado: linha 4");
        deleteTmpDir(dir);
    }

    private void task2_ignoraLinhasEmBranco() throws Exception {
        Path dir = tmpDir();
        escreverArquivo(dir, FileNames.SERIE_PARA_VERIFICAR,
                "",
                "2122BRAXXA3348-F",
                "");

        new Task2Verifier(new SerialNumberService()).executar(dir.toString());

        List<String> linhas = lerSaida(dir, FileNames.SERIE_VERIFICADA);
        assertEquals(1, linhas.size(), "task2_linhasEmBranco: apenas 1 linha");
        assertEquals("2122BRAXXA3348-F verdadeiro", linhas.get(0), "task2_linhasEmBranco: verdadeiro");
        deleteTmpDir(dir);
    }

    private void task2_todasValidas() throws Exception {
        Path dir = tmpDir();
        escreverArquivo(dir, FileNames.SERIE_PARA_VERIFICAR,
                "2122BRAXXA3348-F",
                "1920ROUXXA2578-9",
                "0102SAUXXC3327-E");

        new Task2Verifier(new SerialNumberService()).executar(dir.toString());

        List<String> linhas = lerSaida(dir, FileNames.SERIE_VERIFICADA);
        assertTrue(linhas.stream().allMatch(l -> l.endsWith("verdadeiro")), "task2_todasValidas");
        deleteTmpDir(dir);
    }

    private void task2_todasInvalidas() throws Exception {
        Path dir = tmpDir();
        escreverArquivo(dir, FileNames.SERIE_PARA_VERIFICAR,
                "0505MEXXXM5282-4",
                "0910AUSXXM2065-A");

        new Task2Verifier(new SerialNumberService()).executar(dir.toString());

        List<String> linhas = lerSaida(dir, FileNames.SERIE_VERIFICADA);
        assertTrue(linhas.stream().allMatch(l -> l.endsWith("falso")), "task2_todasInvalidas");
        deleteTmpDir(dir);
    }

    // =========================================================
    // Task3Report
    // =========================================================

    private void task3_filtraApenasAutomoveis() throws Exception {
        Path dir = tmpDir();
        escreverArquivo(dir, FileNames.SERIE_PARA_RELATORIO,
                "1919BRAXXC7973-6",   // Caminhão — deve ser ignorado
                "0505MEXXXM5282-2",   // Motocicleta — deve ser ignorado
                "2121BRAXXA4566-1");  // Automóvel — deve contar
        escreverArquivo(dir, FileNames.PAISES,
                "Alpha-3 code;English short name",
                "BRA;Brazil",
                "MEX;Mexico");

        new Task3Report(new SerialNumberService()).executar(dir.toString());

        List<String> linhas = lerSaida(dir, FileNames.LISTA_TOTAIS);
        assertEquals(1, linhas.size(), "task3_filtraAutomoveis: apenas 1 país na saída");
        assertEquals("Brazil-1", linhas.get(0), "task3_filtraAutomoveis: Brazil-1");
        deleteTmpDir(dir);
    }

    private void task3_ordenaByNomePais() throws Exception {
        Path dir = tmpDir();
        escreverArquivo(dir, FileNames.SERIE_PARA_RELATORIO,
                "2122MEXXXA3348-4",   // México
                "1920ARGXXA1420-E",   // Argentina
                "2121BRAXXA4566-1");  // Brasil
        escreverArquivo(dir, FileNames.PAISES,
                "Alpha-3 code;English short name",
                "MEX;Mexico",
                "ARG;Argentina",
                "BRA;Brazil");

        new Task3Report(new SerialNumberService()).executar(dir.toString());

        List<String> linhas = lerSaida(dir, FileNames.LISTA_TOTAIS);
        assertEquals(3, linhas.size(), "task3_ordenacao: 3 países");
        assertEquals("Argentina-1", linhas.get(0), "task3_ordenacao: 1º Argentina");
        assertEquals("Brazil-1",    linhas.get(1), "task3_ordenacao: 2º Brazil");
        assertEquals("Mexico-1",    linhas.get(2), "task3_ordenacao: 3º Mexico");
        deleteTmpDir(dir);
    }

    private void task3_usaNomeDoPaisDoArquivo() throws Exception {
        Path dir = tmpDir();
        escreverArquivo(dir, FileNames.SERIE_PARA_RELATORIO,
                "1414BOLXXA0777-D");  // Bolívia
        escreverArquivo(dir, FileNames.PAISES,
                "Alpha-3 code;English short name",
                "BOL;Bolivia (Plurinational State of)");

        new Task3Report(new SerialNumberService()).executar(dir.toString());

        List<String> linhas = lerSaida(dir, FileNames.LISTA_TOTAIS);
        assertEquals(1, linhas.size(), "task3_nomePais: 1 linha");
        assertEquals("Bolivia (Plurinational State of)-1", linhas.get(0), "task3_nomePais: nome completo");
        deleteTmpDir(dir);
    }

    private void task3_siglaDesconhecidaUsaPropriasSigla() throws Exception {
        Path dir = tmpDir();
        escreverArquivo(dir, FileNames.SERIE_PARA_RELATORIO,
                "2121ZZAXXA9999-3");  // sigla ZZA não está no arquivo de países
        escreverArquivo(dir, FileNames.PAISES,
                "Alpha-3 code;English short name",
                "BRA;Brazil");

        new Task3Report(new SerialNumberService()).executar(dir.toString());

        List<String> linhas = lerSaida(dir, FileNames.LISTA_TOTAIS);
        assertEquals(1, linhas.size(), "task3_siglaDesconhecida: 1 linha");
        assertEquals("ZZA-1", linhas.get(0), "task3_siglaDesconhecida: usa própria sigla");
        deleteTmpDir(dir);
    }

    private void task3_semAutomoveis() throws Exception {
        Path dir = tmpDir();
        escreverArquivo(dir, FileNames.SERIE_PARA_RELATORIO,
                "1919BRAXXC7973-6",   // Caminhão
                "0505MEXXXM5282-2");  // Motocicleta
        escreverArquivo(dir, FileNames.PAISES,
                "Alpha-3 code;English short name",
                "BRA;Brazil",
                "MEX;Mexico");

        new Task3Report(new SerialNumberService()).executar(dir.toString());

        List<String> linhas = lerSaida(dir, FileNames.LISTA_TOTAIS);
        assertEquals(0, linhas.size(), "task3_semAutomoveis: saída vazia");
        deleteTmpDir(dir);
    }

    // =========================================================
    // Testes de entrada malformada
    // =========================================================

    private void task2_ignoraSerieComFormatoInvalido() throws Exception {
        Path dir = tmpDir();
        escreverArquivo(dir, FileNames.SERIE_PARA_VERIFICAR,
                "INVALIDA",              // formato incorreto — deve ser ignorada
                "2122BRAXXA3348-F");     // válida — deve ser processada

        new Task2Verifier(new SerialNumberService()).executar(dir.toString());

        List<String> linhas = lerSaida(dir, FileNames.SERIE_VERIFICADA);
        assertEquals(1, linhas.size(), "task2_formatoInvalido: apenas 1 linha na saída");
        assertEquals("2122BRAXXA3348-F verdadeiro", linhas.get(0), "task2_formatoInvalido: linha válida processada");
        deleteTmpDir(dir);
    }

    private void task1_ignoraSerieComTamanhoErrado() throws Exception {
        Path dir = tmpDir();
        escreverArquivo(dir, FileNames.SERIE_SEM_DV,
                "CURTA",               // menos de 14 chars — deve ser ignorada
                "2122BRAXXA3348");     // válida — deve ser processada

        new Task1Generator(new SerialNumberService()).executar(dir.toString());

        List<String> linhas = lerSaida(dir, FileNames.SERIE_COM_DV);
        assertEquals(1, linhas.size(), "task1_tamanhoErrado: apenas 1 linha válida na saída");
        assertEquals("2122BRAXXA3348-F", linhas.get(0), "task1_tamanhoErrado: DV correto da série válida");
        deleteTmpDir(dir);
    }

    private void task1_arquivoVazio() throws Exception {
        Path dir = tmpDir();
        escreverArquivo(dir, FileNames.SERIE_SEM_DV);

        new Task1Generator(new SerialNumberService()).executar(dir.toString());

        List<String> linhas = lerSaida(dir, FileNames.SERIE_COM_DV);
        assertEquals(0, linhas.size(), "task1_arquivoVazio: saída deve ser vazia");
        deleteTmpDir(dir);
    }

    private void task2_arquivoVazio() throws Exception {
        Path dir = tmpDir();
        escreverArquivo(dir, FileNames.SERIE_PARA_VERIFICAR);

        new Task2Verifier(new SerialNumberService()).executar(dir.toString());

        List<String> linhas = lerSaida(dir, FileNames.SERIE_VERIFICADA);
        assertEquals(0, linhas.size(), "task2_arquivoVazio: saída deve ser vazia");
        deleteTmpDir(dir);
    }

    private void task3_arquivoSeriesVazio() throws Exception {
        Path dir = tmpDir();
        escreverArquivo(dir, FileNames.SERIE_PARA_RELATORIO);
        escreverArquivo(dir, FileNames.PAISES,
                "Alpha-3 code;English short name",
                "BRA;Brazil");

        new Task3Report(new SerialNumberService()).executar(dir.toString());

        List<String> linhas = lerSaida(dir, FileNames.LISTA_TOTAIS);
        assertEquals(0, linhas.size(), "task3_arquivoSeriesVazio: saída deve ser vazia");
        deleteTmpDir(dir);
    }

    // =========================================================
    // Utilitários
    // =========================================================

    private Path tmpDir() throws IOException {
        return Files.createTempDirectory("tasks_test_");
    }

    private void escreverArquivo(Path dir, String nome, String... linhas) throws IOException {
        Path arquivo = dir.resolve(nome);
        try (BufferedWriter w = Files.newBufferedWriter(arquivo)) {
            for (String linha : linhas) {
                w.write(linha);
                w.newLine();
            }
        }
    }

    private List<String> lerSaida(Path dir, String nome) throws IOException {
        Path arquivo = dir.resolve(nome);
        List<String> todas = Files.readAllLines(arquivo);
        // Remove linhas em branco no final do arquivo
        while (!todas.isEmpty() && todas.get(todas.size() - 1).isBlank()) {
            todas.remove(todas.size() - 1);
        }
        return todas;
    }

    private void deleteTmpDir(Path dir) throws IOException {
        try (var stream = Files.walk(dir)) {
            stream.sorted(java.util.Comparator.reverseOrder())
                  .forEach(p -> {
                      try {
                          Files.deleteIfExists(p);
                      } catch (IOException e) {
                          System.err.println("Aviso: não foi possível deletar " + p + ": " + e.getMessage());
                      }
                  });
        }
    }

    // =========================================================
    // Helpers de asserção
    // =========================================================

    private static void assertEquals(int esperado, int real, String descricao) {
        if (esperado != real) {
            throw new AssertionError(descricao + " — esperado: " + esperado + ", obtido: " + real);
        }
    }

    private static void assertEquals(String esperado, String real, String descricao) {
        if (!esperado.equals(real)) {
            throw new AssertionError(descricao + " — esperado: \"" + esperado + "\", obtido: \"" + real + "\"");
        }
    }

    private static void assertTrue(boolean condicao, String descricao) {
        if (!condicao) {
            throw new AssertionError(descricao + " — esperado: true");
        }
    }
}
