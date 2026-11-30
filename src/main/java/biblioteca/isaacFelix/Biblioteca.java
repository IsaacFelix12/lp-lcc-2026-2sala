package biblioteca.isaacFelix;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca implements IBiblioteca {
    private List<Livro> livros;

    public Biblioteca() {
        this.livros = new ArrayList<>();
    }
    
    @Override
    public void cadastrarLivro(Livro livro) throws LIvroJaExiste {
        if (livro == null || livro.getAno() <= 0) {
            throw new IllegalArgumentException("Não é possível cadastrar um livro com ano 0 ou menor.");
        }
        if (livros.contains(livro)) {
            throw new LIvroJaExiste("Este livro já está cadastrado na biblioteca!");
        }
        livros.add(livro);
    }
    
    @Override
    public List<Livro> buscaPorTitulo(String titulo) {
        List<Livro> encontrados = new ArrayList<>();

        for (Livro livro : livros) {
            if (livro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                encontrados.add(livro);
            }
        }

        return encontrados;
    }

     @Override
    public List<Livro> buscaPorAutor(String autor) {
        List<Livro> encontrados = new ArrayList<>();

        for (Livro livro : livros) {
            if (livro.getAutor().toLowerCase().contains(autor.toLowerCase())) {
                encontrados.add(livro);
            }
        }

        return encontrados;
    }

    @Override
    public List<Livro> buscaPorAno(int ano) {
        List<Livro> encontrados = new ArrayList<>();

        for (Livro livro : livros) {
            if (livro.getAno() == ano) {
                encontrados.add(livro);
            }
        }

        return encontrados;
    }
    
    @Override
    public List<Livro> listarTodos() {
        return new ArrayList<>(livros);
    }

}

