public class SerialNumberService {

    private static final String HEX_CHARS = "0123456789ABCDEF";

    private static final java.util.regex.Pattern FORMATO_SEM_DV =
            java.util.regex.Pattern.compile("\\d{4}[A-Z]{3}XX[AMC]\\d{4}");

    private static final java.util.regex.Pattern FORMATO_COM_DV =
            java.util.regex.Pattern.compile("\\d{4}[A-Z]{3}XX[AMC]\\d{4}-[0-9A-F]");

    /** Retorna true se a string corresponde ao formato de série sem dígito verificador. */
    public boolean validarFormatoSemDV(String serie) {
        return serie != null && FORMATO_SEM_DV.matcher(serie).matches();
    }

    /** Retorna true se a string corresponde ao formato de série completa (com dígito verificador). */
    public boolean validarFormatoComDV(String serie) {
        return serie != null && FORMATO_COM_DV.matcher(serie).matches();
    }

    /**
     * Calcula o dígito verificador de um bloco principal de 14 caracteres.
     * Soma os valores ASCII de cada caractere, divide por 16 e usa o resto
     * como índice na tabela hexadecimal.
     */
    public char calcularDV(String bloco14) {
        if (bloco14 == null || bloco14.length() != 14) {
            throw new IllegalArgumentException("Bloco principal deve ter exatamente 14 caracteres: " + bloco14);
        }
        int soma = 0;
        for (int i = 0; i < 14; i++) {
            soma += bloco14.charAt(i);
        }
        return HEX_CHARS.charAt(soma % 16);
    }

    /**
     * Verifica se o dígito verificador de uma série completa (formato XXXXXXXXXXXX-D) está correto.
     * Formato esperado: 14 caracteres + '-' + 1 dígito verificador.
     */
    public boolean verificarDV(String serieCompleta) {
        if (serieCompleta == null || serieCompleta.length() != 16 || serieCompleta.charAt(14) != '-') {
            return false;
        }
        String bloco = serieCompleta.substring(0, 14);
        char dvInformado = serieCompleta.charAt(15);
        return calcularDV(bloco) == dvInformado;
    }

    /**
     * Extrai o código do país (posições 4-6) de um número de série (completo ou sem DV).
     */
    public String extrairPais(String serie) {
        if (serie == null || serie.length() < 7) {
            throw new IllegalArgumentException("Série muito curta para extrair país: " + serie);
        }
        return serie.substring(4, 7);
    }

    /**
     * Extrai o tipo do veículo (posição 9) de um número de série (completo ou sem DV).
     * A: Automóvel, M: Motocicleta, C: Caminhão
     */
    public char extrairTipo(String serie) {
        if (serie == null || serie.length() < 10) {
            throw new IllegalArgumentException("Série muito curta para extrair tipo: " + serie);
        }
        return serie.charAt(9);
    }
}
