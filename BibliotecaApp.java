import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BibliotecaApp {

    // ==================== CLASSE LIVRO ====================

    static class Livro {

        String titulo;
        String autor;
        String isbn;

        boolean disponivel = true;

        LocalDateTime dataEmprestimo;
        LocalDateTime dataDevolucao;

        Livro(String titulo, String autor, String isbn) {

            this.titulo = titulo;
            this.autor = autor;
            this.isbn = isbn;
        }

        void emprestar() {

            disponivel = false;

            dataEmprestimo = LocalDateTime.now();
        }

        void devolver() {

            disponivel = true;

            dataDevolucao = LocalDateTime.now();
        }

        String mostrarInfo() {

            DateTimeFormatter formato =
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

            String emprestimo = "Nenhum";
            String devolucao = "Nenhuma";

            if (dataEmprestimo != null) {

                emprestimo =
                        dataEmprestimo.format(formato);
            }

            if (dataDevolucao != null) {

                devolucao =
                        dataDevolucao.format(formato);
            }

            return "\nTítulo: " + titulo +
                    "\nAutor: " + autor +
                    "\nISBN: " + isbn +
                    "\nDisponível: " +
                    (disponivel ? "Sim" : "Não") +
                    "\nData empréstimo: " +
                    emprestimo +
                    "\nData devolução: " +
                    devolucao;
        }
    }

    // ==================== CLASSE ALUNO ====================

    static class Aluno {

        String nome;

        ArrayList<Livro> livrosEmprestados =
                new ArrayList<>();

        Aluno(String nome) {

            this.nome = nome;
        }

        void emprestarLivro(Livro livro) {

            if (livro.disponivel) {

                livro.emprestar();

                livrosEmprestados.add(livro);

                System.out.println(
                        "\nLivro emprestado com sucesso!"
                );

            } else {

                System.out.println(
                        "\nLivro indisponível."
                );
            }
        }

        void devolverLivro(Livro livro) {

            if (livrosEmprestados.contains(livro)) {

                livro.devolver();

                livrosEmprestados.remove(livro);

                System.out.println(
                        "\nLivro devolvido com sucesso!"
                );

            } else {

                System.out.println(
                        "\nEste livro não está com o aluno."
                );
            }
        }

        void mostrarEmprestimos() {

            System.out.println(
                    "\n===== LIVROS EMPRESTADOS ====="
            );

            if (livrosEmprestados.isEmpty()) {

                System.out.println(
                        "Nenhum livro emprestado."
                );

            } else {

                for (Livro livro : livrosEmprestados) {

                    System.out.println(
                            "- " + livro.titulo
                    );
                }
            }
        }
    }

    // ==================== MAIN ====================

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        ArrayList<Livro> livros =
                new ArrayList<>();

        // ==================== 20 LIVROS ====================

        livros.add(new Livro("Java Básico", "Ana Silva", "9781111111111"));
        livros.add(new Livro("POO em Java", "Carlos Souza", "9782222222222"));
        livros.add(new Livro("Banco de Dados", "Maria Costa", "9783333333333"));
        livros.add(new Livro("Redes de Computadores", "Pedro Lima", "9784444444444"));
        livros.add(new Livro("Cibersegurança", "Lucas Mendes", "9785555555555"));
        livros.add(new Livro("HTML e CSS", "Paulo Martins", "9786666666666"));
        livros.add(new Livro("JavaScript Moderno", "Fernanda Alves", "9787777777777"));
        livros.add(new Livro("Python para Iniciantes", "Joana Dias", "9788888888888"));
        livros.add(new Livro("Algoritmos", "Ricardo Melo", "9789999999999"));
        livros.add(new Livro("Estruturas de Dados", "Bruno Rocha", "9781010101010"));
        livros.add(new Livro("Linux Completo", "David Santos", "9781212121212"));
        livros.add(new Livro("Inteligência Artificial", "Marta Silva", "9781313131313"));
        livros.add(new Livro("Machine Learning", "André Costa", "9781414141414"));
        livros.add(new Livro("Sistemas Operativos", "João Pedro", "9781515151515"));
        livros.add(new Livro("Cloud Computing", "Mateus Lima", "9781616161616"));
        livros.add(new Livro("Programação Web", "Patrícia Gomes", "9781717171717"));
        livros.add(new Livro("Engenharia de Software", "Samuel Dias", "9781818181818"));
        livros.add(new Livro("Programação em C", "José Manuel", "9781919191919"));
        livros.add(new Livro("Desenvolvimento Mobile", "Daniel Rocha", "9782020202020"));
        livros.add(new Livro("Git e GitHub", "Helena Martins", "9782121212121"));

        // ==================== ALUNO ====================

        Aluno aluno =
                new Aluno("Simão Panzo");

        int opcao;

        do {

            System.out.println("\n========== BIBLIOTECA ==========");
            System.out.println("1 - Ver todos os livros");
            System.out.println("2 - Emprestar livro");
            System.out.println("3 - Devolver livro");
            System.out.println("4 - Ver livros emprestados");
            System.out.println("5 - Estatísticas");
            System.out.println("6 - Procurar livro");
            System.out.println("0 - Sair");

            System.out.print("\nEscolha: ");
            opcao = entrada.nextInt();

            switch (opcao) {

                // ==================== MOSTRAR LIVROS ====================

                case 1:

                    System.out.println(
                            "\n===== LISTA DE LIVROS ====="
                    );

                    for (int i = 0; i < livros.size(); i++) {

                        System.out.println(
                                "\nCódigo: " + i
                        );

                        System.out.println(
                                livros.get(i).mostrarInfo()
                        );
                    }

                    break;

                // ==================== EMPRESTAR ====================

                case 2:

                    System.out.print(
                            "\nDigite o código do livro: "
                    );

                    int codigoEmprestar =
                            entrada.nextInt();

                    if (codigoEmprestar >= 0 &&
                            codigoEmprestar < livros.size()) {

                        aluno.emprestarLivro(
                                livros.get(codigoEmprestar)
                        );

                    } else {

                        System.out.println(
                                "\nCódigo inválido."
                        );
                    }

                    break;

                // ==================== DEVOLVER ====================

                case 3:

                    System.out.print(
                            "\nDigite o código do livro: "
                    );

                    int codigoDevolver =
                            entrada.nextInt();

                    if (codigoDevolver >= 0 &&
                            codigoDevolver < livros.size()) {

                        aluno.devolverLivro(
                                livros.get(codigoDevolver)
                        );

                    } else {

                        System.out.println(
                                "\nCódigo inválido."
                        );
                    }

                    break;

                // ==================== VER EMPRESTADOS ====================

                case 4:

                    aluno.mostrarEmprestimos();

                    break;

                // ==================== ESTATÍSTICAS ====================

                case 5:

                    int disponiveis = 0;
                    int emprestados = 0;

                    for (Livro livro : livros) {

                        if (livro.disponivel) {

                            disponiveis++;

                        } else {

                            emprestados++;
                        }
                    }

                    System.out.println(
                            "\n===== ESTATÍSTICAS ====="
                    );

                    System.out.println(
                            "Total de livros: "
                                    + livros.size()
                    );

                    System.out.println(
                            "Livros disponíveis: "
                                    + disponiveis
                    );

                    System.out.println(
                            "Livros emprestados: "
                                    + emprestados
                    );

                    break;

                // ==================== PROCURAR LIVRO ====================

                case 6:

                    entrada.nextLine();

                    System.out.print(
                            "\nDigite o nome do livro: "
                    );

                    String procura =
                            entrada.nextLine();

                    boolean encontrado = false;

                    for (Livro livro : livros) {

                        if (livro.titulo.toLowerCase()
                                .contains(procura.toLowerCase())) {

                            System.out.println(
                                    livro.mostrarInfo()
                            );

                            encontrado = true;
                        }
                    }

                    if (!encontrado) {

                        System.out.println(
                                "\nLivro não encontrado."
                        );
                    }

                    break;

                // ==================== SAIR ====================

                case 0:

                    System.out.println(
                            "\nSistema encerrado."
                    );

                    break;

                default:

                    System.out.println(
                            "\nOpção inválida."
                    );
            }

        } while (opcao != 0);

        entrada.close();
    }
}