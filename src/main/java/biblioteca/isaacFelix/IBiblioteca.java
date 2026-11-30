package biblioteca.isaacFelix;

import java.util.List;

public interface IBiblioteca {
    void cadastrarLivro(Livro livro) throws LIvroJaExiste;
    List<Livro> buscaPorTitulo(String titulo);
    List<Livro> buscaPorAutor(String autor);
    List<Livro> buscaPorAno(int ano);
    List<Livro> listarTodos();
}
