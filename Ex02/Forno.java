/**
 * [ABSTRAÇÃO e CLASSE]
 * A classe `Forno` é uma abstração de um forno do mundo real. Ela captura
 * os aspectos essenciais (atributos) e as ações que ele pode realizar (comportamentos).
 * Um [OBJETO] é uma instância desta classe, criado com `new Forno(...)`.
 */
public class Forno {

    // --- [ATRIBUTOS] ---
    // Atributos são as variáveis que definem as características de um objeto.
    // 'public final' define atributos que são parte da especificação do modelo
    // e não podem ser alterados após a criação do objeto (são constantes para aquela instância).
    public final int volume;
    public final int tensao;
    public final int potencia;
    public final int largura;
    public final int altura;
    public final int profundidade;

    // --- Constantes de Operação ---
    // Usar constantes melhora a legibilidade e facilita a manutenção.
    private static final int TEMP_MIN = 50;
    private static final int TEMP_MAX = 300;
    private static final int[] TEMP_STEPS = {50, 100, 150, 200, 220, 250, 300};

    // --- [ESTADO] ---
    // O estado de um objeto é o conjunto de valores de seus atributos em um dado momento.
    // Estes atributos são 'private' (encapsulados) e seus valores mudam durante o uso do forno.
    private int temperatura;
    private boolean ligado;
    
    /**
     * [CONSTRUTOR]
     * É um método especial que cria e inicializa um objeto. Ele garante que
     * o objeto `Forno` nasça em um estado inicial válido e consistente:
     * com suas especificações de fábrica definidas e sempre desligado.
     */
    Forno(int volume, int tensao, int potencia, int largura, int altura, int profundidade) {
        this.volume = volume;
        this.tensao = tensao;
        this.potencia = potencia;
        this.largura = largura;
        this.altura = altura;
        this.profundidade = profundidade;
        this.temperatura = 0; // Estado inicial: temperatura zerada.
        this.ligado = false; // Estado inicial: desligado.
    }

    // --- [COMPORTAMENTO: CONSULTAS] ---
    // Métodos de consulta (ou "getters") retornam informações sobre o estado
    // do objeto, mas não o modificam.
    public int temperatura() {
        return this.temperatura;
    }

    public boolean ligado() {
        return this.ligado;
    }

    /**
     * [COMPORTAMENTO: COMANDO]
     * Métodos de comando (ou "mutators") alteram o estado do objeto.
     * Este comando pode ligar o forno ou aumentar sua temperatura.
     * Aumenta a temperatura em "degraus".
     * Se o forno estiver desligado, este comando o liga na temperatura mínima (50°C).
     */
    public void aumentarTemperatura() {
        // Se estiver desligado, liga e define a temperatura inicial.
        if (!ligado) {
            this.ligado = true;
            this.temperatura = TEMP_MIN;
            return; // Sai do método após ligar.
        }

        // [MELHORIA] Verificação explícita usando a constante.
        // Se a temperatura já está no máximo, não há necessidade de percorrer o loop.
        if (this.temperatura >= TEMP_MAX) {
            return;
        }

        // Procura a temperatura atual nos degraus e avança para o próximo, se não for o máximo.
        for (int i = 0; i < TEMP_STEPS.length - 1; i++) {
            if (this.temperatura == TEMP_STEPS[i]) {
                this.temperatura = TEMP_STEPS[i + 1];
                return; // Sai do método após aumentar.
            }
        }
        // Se o loop terminar, significa que já está na temperatura máxima ou em um valor inválido.
    }

    /**
     * Outro exemplo de [COMANDO] que modifica o estado (`temperatura`).
     * Diminui a temperatura em "degraus".
     * Só funciona se o forno estiver ligado.
     */
    public void diminuirTemperatura() {
        if (ligado) {
            // Procura a temperatura atual nos degraus e volta para o anterior, se não for o mínimo.
            for (int i = TEMP_STEPS.length - 1; i > 0; i--) {
                if (this.temperatura == TEMP_STEPS[i]) {
                    this.temperatura = TEMP_STEPS[i - 1];
                    return; // Sai do método após diminuir.
                }
            }
        }
        // Se o forno estiver desligado ou na temperatura mínima, não faz nada.
    }

    /**
     * Um [COMANDO] que altera múltiplos atributos de estado (`temperatura` e `ligado`).
     * Desliga o forno imediatamente e zera a temperatura.
     */
    public void desligar() {
        this.temperatura = 0;
        this.ligado = false;
    }

    // --- Métodos para o Timer ---

    /** Armazena o tempo do timer em minutos. */
    private int timer; // em minutos

    /**
     * [VALIDADE e TRATAMENTO DE EXCEPCIONALIDADE]
     * Este método demonstra a validação de dados. Ele garante que o valor do timer
     * permaneça dentro de um intervalo válido (1 a 120), tratando valores
     * fora da [ESPECIFICAÇÃO] para manter o objeto em um estado consistente.
     * Define o tempo do timer em minutos.
     * O valor é limitado entre 1 e 120 minutos.
     */
    public void setTimer(int minutos) {
        if (minutos < 1) {
            this.timer = 1; // Garante que o mínimo seja 1.
        } else if (minutos > 120) {
            this.timer = 120; // Garante que o máximo seja 120.
        } else {
            this.timer = minutos;
        }
    }

    /**
     * Uma [CONSULTA] que retorna o valor do atributo de estado `timer`.
     */
    public int tempoRestante() {
        return this.timer;
    }

    /**
     * Um [COMANDO] que simula a passagem do tempo, alterando o estado do `timer`.
     * Simula a passagem de 1 minuto.
     * Se o timer chegar a zero, o forno desliga automaticamente.
     */
    public void tick() {
        // O timer só avança se o forno estiver ligado e com tempo definido.
        if (this.ligado && this.timer > 0) {
            this.timer--;
            if (this.timer == 0) {
                this.desligar();
            }
        }
    }
}
