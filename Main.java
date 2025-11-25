import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    private final HeapMaxima heapCargas;
    private final Scanner scanner;

    public Main() {
        this.heapCargas = new HeapMaxima();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Exibe o menu principal
     */
    private void exibirMenu() {
        System.out.println("\n========================================");
        System.out.println("  SISTEMA DE DISTRIBUICAO DE CARGAS");
        System.out.println("========================================");
        System.out.println("1. Carregar cargas do arquivo CSV");
        System.out.println("2. Inserir carga manualmente");
        System.out.println("3. Ver carga de maior prioridade");
        System.out.println("4. Remover carga de maior prioridade");
        System.out.println("5. Mostrar todas as cargas ordenadas");
        System.out.println("6. Sair");
        System.out.println("========================================");
        System.out.print("Escolha uma opcao: ");
    }

    /**
     * Carrega cargas de um arquivo CSV
     * Formato: id,tipo,urgencia,peso,descricao
     */
    private void carregarCSV() {
        System.out.print("\nDigite o nome do arquivo CSV (ex: cargas.csv): ");
        String nomeArquivo = scanner.nextLine().trim();

        BufferedReader br = null;
        int linhasCarregadas = 0;
        int linhasComErro = 0;

        try {
            br = new BufferedReader(new FileReader(nomeArquivo));
            String linha;
            int numeroLinha = 0;

            while ((linha = br.readLine()) != null) {
                numeroLinha++;
                linha = linha.trim();

                // Ignora linhas vazias
                if (linha.isEmpty()) {
                    continue;
                }

                // Ignora cabeçalho (se houver)
                if (numeroLinha == 1 && linha.toLowerCase().contains("id") && 
                    linha.toLowerCase().contains("tipo")) {
                    continue;
                }

                try {
                    String[] campos = linha.split(",");

                    if (campos.length < 5) {
                        System.out.println("  [AVISO] Linha " + numeroLinha + " ignorada (campos insuficientes)");
                        linhasComErro++;
                        continue;
                    }

                    int id = Integer.parseInt(campos[0].trim());
                    int tipo = Integer.parseInt(campos[1].trim());
                    int urgencia = Integer.parseInt(campos[2].trim());
                    int peso = Integer.parseInt(campos[3].trim());
                    String descricao = campos[4].trim();

                    Carga carga = new Carga(id, tipo, urgencia, peso, descricao);
                    heapCargas.inserir(carga);
                    linhasCarregadas++;

                } catch (NumberFormatException e) {
                    System.out.println("  [AVISO] Linha " + numeroLinha + " ignorada (formato numerico invalido)");
                    linhasComErro++;
                }
            }

            System.out.println("\n[SUCESSO] " + linhasCarregadas + " cargas carregadas do arquivo!");
            if (linhasComErro > 0) {
                System.out.println("[INFO] " + linhasComErro + " linhas foram ignoradas por erros.");
            }

        } catch (IOException e) {
            System.out.println("\n[ERRO] Nao foi possivel ler o arquivo: " + e.getMessage());
            System.out.println("Verifique se o arquivo existe e esta no diretorio correto.");
        } finally {
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    System.out.println("[AVISO] Erro ao fechar o arquivo.");
                }
            }
        }
    }

    /**
     * Insere uma carga manualmente via console
     */
    private void inserirManual() {
        try {
            System.out.println("\n--- INSERIR NOVA CARGA ---");
            
            System.out.print("ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            
            System.out.print("Tipo: ");
            int tipo = Integer.parseInt(scanner.nextLine().trim());
            
            System.out.print("Urgencia: ");
            int urgencia = Integer.parseInt(scanner.nextLine().trim());
            
            System.out.print("Peso: ");
            int peso = Integer.parseInt(scanner.nextLine().trim());
            
            System.out.print("Descricao: ");
            String descricao = scanner.nextLine().trim();

            Carga carga = new Carga(id, tipo, urgencia, peso, descricao);
            heapCargas.inserir(carga);

            System.out.println("\n[SUCESSO] Carga inserida com prioridade calculada: " + 
                             carga.getPrioridadeCalculada());

        } catch (NumberFormatException e) {
            System.out.println("\n[ERRO] Valor numerico invalido. Tente novamente.");
        }
    }

    /**
     * Exibe a carga de maior prioridade sem remover
     */
    private void verMaiorPrioridade() {
        if (heapCargas.estaVazia()) {
            System.out.println("\n[INFO] Nao ha cargas na fila.");
            return;
        }

        Carga maiorPrioridade = heapCargas.obterMaximo();
        System.out.println("\n--- CARGA DE MAIOR PRIORIDADE ---");
        System.out.println(maiorPrioridade);
    }

    /**
     * Remove e exibe a carga de maior prioridade
     */
    private void removerMaiorPrioridade() {
        if (heapCargas.estaVazia()) {
            System.out.println("\n[INFO] Nao ha cargas na fila.");
            return;
        }

        Carga removida = heapCargas.removerMaximo();
        System.out.println("\n--- CARGA REMOVIDA ---");
        System.out.println(removida);
        System.out.println("\n[INFO] Cargas restantes na fila: " + heapCargas.getTamanho());
    }

    /**
     * Mostra todas as cargas ordenadas por prioridade
     * Cria uma cópia da heap para não destruir a original
     */
    private void mostrarTodasOrdenadas() {
        if (heapCargas.estaVazia()) {
            System.out.println("\n[INFO] Nao ha cargas na fila.");
            return;
        }

        System.out.println("\n--- TODAS AS CARGAS (ORDENADAS POR PRIORIDADE) ---");
        System.out.println("Total de cargas: " + heapCargas.getTamanho());
        System.out.println();

        // Cria uma cópia da heap para não destruir a original
        HeapMaxima heapCopia = copiarHeap();

        int posicao = 1;
        while (!heapCopia.estaVazia()) {
            Carga carga = heapCopia.removerMaximo();
            System.out.println(posicao + ". " + carga);
            posicao++;
        }
    }

    /**
     * Cria uma cópia da heap original
     * Insere todos os elementos em uma nova heap
     */
    private HeapMaxima copiarHeap() {
        HeapMaxima heapOriginal = this.heapCargas;
        HeapMaxima heapTemp = new HeapMaxima();
        HeapMaxima heapNova = new HeapMaxima();

        // Transfere todas as cargas para heapTemp e heapNova
        while (!heapOriginal.estaVazia()) {
            Carga carga = heapOriginal.removerMaximo();
            heapTemp.inserir(carga);
            heapNova.inserir(carga);
        }

        // Restaura a heap original
        while (!heapTemp.estaVazia()) {
            Carga carga = heapTemp.removerMaximo();
            heapOriginal.inserir(carga);
        }

        return heapNova;
    }

    /**
     * Executa o sistema
     */
    public void executar() {
        boolean continuar = true;

        System.out.println("\n*** BEM-VINDO AO SISTEMA DE DISTRIBUICAO DE CARGAS ***");

        while (continuar) {
            exibirMenu();

            try {
                String opcaoStr = scanner.nextLine().trim();
                
                if (opcaoStr.isEmpty()) {
                    continue;
                }

                int opcao = Integer.parseInt(opcaoStr);

                switch (opcao) {
                    case 1:
                        carregarCSV();
                        break;
                    case 2:
                        inserirManual();
                        break;
                    case 3:
                        verMaiorPrioridade();
                        break;
                    case 4:
                        removerMaiorPrioridade();
                        break;
                    case 5:
                        mostrarTodasOrdenadas();
                        break;
                    case 6:
                        System.out.println("\n[INFO] Encerrando o sistema...");
                        System.out.println("Ate logo!");
                        continuar = false;
                        break;
                    default:
                        System.out.println("\n[ERRO] Opcao invalida! Escolha entre 1 e 6.");
                }

            } catch (NumberFormatException e) {
                System.out.println("\n[ERRO] Digite um numero valido!");
            } catch (Exception e) {
                System.out.println("\n[ERRO] Ocorreu um erro inesperado: " + e.getMessage());
            }
        }

        scanner.close();
    }

    /**
     * Método main
     */
    public static void main(String[] args) {
        Main sistema = new Main();
        sistema.executar();
    }
}
