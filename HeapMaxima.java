public class HeapMaxima {
    private Carga[] vetorCargas;
    private int tamanho;
    private int capacidade;

    /**
     * Construtor da Heap Máxima
     * @param capacidadeInicial Capacidade inicial do vetor
     */
    public HeapMaxima(int capacidadeInicial) {
        this.capacidade = capacidadeInicial;
        this.vetorCargas = new Carga[capacidade];
        this.tamanho = 0;
    }

    /**
     * Construtor padrão com capacidade inicial de 10
     */
    public HeapMaxima() {
        this(10);
    }

    /**
     * Garante que o vetor tenha capacidade suficiente
     * Dobra o tamanho do vetor quando necessário
     */
    private void garantirCapacidade() {
        if (tamanho >= capacidade) {
            // Dobra a capacidade para otimizar realocações futuras
            capacidade = capacidade * 2;
            Carga[] novoVetor = new Carga[capacidade];
            
            // Copia todos os elementos para o novo vetor usando System.arraycopy (mais eficiente)
            System.arraycopy(vetorCargas, 0, novoVetor, 0, tamanho);
            
            vetorCargas = novoVetor;
        }
    }

    /**
     * Insere uma nova carga na heap
     * @param c Carga a ser inserida
     */
    public void inserir(Carga c) {
        garantirCapacidade();
        
        // Insere no final do vetor (última posição disponível)
        vetorCargas[tamanho] = c;
        
        // Reorganiza subindo o elemento até restaurar a propriedade de heap máxima
        reorganizarParaCima(tamanho);
        
        tamanho++;
    }

    /**
     * Remove e retorna a carga de maior prioridade
     * @return Carga de maior prioridade ou null se a heap estiver vazia
     */
    public Carga removerMaximo() {
        if (tamanho == 0) {
            return null;
        }
        
        // O máximo está sempre na raiz (índice 0) em uma heap máxima
        Carga maximo = vetorCargas[0];
        
        // Move o último elemento para a raiz para manter a estrutura completa
        tamanho--;
        vetorCargas[0] = vetorCargas[tamanho];
        vetorCargas[tamanho] = null; // Limpa a referência para evitar memory leak
        
        // Reorganiza descendo o elemento da raiz até restaurar a propriedade de heap
        if (tamanho > 0) {
            reorganizarParaBaixo(0);
        }
        
        return maximo;
    }

    /**
     * Reorganiza um elemento subindo na heap até sua posição correta
     * Usado após inserção para manter a propriedade de heap máxima
     * @param indice Índice do elemento a reorganizar
     */
    private void reorganizarParaCima(int indice) {
        // Continua subindo enquanto não chegar na raiz e violar a propriedade de heap
        while (indice > 0) {
            int indicePai = (indice - 1) / 2; // Fórmula do índice do pai em heap binária
            
            // Se o filho tem maior prioridade que o pai, viola a propriedade de heap máxima
            if (vetorCargas[indice].ehMaiorQue(vetorCargas[indicePai])) {
                trocar(indice, indicePai);
                indice = indicePai; // Sobe para a posição do pai
            } else {
                break; // Propriedade de heap máxima restaurada
            }
        }
    }

    /**
     * Reorganiza um elemento descendo na heap até sua posição correta
     * Usado após remoção para manter a propriedade de heap máxima
     * @param indice Índice do elemento a reorganizar
     */
    private void reorganizarParaBaixo(int indice) {
        while (true) {
            // Fórmulas dos índices dos filhos em heap binária
            int indiceFilhoEsquerdo = 2 * indice + 1;
            int indiceFilhoDireito = 2 * indice + 2;
            int indiceMaior = indice;
            
            // Verifica se o filho esquerdo existe e tem maior prioridade
            if (indiceFilhoEsquerdo < tamanho && 
                vetorCargas[indiceFilhoEsquerdo].ehMaiorQue(vetorCargas[indiceMaior])) {
                indiceMaior = indiceFilhoEsquerdo;
            }
            
            // Verifica se o filho direito existe e tem maior prioridade
            if (indiceFilhoDireito < tamanho && 
                vetorCargas[indiceFilhoDireito].ehMaiorQue(vetorCargas[indiceMaior])) {
                indiceMaior = indiceFilhoDireito;
            }
            
            // Se algum filho tem maior prioridade, viola a propriedade de heap máxima
            if (indiceMaior != indice) {
                trocar(indice, indiceMaior);
                indice = indiceMaior; // Desce para a posição do filho
            } else {
                break; // Propriedade de heap máxima restaurada
            }
        }
    }

    /**
     * Troca dois elementos no vetor de cargas
     * Operação auxiliar fundamental para reorganização da heap
     * @param i Índice do primeiro elemento
     * @param j Índice do segundo elemento
     */
    private void trocar(int i, int j) {
        Carga temp = vetorCargas[i];
        vetorCargas[i] = vetorCargas[j];
        vetorCargas[j] = temp;
    }

    /**
     * Retorna o tamanho atual da heap
     * @return Número de elementos na heap
     */
    public int getTamanho() {
        return tamanho;
    }

    /**
     * Verifica se a heap está vazia
     * @return true se a heap estiver vazia
     */
    public boolean estaVazia() {
        return tamanho == 0;
    }

    /**
     * Retorna a carga de maior prioridade sem remover
     * @return Carga de maior prioridade ou null se a heap estiver vazia
     */
    public Carga obterMaximo() {
        if (tamanho == 0) {
            return null;
        }
        // Em heap máxima, o elemento de maior prioridade está sempre na raiz
        return vetorCargas[0];
    }

    @Override
    public String toString() {
        if (tamanho == 0) {
            return "HeapMaxima[vazia]";
        }
        
        StringBuilder sb = new StringBuilder("HeapMaxima[tamanho=" + tamanho + "]\n");
        for (int i = 0; i < tamanho; i++) {
            sb.append("  [").append(i).append("] ").append(vetorCargas[i]).append("\n");
        }
        return sb.toString();
    }
}
