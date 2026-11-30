package biblioteca.isaacFelix;

import java.util.List;
import java.util.Scanner;

public class Aplicação {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        CadastrarLivro cadastro = new CadastrarLivro(biblioteca);

        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n--- MINHA BIBLIOTECA ---");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Listar livros cadastrados");
            System.out.println("3 - Buscar livro por título");
            System.out.println("4 - Sair");
            System.out.println("5 - Buscar livro por autor");
            System.out.println("6 - Buscar livro por ano");
            System.out.print("Escolha: ");

            opcao = Integer.parseInt(leitor.nextLine());

            if (opcao == 1) {
                cadastro.cadastrar(leitor);
            } else if (opcao == 2) {
                List<Livro> lista = biblioteca.listarTodos();
                if (lista.isEmpty()) {
                    System.out.println("Nenhum livro cadastrado.");
                } else {
                    for (Livro l : lista) {
                        System.out.println(l);
                    }
                }
            } else if (opcao == 3) {
                System.out.print("Título: ");
                String titulo = leitor.nextLine();
                List<Livro> achados = biblioteca.buscaPorTitulo(titulo);
                if (achados.isEmpty()) {
                    System.out.println("Livro não encontrado.");
                } else {
                    for (Livro l : achados) {
                        System.out.println(l);
                    }
                }
            } else if (opcao == 5) {
                System.out.print("Autor: ");
                String autor = leitor.nextLine();
                List<Livro> achados = biblioteca.buscaPorAutor(autor);
                if (achados.isEmpty()) {
                    System.out.println("Nenhum livro encontrado para este autor.");
                } else {
                    for (Livro l : achados) {
                        System.out.println(l);
                    }
                }
            } else if (opcao == 6) {
                System.out.print("Ano: ");
                int ano = Integer.parseInt(leitor.nextLine());
                List<Livro> achados = biblioteca.buscaPorAno(ano);
                if (achados.isEmpty()) {
                    System.out.println("Nenhum livro encontrado para este ano.");
                } else {
                    for (Livro l : achados) {
                        System.out.println(l);
                    }
                }
            }
        }

        leitor.close();
    }
}

//parou aqui





