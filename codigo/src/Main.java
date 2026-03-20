import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        // Diretório dos arquivos de dados: argumento ou pasta "dados" relativa ao diretório atual
        String dirDados = args.length > 0 ? args[0] : "dados";

        SerialNumberService service = new SerialNumberService();

        boolean sucesso = true;

        try {
            new Task1Generator(service).executar(dirDados);
        } catch (IOException e) {
            System.err.println("Erro na Tarefa 1 (dir: " + dirDados + "): " + e.getMessage());
            sucesso = false;
        }

        try {
            new Task2Verifier(service).executar(dirDados);
        } catch (IOException e) {
            System.err.println("Erro na Tarefa 2 (dir: " + dirDados + "): " + e.getMessage());
            sucesso = false;
        }

        try {
            new Task3Report(service).executar(dirDados);
        } catch (IOException e) {
            System.err.println("Erro na Tarefa 3 (dir: " + dirDados + "): " + e.getMessage());
            sucesso = false;
        }

        if (sucesso) {
            System.out.println("Processamento concluído.");
        } else {
            System.exit(1);
        }
    }
}
