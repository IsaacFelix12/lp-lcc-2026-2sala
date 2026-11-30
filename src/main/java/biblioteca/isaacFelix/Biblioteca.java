package biblioteca.isaacFelix;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> livros;

    public Biblioteca() {
        this.livros = new ArrayList<>();
    }

    public void cadastrarLivro(Livro livro) {
        if (livro == null || livro.getAno() <= 0) {
            throw new IllegalArgumentException("Não é possível cadastrar um livro com ano 0 ou menor.");
        }
        if (livros.contains(livro)) {
            throw new IllegalArgumentException("Este livro já está cadastrado na biblioteca!");
        }
        livros.add(livro);
    }

    public List<Livro> buscaPorTitulo(String titulo) {
        List<Livro> encontrados = new ArrayList<>();

        for (Livro livro : livros) {
            if (livro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                encontrados.add(livro);
            }
        }

        return encontrados;
    }

    public List<Livro> listarTodos() {
        return new ArrayList<>(livros);
    }

}

