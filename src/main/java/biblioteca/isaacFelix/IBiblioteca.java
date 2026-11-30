package biblioteca.isaacFelix;

import java.util.List;

public interface IBiblioteca {
    void cadastrarLivro(Livro livro) throws LivroJaExiste;
    List<Livro> buscaPorTitulo(String titulo);
    List<Livro> listarTodos();
}
