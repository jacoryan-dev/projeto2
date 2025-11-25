public class Carga {
    private final int id;
    private final int tipo;
    private final int urgencia;
    private final int peso;
    private final String descricao;
    private final int prioridadeCalculada;

    /**
     * Construtor da Carga
     * @param id Identificador único da carga
     * @param tipo Tipo da carga
     * @param urgencia Nível de urgência da carga
     * @param peso Peso da carga
     * @param descricao Descrição textual da carga
     */
    public Carga(int id, int tipo, int urgencia, int peso, String descricao) {
        this.id = id;
        this.tipo = tipo;
        this.urgencia = urgencia;
        this.peso = peso;
        this.descricao = descricao;
        
        // Calcula a prioridade conforme fórmula especificada no projeto:
        // Urgência * 10: peso maior para urgência (critério mais importante)
        // Peso * 2: peso intermediário para o peso da carga
        // Tipo * 5: peso intermediário para o tipo de carga
        this.prioridadeCalculada = (urgencia * 10) + (peso * 2) + (tipo * 5);
    }

    /**
     * Verifica se esta carga tem prioridade maior que outra para ordenação na heap
     * Implementa lógica de comparação com critérios de desempate hierárquicos
     * 
     * Hierarquia de priorização (aplicada em ordem):
     * 1. Maior prioridade calculada (fórmula do projeto)
     * 2. Maior urgência (primeiro desempate - critério mais crítico)
     * 3. Maior peso (segundo desempate - critério logístico)
     * 4. Menor ID (terceiro desempate - FIFO, quem chegou primeiro tem vantagem)
     * 
     * @param outra Carga a ser comparada
     * @return true se esta carga deve ter prioridade sobre a outra na Heap Máxima
     */
    public boolean ehMaiorQue(Carga outra) {
        // 1º critério: compara prioridade calculada pela fórmula
        if (this.prioridadeCalculada != outra.prioridadeCalculada) {
            return this.prioridadeCalculada > outra.prioridadeCalculada;
        }
        
        // 2º critério (desempate): maior urgência tem prioridade
        if (this.urgencia != outra.urgencia) {
            return this.urgencia > outra.urgencia;
        }
        
        // 3º critério (desempate): maior peso tem prioridade
        if (this.peso != outra.peso) {
            return this.peso > outra.peso;
        }
        
        // 4º critério (desempate final): menor ID vence (FIFO - First In, First Out)
        // Garante que cargas com mesma prioridade sejam processadas na ordem de chegada
        return this.id < outra.id;
    }

    // Getters
    public int getId() {
        return id;
    }

    public int getTipo() {
        return tipo;
    }

    public int getUrgencia() {
        return urgencia;
    }

    public int getPeso() {
        return peso;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getPrioridadeCalculada() {
        return prioridadeCalculada;
    }

    @Override
    public String toString() {
        // Formatação personalizada para melhor legibilidade no console
        return String.format("| ID: %03d | Prioridade: %4d | Urgencia: %2d | Peso: %3d | Tipo: %2d | Descricao: %-30s |",
                id, prioridadeCalculada, urgencia, peso, tipo, 
                descricao.length() > 30 ? descricao.substring(0, 27) + "..." : descricao);
    }
}
