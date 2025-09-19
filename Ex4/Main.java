package Ex4;

/**
 * A classe Main é o ponto de entrada da aplicação.
 * Seu objetivo é testar a [ESPECIFICAÇÃO] do exercício, demonstrando a criação
 * e a interação entre os [OBJETOS] `Biblioteca` e `Livro`.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Criação de um [OBJETO] do tipo Biblioteca.
        // 'minhaBiblioteca' é uma instância da classe 'Biblioteca'.
        Biblioteca minhaBiblioteca = new Biblioteca();

        // 2. Criação de [OBJETOS] do tipo Livro e adição à biblioteca.
        // Aqui, estamos enviando comandos para o objeto 'minhaBiblioteca'.
        minhaBiblioteca.adicionarLivro(new Livro("O Senhor dos Anéis", "J.R.R. Tolkien"));
        minhaBiblioteca.adicionarLivro(new Livro("O Hobbit", "J.R.R. Tolkien"));
        minhaBiblioteca.adicionarLivro(new Livro("Dom Casmurro", "Machado de Assis"));
        minhaBiblioteca.adicionarLivro(new Livro("Turma da Monica", "Mauricio de Sousa"));

        // 3. [CONSULTA] do estado da biblioteca e seus livros.
        minhaBiblioteca.listarLivros();

        // 4. Enviando [COMANDOS] para modificar o estado dos livros.
        System.out.println(">>> Realizando empréstimos...");
        minhaBiblioteca.emprestarLivro("O Hobbit");
        minhaBiblioteca.emprestarLivro("Dom Casmurro");

        // Teste de [EXCEPCIONALIDADE]: tentar emprestar um livro que não existe.
        minhaBiblioteca.emprestarLivro("A Guerra dos Tronos");

        // 5. [CONSULTA] novamente para verificar a mudança de estado.
        minhaBiblioteca.listarLivros();

        // Teste de [EXCEPCIONALIDADE]: tentar emprestar um livro já emprestado.
        System.out.println(">>> Tentando emprestar um livro já emprestado...");
        minhaBiblioteca.emprestarLivro("O Hobbit");

        // 6. Enviando outro [COMANDO] para reverter o estado de um livro.
        System.out.println("\n>>> Realizando devolução...");
        minhaBiblioteca.devolverLivro("O Hobbit");

        // 7. [CONSULTA] final para confirmar o estado final dos objetos.
        minhaBiblioteca.listarLivros();
    }
}
