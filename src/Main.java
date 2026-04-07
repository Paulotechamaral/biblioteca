import exception.LivroIndisponivelException;
import model.Emprestimo;
import model.Livro;
import model.Usuario;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        biblioteca.getLivros().addAll(ArquivoUtil.carregar("livros.dat"));
        biblioteca.getUsuarios().addAll(ArquivoUtil.carregar("usuarios.dat"));

        int opcao;

        do {
            System.out.println("Menu Principal");
            System.out.println("1 - Livros");
            System.out.println("2 - Usuarios");
            System.out.println("3 - Emprestimos");
            System.out.println("0 - Sair");
            System.out.println("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    menuLivros(scanner, biblioteca);
                    break;

                case 2:
                    menuUsuarios(scanner, biblioteca);
                    break;

                case 3:
                    menuEmprestimos(scanner, biblioteca);
                    break;

                case 0:
                    System.out.println("Saindo");
                    ArquivoUtil.salvar("livros.dat", biblioteca.getLivros());
                    ArquivoUtil.salvar("usuarios.dat", biblioteca.getUsuarios());
                    break;
                default:
                    System.out.println("opção invalida");
            }
        } while (opcao != 0);
    }

    public static void menuLivros(Scanner scanner, Biblioteca biblioteca) {
        int opcao;

        do {
            System.out.println("Menu Livros");
            System.out.println("1 - Cadastrar Livro");
            System.out.println("2 - Listar Livros");
            System.out.println("3 - Buscar Livro");
            System.out.println("0 - voltar");
            System.out.println("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    biblioteca.getLivros().add(cadastrarLivro(scanner));
                    break;

                case 2:
                    biblioteca.getLivros().forEach(System.out::println);
                    break;

                case 3:
                    buscarLivro(scanner, biblioteca);
                    break;
            }
        } while (opcao != 0);

    }

    public static void menuUsuarios(Scanner scanner, Biblioteca biblioteca) {
        int opcao;

        do {
            System.out.println("Menu Usuarios");
            System.out.println("1 - Cadastrar Usuario");
            System.out.println("2 - Listar Usuarios");
            System.out.println("3 - Buscar Usuario");
            System.out.println("0 - voltar");
            System.out.println("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    biblioteca.getUsuarios().add(cadastrarUsuario(scanner));
                    break;

                case 2:
                    biblioteca.getUsuarios().forEach(System.out::println);
                    break;

                    case 3:
                    buscarUsuario(scanner, biblioteca);
                    break;
            }
        } while (opcao != 0);


    }

    public static void menuEmprestimos(Scanner scanner, Biblioteca biblioteca) {
        int opcao;

        do {
            System.out.println("Menu Emprestimos");
            System.out.println("1 - Realizar Emprestimo");
            System.out.println("2 - Devolver livro");
            System.out.println("0 - voltar");
            System.out.println("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    realizarEmprestimo(scanner, biblioteca);
                    break;

                case 2:
                    devolverLivro(scanner, biblioteca);
                    break;
            }
        } while (opcao != 0);
    }

    public static Livro cadastrarLivro(Scanner scanner) {
        System.out.println("Titulo: ");
        String titulo = scanner.nextLine();

        System.out.println("Autor: ");
        String autor = scanner.nextLine();

        System.out.print("Ano: ");
        int ano = scanner.nextInt();
        scanner.nextLine();

        return new Livro(titulo, autor, ano);
    }

    public static void buscarLivro(Scanner scanner, Biblioteca biblioteca) {

        System.out.println("Digite o titulo do livro: ");
        String busca = scanner.nextLine();

        var encontrados = biblioteca.getLivros().stream()
                .filter(l -> l.getTitulo().toLowerCase().contains(busca.toLowerCase()))
                .toList();
        if (encontrados.isEmpty()) {
            System.out.println("Nenhum livro encontrado.");
        }else {
            encontrados.forEach(System.out::println);
        }
    }

    public static Usuario cadastrarUsuario(Scanner scanner) {
        System.out.println("Nome: ");
        String nome = scanner.nextLine();
        System.out.println("Email: ");
        String email = scanner.nextLine();

        return new Usuario(nome, email);
    }

    public static void buscarUsuario(Scanner scanner, Biblioteca biblioteca) {

        System.out.println("Digite o email ou nome: ");
        String busca = scanner.nextLine();

        var encontrados = biblioteca.getUsuarios().stream()
                .filter(u -> u.getNome().toLowerCase().contains(busca.toLowerCase())
                        || u.getEmail().toLowerCase().contains(busca.toLowerCase()))
                .toList();
        if (encontrados.isEmpty()) {
            System.out.println("Nenhum usuario encontrado.");
        }else {
            encontrados.forEach(System.out::println);
        }
    }


    public static void realizarEmprestimo(Scanner scanner, Biblioteca biblioteca) {

        try{
            System.out.println("Digite o titulo do livro: ");
            String titulo = scanner.nextLine();

            var livroOpt = biblioteca.getLivros().stream()
                    .filter(l -> l.getTitulo().equalsIgnoreCase(titulo))
                    .findFirst();

            if (livroOpt.isEmpty()) {
            System.out.println("Livro não encontrado.");
            return;
            }

            System.out.println("Digite o email do usuario: ");
            String email = scanner.nextLine();

            var usuarioOpt = biblioteca.getUsuarios().stream()
                    .filter(u -> u.getEmail().equalsIgnoreCase(email))
                    .findFirst();

            if (usuarioOpt.isEmpty()) {
                System.out.println("Usuario não encontrado.");
                return;
            }

            Emprestimo emprestimo = Emprestimo.realizarEmprestimo(
                    livroOpt.get(),
                    usuarioOpt.get()
            );

            biblioteca.getEmprestimos().add(emprestimo);

            System.out.println("Emprestimo realizado com sucesso.");
        }catch (LivroIndisponivelException e){
            System.out.println(e.getMessage());
        }

    }

    public static void devolverLivro(Scanner scanner, Biblioteca biblioteca) {

        System.out.println("Digite o email do usuario: ");
        String email = scanner.nextLine();

        var usuarioOpt = biblioteca.getUsuarios().stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .findFirst();

        if (usuarioOpt.isEmpty()) {
            System.out.println("Usuario não encontrado.");
            return;
        }
        Usuario usuario =  usuarioOpt.get();

        var emprestimosUsuario = biblioteca.getEmprestimos().stream()
                .filter(e -> e.getUsuario().getEmail().equalsIgnoreCase(email))
                .toList();

        if (emprestimosUsuario.isEmpty()) {
            System.out.println("Emprestimo não encontrado.");
            return;
        }

        System.out.println("\nLivros emprestados: ");
        for (int i = 0; i < emprestimosUsuario.size(); i++) {
            System.out.println((i + 1) + " - " + emprestimosUsuario.get(i).getLivro().getTitulo());
        }

        System.out.println("Escolha o numero do livro para devolver: ");
        int escolha = scanner.nextInt();
        scanner.nextLine();

        if (escolha < 1 || escolha > emprestimosUsuario.size()){
            System.out.println("Opção invalida!");
            return;
        }

        Emprestimo emprestimo = emprestimosUsuario.get(escolha - 1);

        emprestimo.getLivro().setDisponivel(true);
        biblioteca.getEmprestimos().remove(emprestimo);

        System.out.println("Livro devolvido com sucesso.");
    }
}

