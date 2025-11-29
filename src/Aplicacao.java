// Aplicacao.java
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Aplicacao {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println(
                    "=========================\n" +
                            "BIBLIOTECA - MENU\n" +
                            "1 - Cadastrar livro\n" +
                            "2 - Cadastrar usuário\n" +
                            "3 - Emprestar livro\n" +
                            "4 - Devolver livro\n" +
                            "5 - Listar livros\n" +
                            "6 - Listar usuários\n" +
                            "0 - Sair\n" +
                            "Digite a opção:"
            );

            int escolha;
            try {
                String linha = scanner.nextLine();
                escolha = Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número correspondente à opção.");
                continue;
            }

            switch (escolha) {
                case 1:
                    System.out.println("Cadastrar livro - informe o título:");
                    String titulo = scanner.nextLine().trim();
                    System.out.println("Informe o autor:");
                    String autor = scanner.nextLine().trim();
                    System.out.println("Informe a data de publicação (YYYY-MM-DD):");
                    try {
                        String dataStr = scanner.nextLine().trim();
                        LocalDate data = LocalDate.parse(dataStr);
                        Livro novo = new Livro(titulo, data, autor, true);
                        biblioteca.cadastrarLivro(novo);
                        System.out.println("Livro cadastrado com sucesso.");
                    } catch (DateTimeParseException e) {
                        System.out.println("Data inválida. Use o formato YYYY-MM-DD. Operação cancelada.");
                    }
                    break;

                case 2:
                    System.out.println("Cadastrar usuário - informe o nome:");
                    String nome = scanner.nextLine().trim();
                    if (nome.isEmpty()) {
                        System.out.println("Nome inválido. Operação cancelada.");
                    } else {
                        Usuario usuario = new Usuario(nome);
                        biblioteca.cadastrarUsuario(usuario);
                        System.out.println("Usuário cadastrado com sucesso.");
                    }
                    break;

                case 3:
                    List<Usuario> usuarios = biblioteca.getUsuarios();
                    List<Livro> livros = biblioteca.getLivros();
                    if (usuarios.isEmpty()) {
                        System.out.println("Não há usuários cadastrados.");
                        break;
                    }
                    if (livros.isEmpty()) {
                        System.out.println("Não há livros cadastrados.");
                        break;
                    }
                    System.out.println("Selecione o índice do usuário:");
                    for (int i = 0; i < usuarios.size(); i++) {
                        System.out.println(i + " - " + usuarios.get(i).getNome());
                    }
                    try {
                        int idxUsuario = Integer.parseInt(scanner.nextLine());
                        Usuario usu = usuarios.get(idxUsuario);

                        System.out.println("Selecione o índice do livro:");
                        for (int i = 0; i < livros.size(); i++) {
                            System.out.println(i + " - " + livros.get(i).toString());
                        }
                        int idxLivro = Integer.parseInt(scanner.nextLine());
                        Livro liv = livros.get(idxLivro);

                        try {
                            biblioteca.emprestarLivro(usu, liv);
                            System.out.println("Empréstimo realizado com sucesso.");
                        } catch (LivroIndisponivelException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida. Digite um número.");
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("Índice inválido. Operação cancelada.");
                    }
                    break;

                case 4:
                    List<Usuario> usuarios2 = biblioteca.getUsuarios();
                    if (usuarios2.isEmpty()) {
                        System.out.println("Não há usuários cadastrados.");
                        break;
                    }
                    System.out.println("Selecione o índice do usuário para devolução:");
                    for (int i = 0; i < usuarios2.size(); i++) {
                        System.out.println(i + " - " + usuarios2.get(i).toString());
                    }
                    try {
                        int idxUsuDev = Integer.parseInt(scanner.nextLine());
                        Usuario usuarioDev = usuarios2.get(idxUsuDev);
                        if (usuarioDev.getEmprestado() == null) {
                            System.out.println("Este usuário não possui livro emprestado.");
                        } else {
                            biblioteca.devolverLivro(usuarioDev);
                            System.out.println("Livro devolvido com sucesso.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida. Digite um número.");
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("Índice inválido. Operação cancelada.");
                    }
                    break;

                case 5:
                    List<Livro> listaLivros = biblioteca.getLivros();
                    if (listaLivros.isEmpty()) {
                        System.out.println("Nenhum livro cadastrado.");
                    } else {
                        System.out.println("Lista de livros:");
                        for (int i = 0; i < listaLivros.size(); i++) {
                            System.out.println(i + " - " + listaLivros.get(i).toString());
                        }
                    }
                    break;

                case 6:
                    List<Usuario> listaUsuarios = biblioteca.getUsuarios();
                    if (listaUsuarios.isEmpty()) {
                        System.out.println("Nenhum usuário cadastrado.");
                    } else {
                        System.out.println("Lista de usuários:");
                        for (int i = 0; i < listaUsuarios.size(); i++) {
                            System.out.println(i + " - " + listaUsuarios.get(i).toString());
                        }
                    }
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
            }
        }
    }
}
