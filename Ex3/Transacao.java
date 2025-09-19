package Ex3;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Representa uma única transação financeira (depósito ou saque).
 * Esta classe é imutável: uma vez que uma transação é criada, seus dados não podem ser alterados.
 */
public class Transacao {

    // --- Atributos (Estado) ---
    // Usamos 'final' para garantir que, após a criação do objeto, esses valores não possam ser modificados.
    private final String tipo;        
    private final double valor;       
    private final LocalDateTime data; // Armazena a data e a hora exatas em que a transação ocorreu.

    /**
     * Construtor: Cria uma nova instância de Transacao.
     * É chamado quando usamos 'new Transacao(...)'.
     * @param tipo O tipo da transação.
     * @param valor O valor da transação.
     * @param data A data e hora da transação.
     */
    public Transacao(String tipo, double valor, LocalDateTime data) {
        this.tipo = tipo;
        this.valor = valor;
        this.data = data;
    }

    // --- Métodos de Consulta (Getters) ---
    // Permitem que outras classes acessem os valores dos atributos de forma segura, sem poder modificá-los.
    public String getTipo() { return tipo; }

    public double getValor() { return valor; }

    public String getData() {
         // Formata a data para um padrão mais amigável (dia/mês/ano hora:minuto:segundo).
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String dataFormatada = data.format(formatter);
        return dataFormatada;
    }

    /**
     * Sobrescreve o método toString() para fornecer uma representação textual do objeto.
     * Isso é útil para imprimir o objeto de forma legível (ex: com System.out.println).
     */
    @Override
    public String toString() {
        
        return "Transacao {" +
                "tipo = '" + tipo + '\'' +
                ", valor = " + valor +
                ", data = '" + getData() + '\'' +
                '}';
    }

}