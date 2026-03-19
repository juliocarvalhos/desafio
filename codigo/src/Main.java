import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        // Diretório dos arquivos de dados: argumento ou pasta "dados" relativa ao diretório atual
        String dirDados = args.length > 0 ? args[0] : "dados";

        SerialNumberService service = new SerialNumberService();

        try {
            new Task1Generator(service).executar(dirDados);
            new Task2Verifier(service).executar(dirDados);
            new Task3Report(service).executar(dirDados);
            System.out.println("Processamento concluído.");
        } catch (IOException e) {
            System.err.println("Erro ao processar arquivos: " + e.getMessage());
            System.exit(1);
        }
    }
}
