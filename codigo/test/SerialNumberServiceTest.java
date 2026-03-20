/**
 * Testes unitários para SerialNumberService.
 * Executados via main — sem dependências externas.
 */
public class SerialNumberServiceTest {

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
        SerialNumberServiceTest tests = new SerialNumberServiceTest();
        runTest("calcularDV_exemplosDoEnunciado",  tests::testarCalcularDV);
        runTest("verificarDV_validosEInvalidos",   tests::testarVerificarDV);
        runTest("extrairPais_siglas",              tests::testarExtrairPais);
        runTest("extrairTipo_tiposConhecidos",     tests::testarExtrairTipo);

        System.out.println("\nResultado: " + passed + " passou(ram), " + failed + " falhou(ram).");
        if (failed > 0) System.exit(1);
    }

    // --- calcularDV ---

    private void testarCalcularDV() {
        // Exemplo do enunciado: 2122BRAXXA3348 -> F
        assertEquals('F', new SerialNumberService().calcularDV("2122BRAXXA3348"), "calcularDV enunciado exemplo");

        // Exemplos do arquivo serieSemDV.txt (enunciado):
        // 0505INDXXA6198 -> E
        assertEquals('E', new SerialNumberService().calcularDV("0505INDXXA6198"), "calcularDV 0505INDXXA6198");
        // 0303PNGXXM1831 -> 5
        assertEquals('5', new SerialNumberService().calcularDV("0303PNGXXM1831"), "calcularDV 0303PNGXXM1831");
        // 1617SLBXXA1088 -> 2
        assertEquals('2', new SerialNumberService().calcularDV("1617SLBXXA1088"), "calcularDV 1617SLBXXA1088");
    }

    // --- verificarDV ---

    private void testarVerificarDV() {
        // Verdadeiros
        assertTrue(new SerialNumberService().verificarDV("2122BRAXXA3348-F"), "verificarDV verdadeiro F");
        assertTrue(new SerialNumberService().verificarDV("1920ROUXXA2578-9"), "verificarDV verdadeiro 9");
        assertTrue(new SerialNumberService().verificarDV("0102SAUXXC3327-E"), "verificarDV verdadeiro E");

        // Falsos
        assertFalse(new SerialNumberService().verificarDV("0505MEXXXM5282-4"), "verificarDV falso (DV errado)");
        assertFalse(new SerialNumberService().verificarDV("0910AUSXXM2065-A"), "verificarDV falso (DV errado)");

        // Formato inválido
        assertFalse(new SerialNumberService().verificarDV(null), "verificarDV null");
        assertFalse(new SerialNumberService().verificarDV("CURTA"), "verificarDV série curta");
    }

    // --- extrairPais ---

    private void testarExtrairPais() {
        assertEquals("BRA", new SerialNumberService().extrairPais("2122BRAXXA3348"), "extrairPais BRA");
        assertEquals("MEX", new SerialNumberService().extrairPais("2122MEXXXA3348-4"), "extrairPais MEX");
        assertEquals("ARG", new SerialNumberService().extrairPais("1920ARGXXA1420-E"), "extrairPais ARG");
    }

    // --- extrairTipo ---

    private void testarExtrairTipo() {
        assertEquals('A', new SerialNumberService().extrairTipo("2122BRAXXA3348"), "extrairTipo A");
        assertEquals('M', new SerialNumberService().extrairTipo("0303PNGXXM1831"), "extrairTipo M");
        assertEquals('C', new SerialNumberService().extrairTipo("1919BRAXXC7973-6"), "extrairTipo C");
    }

    // --- Helpers de asserção ---

    private static void assertEquals(char esperado, char real, String descricao) {
        if (esperado != real)
            throw new AssertionError(descricao + " — esperado: '" + esperado + "', obtido: '" + real + "'");
    }

    private static void assertEquals(String esperado, String real, String descricao) {
        if (!esperado.equals(real))
            throw new AssertionError(descricao + " — esperado: \"" + esperado + "\", obtido: \"" + real + "\"");
    }

    private static void assertTrue(boolean condicao, String descricao) {
        if (!condicao)
            throw new AssertionError(descricao + " — esperado: true");
    }

    private static void assertFalse(boolean condicao, String descricao) {
        if (condicao)
            throw new AssertionError(descricao + " — esperado: false");
    }
}
