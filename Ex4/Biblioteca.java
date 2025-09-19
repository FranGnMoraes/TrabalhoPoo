package Ex4;

import java.util.ArrayList;
import java.util.List;

/**
 * [CLASSE e ABSTRAÇÃO]
 * A classe `Biblioteca` abstrai o conceito de uma biblioteca, gerenciando uma coleção de livros.
 * Ela demonstra o princípio da [COMPOSIÇÃO], onde uma Biblioteca "tem uma" lista de Livros.
 */
public class Biblioteca {
    // --- [ATRIBUTO e ESTADO] ---
    // O estado da Biblioteca é definido pela sua coleção de livros.
    // O encapsulamento (private) garante que a lista só seja manipulada pelos métodos da própria classe.
    private final List<Livro> livros;

    /**
     * [CONSTRUTOR]
     * Cria uma instância de `Biblioteca`, inicializando-a com um estado consistente:
     * uma lista de livros vazia, pronta para receber novos livros.
     */
    public Biblioteca() {
        // Inicializa a lista de livros vazia no construtor.
        this.livros = new ArrayList<>();
    }

    /**
     * [COMPORTAMENTO: COMANDO]
     * Adiciona um livro à coleção da biblioteca.
     * Este método modifica o estado da biblioteca (a lista de livros).
     * @param livro O objeto Livro a ser adicionado.
     */
    public void adicionarLivro(Livro livro) {
        this.livros.add(livro);
        System.out.println("Livro '" + livro.getTitulo() + "' adicionado à biblioteca.");
    }

    /**
     * [COMPORTAMENTO: COMANDO]
     * Procura um livro pelo título e o marca como indisponível (emprestado).
     * Este método altera o estado de um objeto `Livro` contido na lista.
     * [VALIDADE e TRATAMENTO DE EXCEPCIONALIDADE]
     * O método verifica se o livro existe e se está disponível antes de agir,
     * tratando as situações excepcionais (livro não encontrado, já emprestado)
     * para manter a consistência do sistema.
     * @param titulo O título do livro a ser emprestado.
     */
    public void emprestarLivro(String titulo) {
        for (Livro livro : livros) {
            // Usamos equalsIgnoreCase para não diferenciar maiúsculas/minúsculas no título.
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                if (livro.isDisponivel()) { // Verificação de validade
                    livro.setDisponivel(false);
                    System.out.println("Livro '" + titulo + "' emprestado com sucesso.");
                } else {
                    System.out.println("Livro '" + titulo + "' já está emprestado."); // Tratamento de excepcionalidade
                }
                return; // Encontrou o livro, pode sair do método.
            }
        }
        System.out.println("Livro '" + titulo + "' não encontrado na biblioteca."); // Tratamento de excepcionalidade
    }

    /**
     * [COMPORTAMENTO: COMANDO]
     * Procura um livro pelo título e o marca como disponível (devolvido).
     * Altera o estado de um objeto `Livro` da coleção.
     * @param titulo O título do livro a ser devolvido.
     */
    public void devolverLivro(String titulo) {
        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                if (!livro.isDisponivel()) { // Verificação de validade
                    livro.setDisponivel(true);
                    System.out.println("Livro '" + titulo + "' devolvido com sucesso.");
                } else {
                    System.out.println("Livro '" + titulo + "' já estava disponível."); // Tratamento de excepcionalidade
                }
                return;
            }
        }
        System.out.println("Livro '" + titulo + "' não encontrado na biblioteca."); // Tratamento de excepcionalidade
    }

    /**
     * [COMPORTAMENTO: CONSULTA com AÇÃO]
     * Exibe a lista de todos os livros na biblioteca e seu status.
     * Este método consulta o estado da biblioteca (a lista de livros) e realiza
     * uma ação (imprimir no console), mas não modifica o estado dos objetos.
     */
    public void listarLivros() {
        System.out.println("\n--- Catálogo da Biblioteca ---");
        if (livros.isEmpty()) {
            System.out.println("A biblioteca não possui livros no momento.");
        } else {
            for (Livro livro : livros) {
                System.out.println(livro); // Usa o método toString() que implementamos em Livro
            }
        }
        System.out.println("----------------------------\n");
    }
}
