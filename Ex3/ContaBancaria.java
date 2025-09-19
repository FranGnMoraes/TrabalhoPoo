package Ex3;
import java.time.LocalDateTime;
import java.util.List;

/**
 * [CLASSE e ABSTRAÇÃO]
 * Esta classe é uma abstração de uma conta bancária do mundo real.
 * Ela captura os atributos essenciais (número, titular, saldo) e os
 * comportamentos (depositar, sacar, consultar) de uma conta.
 */
public class ContaBancaria {
    // --- [ATRIBUTOS e ESTADO] ---
    // Atributos definem o estado de um objeto. 'private' garante o [ENCAPSULAMENTO],
    // ou seja, o estado só pode ser modificado de forma controlada pelos métodos da classe.
    // 'final' indica que, após a criação do objeto, o valor não pode ser alterado.
    private final String numeroConta;
    private final String titular;
    private double saldo; // Não é 'final' porque seu valor (estado) muda com as operações.
    private final List<Transacao> historicoTransacoes;
    
    /**
     * [CONSTRUTOR]
     * Método especial que cria e inicializa um objeto (uma instância da classe).
     * Garante que todo objeto ContaBancaria nasça em um estado válido e consistente:
     * com número, titular, saldo zerado e um histórico de transações vazio.
     */
    public ContaBancaria(String numeroConta, String titular) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = 0.0;
        this.historicoTransacoes = new java.util.ArrayList<>();
    }

    // --- [COMPORTAMENTO: MÉTODOS DE CONSULTA (Getters)] ---
    // Métodos que retornam informações sobre o estado do objeto sem modificá-lo.
    // Fazem parte da interface pública da classe, permitindo acesso controlado aos dados.
    
    public String getNumeroConta() {return numeroConta;}

    public String getTitular() {return titular;}

    public double getSaldo() {return saldo;}

    public List<Transacao> getHistoricoTransacoes() {
        // [BOA PRÁTICA DE ENCAPSULAMENTO]
        // Retorna uma cópia não modificável da lista para evitar que código externo
        // altere o histórico de transações diretamente, protegendo a integridade do estado.
        return java.util.Collections.unmodifiableList(historicoTransacoes);
    }

    // --- [COMPORTAMENTO: MÉTODOS DE COMANDO (Mutators)] ---
    // Métodos que modificam o estado do objeto.
    
    /**
     * [VALIDADE e TRATAMENTO DE EXCEPCIONALIDADE]
     * Realiza um depósito. Antes de alterar o estado (saldo), o método valida
     * a entrada (valor > 0). Se a condição não for atendida, ele trata a
     * situação excepcional informando o erro, em vez de corromper o estado.
     */
    public void depositar(double valor, LocalDateTime data) {
        if (valor > 0) {
            saldo += valor;
            historicoTransacoes.add(new Transacao("depósito", valor, data));
        } else {
            // Trata a excepcionalidade de um valor inválido.
            System.out.println("Valor de depósito deve ser positivo.");
        }
    }

    /**
     * Realiza um saque, validando se o valor é positivo e se há saldo suficiente.
     * Este é outro exemplo de comando que altera o estado de forma segura.
     */
    public void sacar(double valor, LocalDateTime data) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            historicoTransacoes.add(new Transacao("saque", valor, data));
        } else {
            // Trata a excepcionalidade de saldo insuficiente ou valor inválido.
            System.out.println("Saldo insuficiente ou valor de saque inválido.");
        }
    }
    
    /**
     * Exibe o saldo atual. É um método de consulta com uma ação (imprimir na tela).
     */
    public void consultarSaldo() {
        System.out.println("Saldo atual: R$ " + saldo);
    }

    /**
     * Exibe o histórico de transações formatado.
     * Este método utiliza o [POLIMORFISMO] implicitamente: ao chamar `System.out.println(t)`,
     * o método `toString()` da classe `Transacao` é invocado para obter a representação em texto.
     */
    
    public void getHistorico() {
        System.out.println("Histórico de Transações:");
        /** t é um objeto do tipo Transacao
         * para cada objeto t na lista historicoTransacoes
         * faça o que está dentro do bloco
        */ 
        for (Transacao t : historicoTransacoes) {
            System.out.println(t);
        }

        if (historicoTransacoes.isEmpty()) {
            System.out.println("Nenhuma transação realizada.");
        }
        System.out.println();
    }
}