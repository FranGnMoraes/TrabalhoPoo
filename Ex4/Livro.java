package Ex4;

/**
 * [CLASSE e ABSTRAÇÃO]
 * A classe `Livro` é uma abstração de um livro do mundo real dentro do contexto de uma biblioteca.
 * Ela captura os aspectos essenciais (atributos) e o estado de um livro.
 * Um [OBJETO] é uma instância desta classe, criado com `new Livro(...)`.
 */
public class Livro {
    // --- [ATRIBUTOS e ESTADO] ---
    // Atributos são as variáveis que definem as características e o estado de um objeto.
    // 'private' garante o [ENCAPSULAMENTO], protegendo o acesso direto aos dados.
    // 'final' indica que, após a criação do objeto, o valor não pode ser alterado (imutabilidade parcial).
    private final String titulo;
    private final String autor;
    private boolean disponivel; // Não é 'final' pois seu valor (estado) muda com empréstimos e devoluções.
    
    /**
     * [CONSTRUTOR]
     * É um método especial que cria e inicializa um objeto. Ele garante que
     * o objeto `Livro` nasça em um estado inicial válido e consistente,
     * com suas especificações definidas e sempre disponível.
     */
    public Livro (String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true; // Um livro novo é sempre cadastrado como disponível.
    }

    // --- [COMPORTAMENTO: CONSULTAS (Getters)] ---
    // Métodos de consulta (ou "queries") retornam informações sobre o estado
    // do objeto, mas não o modificam. Permitem acesso controlado aos atributos encapsulados.
    public String getTitulo() { return titulo;}

    public String getAutor() { return autor;}

    // A convenção para getters de booleanos é usar "is" em vez de "get".
    public boolean isDisponivel() { return disponivel;}

    // --- [COMPORTAMENTO: COMANDO (Setter)] ---
    // Métodos de comando (ou "mutators") alteram o estado do objeto.
    // Este método modifica o estado de disponibilidade do livro.
    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    /**
     * Sobrescreve o método toString() para fornecer uma representação textual do objeto.
     * É um exemplo de [POLIMORFISMO] (sobrescrita de método), permitindo que um objeto `Livro`
     * responda de forma customizada quando tratado como uma String (ex: em um `System.out.println`).
     */
    @Override
    public String toString() {
        return "Livro {" +
                "titulo = '" + titulo + '\'' +
                ", autor = '" + autor + '\'' +
                ", disponivel = " + (disponivel ? "Sim" : "Não") +
                '}';
    }
}
