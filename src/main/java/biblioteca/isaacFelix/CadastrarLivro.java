package biblioteca.isaacFelix;

import java.util.Scanner;

public class CadastrarLivro {
    private Biblioteca biblioteca;

    public CadastrarLivro(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
    }

    public void cadastrar(Scanner leitor) {
        System.out.println("--- Cadastro de livro ---");
        System.out.print("Título: ");
        String titulo = leitor.nextLine();

        System.out.print("Autor: ");
        String autor = leitor.nextLine();

        int ano = lerAnoValido(leitor);

        Livro novoLivro = new Livro(titulo, autor, ano);
        try {
            biblioteca.cadastrarLivro(novoLivro);
            System.out.println("Livro cadastrado!");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private int lerAnoValido(Scanner leitor) {
        while (true) {
            System.out.print("Ano Lido: ");
            try {
                int ano = Integer.parseInt(leitor.nextLine().trim());
                if (ano <= 0) {
                    System.out.println("Ano inválido! Digite um número maior que 0.");
                    continue;
                }
                return ano;
            } catch (NumberFormatException e) {
                System.out.println("Digite um ano numérico válido.");
            }
        }
    }
}

