package Ex3;

import java.time.LocalDateTime;

public class App {
    public static void main(String[] args) throws InterruptedException {
        // Testes das funcionalidades da ContaBancaria
        System.out.println("--- Iniciando Testes da Conta Bancária ---");

        testeOperacoesBasicas();
        testeCondicoesDeErro();
        testeHistoricoVazio();
        testeMultiplasTransacoes();

        System.out.println("\n--- Todos os testes foram concluídos. ---");
    }

    /**
     * Testa as operações básicas de depósito e saque em uma conta.
     * Garante que o saldo é atualizado corretamente e que as transações
     * são registradas no histórico.
     * @throws InterruptedException para permitir o uso de Thread.sleep.
     */
    private static void testeOperacoesBasicas() throws InterruptedException {
        System.out.println("\n[TESTE] Operações básicas (depósito e saque válidos)");
        ContaBancaria conta = new ContaBancaria("12345-6", "João Silva");
        conta.consultarSaldo();

        conta.depositar(1000.0, LocalDateTime.now());
        Thread.sleep(10); // Pequena pausa para diferenciar o timestamp
        conta.consultarSaldo();

        conta.sacar(200.0, LocalDateTime.now());
        Thread.sleep(10);
        conta.consultarSaldo();

        conta.getHistorico();
    }

    /**
     * Testa as validações e o tratamento de erros da conta, como tentar sacar
     * um valor maior que o saldo ou usar valores negativos/zero.
     * O histórico não deve registrar operações inválidas.
     * @throws InterruptedException para permitir o uso de Thread.sleep.
     */
    private static void testeCondicoesDeErro() throws InterruptedException {
        System.out.println("\n[TESTE] Condições de erro (saque inválido, depósito/saque negativo)");
        ContaBancaria conta2 = new ContaBancaria("98765-4", "Maria Oliveira");
        conta2.depositar(500.0, LocalDateTime.now());
        Thread.sleep(10);

        System.out.println("-> Tentando sacar valor maior que o saldo...");
        conta2.sacar(1000.0, LocalDateTime.now()); // Deve falhar
        Thread.sleep(10);

        System.out.println("-> Tentando depositar valor negativo...");
        conta2.depositar(-50.0, LocalDateTime.now()); // Deve falhar
        Thread.sleep(10);

        System.out.println("-> Tentando sacar valor negativo...");
        conta2.sacar(-30.0, LocalDateTime.now()); // Deve falhar
        Thread.sleep(10);

        System.out.println("-> Tentando sacar valor zero...");
        conta2.sacar(0.0, LocalDateTime.now()); // Deve falhar
        Thread.sleep(10);

        conta2.consultarSaldo();
        conta2.getHistorico(); // Histórico deve ter apenas o depósito inicial
    }

    /**
     * Testa o comportamento de uma conta recém-criada, que deve ter
     * saldo zero e nenhum histórico de transações.
     */
    private static void testeHistoricoVazio() {
        System.out.println("\n[TESTE] Conta nova sem transações");
        ContaBancaria conta3 = new ContaBancaria("55555-5", "Carlos Pereira");
        conta3.consultarSaldo();
        conta3.getHistorico();
    }
    /**
     * Testa um cenário com múltiplas operações para verificar o histórico completo,
     * incluindo o saque do saldo total e a tentativa de saque de uma conta zerada.
     * @throws InterruptedException para permitir o uso de Thread.sleep.
     */
    private static void testeMultiplasTransacoes() throws InterruptedException {
        System.out.println("\n[TESTE] Múltiplas transações e saque total");
        ContaBancaria conta4 = new ContaBancaria("44444-4", "Ana Souza");
        conta4.depositar(2000.0, LocalDateTime.now());
        Thread.sleep(10);
        conta4.sacar(500.0, LocalDateTime.now());
        Thread.sleep(10);
        conta4.depositar(300.0, LocalDateTime.now());
        Thread.sleep(10);
        conta4.sacar(100.0, LocalDateTime.now());
        Thread.sleep(10);
        conta4.consultarSaldo();
        conta4.getHistorico();

        System.out.println("-> Tentando sacar o saldo total...");
        conta4.sacar(1700.0, LocalDateTime.now()); // Deve ser ok
        Thread.sleep(10);
        conta4.consultarSaldo();
        conta4.getHistorico();

        System.out.println("-> Tentando sacar de conta zerada...");
        conta4.sacar(100.0, LocalDateTime.now()); // Deve falhar
        conta4.consultarSaldo();

    }
}
