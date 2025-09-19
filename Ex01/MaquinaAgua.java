/**
 * Simula uma máquina de água, controlando os níveis de água e copos.
 * A classe segue os princípios de encapsulamento, mantendo seu estado interno
 * protegido e expondo apenas os comportamentos necessários.
 */
public class MaquinaAgua {
    // --- Constantes da Máquina ---
    // Usar 'private static final' é uma boa prática para valores que são fixos
    // e iguais para todas as instâncias da classe. Isso economiza memória.
    private static final int CAPACIDADE_AGUA = 20000; // mL
    private static final int CAPACIDADE_COPOS = 100;  // unidades
    private static final int VOLUME_COPO_200 = 200;   // mL
    private static final int VOLUME_COPO_300 = 300;   // mL

    // --- Atributos de Estado ---
    // 'private' garante o encapsulamento. O estado da máquina só pode ser
    // alterado através de seus métodos (ex: servirCopo, abastecer).
    private int agua;      // Nível atual de água em mL
    private int copos200;  // Quantidade atual de copos de 200mL
    private int copos300;  // Quantidade atual de copos de 300mL

    /**
     * Construtor: Inicializa uma nova máquina com os reservatórios vazios.
     */
    public MaquinaAgua() {
        this.agua = 0;
        this.copos200 = 0;
        this.copos300 = 0;
    }

    // --- Métodos de Consulta (Getters) ---
    // Permitem a consulta do estado atual da máquina.
    public int agua() { return this.agua; }

    public int copos200() { return this.copos200; }

    public int copos300() { return this.copos300; }

    // --- Métodos de Comando (Mutators) ---
    // Alteram o estado da máquina.

    /** Reseta o nível de água para a capacidade máxima. */
    public void abastecerAgua() {
        this.agua = CAPACIDADE_AGUA;
    }

    /** Reseta a quantidade de copos de 200mL para a capacidade máxima. */
    public void abastecerCopo200() {
        this.copos200 = CAPACIDADE_COPOS;
    }

    /** Reseta a quantidade de copos de 300mL para a capacidade máxima. */
    public void abastecerCopo300() {
        this.copos300 = CAPACIDADE_COPOS;
    }

    /**
     * Serve um copo de 200mL, se houver recursos suficientes.
     * @return true se o copo foi servido, false caso contrário.
     */
    public boolean servirCopo200() {
        if (this.copos200 > 0 && this.agua >= VOLUME_COPO_200) {
            this.copos200 -= 1;
            this.agua -= VOLUME_COPO_200;
            return true;
        }
        return false;
    }

    /**
     * Serve um copo de 300mL, se houver recursos suficientes.
     * @return true se o copo foi servido, false caso contrário.
     */
    public boolean servirCopo300() {
        if (this.copos300 > 0 && this.agua >= VOLUME_COPO_300) {
            this.copos300 -= 1;
            this.agua -= VOLUME_COPO_300;
            return true;
        }
        return false;
    }
}
