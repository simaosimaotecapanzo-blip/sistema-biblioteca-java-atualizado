import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

public class BibliotecaApp {

    // ==================== LIVRO ====================
    static class Livro {

        String titulo;
        String autor;
        String isbn;

        boolean disponivel = true;

        String alunoEmprestimo;
        LocalDate dataEmprestimo;
        LocalDate dataDevolucao;

        static final int DIAS_EMPRESTIMO = 7;

        Livro(String titulo, String autor, String isbn) {
            this.titulo = titulo;
            this.autor = autor;
            this.isbn = isbn;
        }

        void emprestar(String aluno) {

            disponivel = false;
            alunoEmprestimo = aluno;

            dataEmprestimo = LocalDate.now();
            dataDevolucao = dataEmprestimo.plusDays(DIAS_EMPRESTIMO);
        }

        void devolver() {

            disponivel = true;
            alunoEmprestimo = null;
            dataEmprestimo = null;
            dataDevolucao = null;
        }

        boolean atrasado() {
            return dataDevolucao != null && LocalDate.now().isAfter(dataDevolucao);
        }

        String info() {

            return "\nTítulo: " + titulo +
                    "\nAutor: " + autor +
                    "\nISBN: " + isbn +
                    "\nDisponível: " + (disponivel ? "Sim" : "Não") +
                    "\nAluno: " + (alunoEmprestimo == null ? "-" : alunoEmprestimo) +
                    "\nEmpréstimo: " + (dataEmprestimo == null ? "-" : dataEmprestimo) +
                    "\nDevolução: " + (dataDevolucao == null ? "-" : dataDevolucao) +
                    "\nStatus: " + (atrasado() ? "ATRASADO" : "OK");
        }
    }

    // ==================== ALUNO ====================
    static class Aluno {

        String nome;
        String bi;

        ArrayList<Livro> livros = new ArrayList<>();

        Aluno(String nome, String bi) {
            this.nome = nome;
            this.bi = bi;
        }

        void adicionarLivro(Livro l) {
            livros.add(l);
        }

        void devolverLivro(Livro l) {
            if (livros.contains(l)) {
                l.devolver();
                livros.remove(l);
                System.out.println(" Livro devolvido com sucesso!");
            } else {
                System.out.println("Este livro não pertence ao aluno.");
            }
        }

        void mostrarLivros() {

            System.out.println("\n===== LIVROS DE " + nome + " =====");

            if (livros.isEmpty()) {
                System.out.println("Nenhum livro emprestado.");
                return;
            }

            for (Livro l : livros) {
                System.out.println("- " + l.titulo);
            }
        }
    }

    // ==================== PROCURAR ALUNO ====================
    static Aluno encontrarAluno(ArrayList<Aluno> alunos, String nome, String bi) {

        for (Aluno a : alunos) {
            if (a.nome.equalsIgnoreCase(nome) && a.bi.equals(bi)) {
                return a;
            }
        }

        return null;
    }

    // ==================== MAIN ====================
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Livro> livros = new ArrayList<>();
        ArrayList<Aluno> alunos = new ArrayList<>();

        // ===== LIVROS =====
        livros.add(new Livro("Java Básico", "Ana Silva", "111"));
        livros.add(new Livro("POO em Java", "Carlos Souza", "222"));
        livros.add(new Livro("Redes de Computadores", "Pedro Lima", "333"));
        livros.add(new Livro("Cibersegurança", "Lucas Mendes", "444"));
        livros.add(new Livro("Banco de Dados", "Maria Costa", "555"));

        int op;

        do {

            System.out.println("\n========== BIBLIOTECA ==========");
            System.out.println("1 - Ver livros");
            System.out.println("2 - Cadastrar aluno");
            System.out.println("3 - Emprestar livro");
            System.out.println("4 - Devolver livro");
            System.out.println("5 - Ver alunos");
            System.out.println("6 - Procurar livro");
            System.out.println("7 - Estatísticas");
            System.out.println("0 - Sair");

            System.out.print("Escolha: ");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {

                // ===== LIVROS =====
                case 1:
                    for (int i = 0; i < livros.size(); i++) {
                        System.out.println("\nCódigo: " + i);
                        System.out.println(livros.get(i).info());
                    }
                    break;

                // ===== CADASTRAR ALUNO =====
                case 2:

                    System.out.print("Nome do aluno: ");
                    String nome = sc.nextLine();

                    System.out.print("BI do aluno: ");
                    String bi = sc.nextLine();

                    alunos.add(new Aluno(nome, bi));

                    System.out.println("Aluno cadastrado com sucesso!");
                    break;

                // ===== EMPRESTAR =====
                case 3:

                    System.out.print("Código do livro: ");
                    int c = sc.nextInt();
                    sc.nextLine();

                    if (c < 0 || c >= livros.size()) {
                        System.out.println(" Código inválido!");
                        break;
                    }

                    System.out.print("Nome do aluno: ");
                    String nAluno = sc.nextLine();

                    System.out.print("BI do aluno: ");
                    String biAluno = sc.nextLine();

                    Aluno aluno = encontrarAluno(alunos, nAluno, biAluno);

                    if (aluno == null) {
                        System.out.println("Aluno não encontrado!");
                        break;
                    }

                    Livro l = livros.get(c);

                    if (l.disponivel) {

                        l.emprestar(aluno.nome);
                        aluno.adicionarLivro(l);

                        System.out.println("✔ Empréstimo realizado!");
                        System.out.println(" Devolução prevista: " + l.dataDevolucao);

                    } else {
                        System.out.println("Livro indisponível!");
                    }

                    break;

                // ===== DEVOLVER =====
                case 4:

                    System.out.print("Código do livro: ");
                    int cd = sc.nextInt();

                    if (cd >= 0 && cd < livros.size()) {

                        Livro livro = livros.get(cd);

                        for (Aluno a : alunos) {
                            a.devolverLivro(livro);
                        }

                    } else {
                        System.out.println("Código inválido!");
                    }

                    break;

                // ===== VER ALUNOS =====
                case 5:

                    for (Aluno a : alunos) {
                        System.out.println("\nAluno: " + a.nome + " | BI: " + a.bi);
                        a.mostrarLivros();
                    }

                    break;

                // ===== PROCURAR LIVRO =====
                case 6:

                    System.out.print("Nome do livro: ");
                    String p = sc.nextLine();

                    boolean found = false;

                    for (Livro lv : livros) {
                        if (lv.titulo.toLowerCase().contains(p.toLowerCase())) {
                            System.out.println(lv.info());
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Livro não encontrado!");
                    }

                    break;

                // ===== ESTATÍSTICAS =====
                case 7:

                    int disp = 0, emp = 0;

                    for (Livro lv : livros) {
                        if (lv.disponivel) disp++;
                        else emp++;
                    }

                    System.out.println("\n===== ESTATÍSTICAS =====");
                    System.out.println("Total livros: " + livros.size());
                    System.out.println("Disponíveis: " + disp);
                    System.out.println("Emprestados: " + emp);

                    break;

                case 0:
                    System.out.println("Sistema encerrado...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (op != 0);

        sc.close();
    }
}
