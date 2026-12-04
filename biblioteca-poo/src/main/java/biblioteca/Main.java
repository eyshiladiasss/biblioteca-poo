package biblioteca;

import java.util.List;
import java.util.Scanner;

/**
 * Inicia o sistema e mostra os menus no terminal.
 * Aqui só tem entrada e saída de dados: as regras ficam em Biblioteca e nos objetos.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Biblioteca biblioteca = new Biblioteca();

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println();
            System.out.println("===== SISTEMA DE GESTÃO DE BIBLIOTECA =====");
            System.out.println("1 - Gerenciar livros");
            System.out.println("2 - Gerenciar usuários");
            System.out.println("3 - Gerenciar empréstimos");
            System.out.println("4 - Registrar devolução");
            System.out.println("0 - Sair");
            opcao = lerOpcao();

            if (opcao == 1) {
                menuLivros();
            } else if (opcao == 2) {
                menuUsuarios();
            } else if (opcao == 3) {
                menuEmprestimos();
            } else if (opcao == 4) {
                registrarDevolucao();
            } else if (opcao == 0) {
                System.out.println("Sistema encerrado. Até logo!");
            } else {
                System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    // ------------------------------------------------------ MENU LIVROS

    private static void menuLivros() {
        int opcao;
        do {
            System.out.println();
            System.out.println("--- LIVROS ---");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Buscar livro (título ou ISBN)");
            System.out.println("4 - Atualizar livro");
            System.out.println("5 - Remover livro");
            System.out.println("0 - Voltar");
            opcao = lerOpcao();

            try {
                if (opcao == 1) {
                    cadastrarLivro();
                } else if (opcao == 2) {
                    listarLivros();
                } else if (opcao == 3) {
                    buscarLivros();
                } else if (opcao == 4) {
                    atualizarLivro();
                } else if (opcao == 5) {
                    removerLivro();
                } else if (opcao != 0) {
                    System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (BibliotecaException e) {
                System.out.println("Não foi possível concluir: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    private static void cadastrarLivro() {
        String titulo = lerTexto("Título: ");
        String autor = lerTexto("Autor: ");
        String isbn = lerTexto("ISBN: ");
        int quantidade = lerInteiro("Quantidade disponível: ");
        Livro livro = biblioteca.cadastrarLivro(titulo, autor, isbn, quantidade);
        System.out.println("Livro cadastrado com sucesso!");
        System.out.println(livro);
    }

    private static void listarLivros() {
        List<Livro> livros = biblioteca.listarLivros();
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }
        for (Livro livro : livros) {
            System.out.println(livro);
        }
    }

    private static void buscarLivros() {
        String termo = lerTexto("Digite o título (ou parte dele) ou o ISBN: ");
        List<Livro> encontrados = biblioteca.buscarLivros(termo);
        if (encontrados.isEmpty()) {
            System.out.println("Nenhum livro encontrado.");
            return;
        }
        for (Livro livro : encontrados) {
            System.out.println(livro);
        }
    }

    private static void atualizarLivro() {
        String isbn = lerTexto("ISBN do livro que será atualizado: ");
        Livro livro = biblioteca.obterLivro(isbn);
        System.out.println("Livro atual: " + livro);
        System.out.println("(Aperte Enter para manter o valor atual)");

        String titulo = lerTexto("Novo título [" + livro.getTitulo() + "]: ");
        if (titulo.isEmpty()) {
            titulo = livro.getTitulo();
        }
        String autor = lerTexto("Novo autor [" + livro.getAutor() + "]: ");
        if (autor.isEmpty()) {
            autor = livro.getAutor();
        }
        String textoQuantidade = lerTexto("Nova quantidade total de exemplares [" + livro.getQuantidadeTotal() + "]: ");
        int quantidade = livro.getQuantidadeTotal();
        if (!textoQuantidade.isEmpty()) {
            quantidade = converterParaInteiro(textoQuantidade);
        }

        Livro atualizado = biblioteca.atualizarLivro(isbn, titulo, autor, quantidade);
        System.out.println("Livro atualizado com sucesso!");
        System.out.println(atualizado);
    }

    private static void removerLivro() {
        String isbn = lerTexto("ISBN do livro que será removido: ");
        biblioteca.removerLivro(isbn);
        System.out.println("Livro removido com sucesso!");
    }

    // ---------------------------------------------------- MENU USUÁRIOS

    private static void menuUsuarios() {
        int opcao;
        do {
            System.out.println();
            System.out.println("--- USUÁRIOS ---");
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Listar usuários");
            System.out.println("3 - Buscar usuário pelo CPF");
            System.out.println("4 - Atualizar usuário");
            System.out.println("5 - Remover usuário");
            System.out.println("0 - Voltar");
            opcao = lerOpcao();

            try {
                if (opcao == 1) {
                    cadastrarUsuario();
                } else if (opcao == 2) {
                    listarUsuarios();
                } else if (opcao == 3) {
                    buscarUsuario();
                } else if (opcao == 4) {
                    atualizarUsuario();
                } else if (opcao == 5) {
                    removerUsuario();
                } else if (opcao != 0) {
                    System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (BibliotecaException e) {
                System.out.println("Não foi possível concluir: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    private static void mostrarTiposDeUsuario() {
        System.out.println("Tipo de usuário:");
        System.out.println("  1 - Aluno");
        System.out.println("  2 - Professor");
        System.out.println("  3 - Comunidade");
    }

    private static void cadastrarUsuario() {
        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF: ");
        mostrarTiposDeUsuario();
        int tipo = lerInteiro("Escolha o tipo: ");
        Usuario usuario = biblioteca.cadastrarUsuario(nome, cpf, tipo);
        System.out.println("Usuário cadastrado com sucesso!");
        System.out.println(usuario);
    }

    private static void listarUsuarios() {
        List<Usuario> usuarios = biblioteca.listarUsuarios();
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }
        for (Usuario usuario : usuarios) {
            System.out.println(usuario);
        }
    }

    private static void buscarUsuario() {
        String cpf = lerTexto("CPF do usuário: ");
        System.out.println(biblioteca.obterUsuario(cpf));
    }

    private static void atualizarUsuario() {
        String cpf = lerTexto("CPF do usuário que será atualizado: ");
        Usuario usuario = biblioteca.obterUsuario(cpf);
        System.out.println("Usuário atual: " + usuario);
        System.out.println("(Aperte Enter para manter o valor atual)");

        String nome = lerTexto("Novo nome [" + usuario.getNome() + "]: ");
        if (nome.isEmpty()) {
            nome = usuario.getNome();
        }
        mostrarTiposDeUsuario();
        String textoTipo = lerTexto("Novo tipo [" + usuario.getTipo() + "]: ");
        Usuario atualizado;
        if (textoTipo.isEmpty()) {
            atualizado = biblioteca.atualizarUsuario(cpf, nome); // mantém o tipo
        } else {
            atualizado = biblioteca.atualizarUsuario(cpf, nome, converterParaInteiro(textoTipo));
        }
        System.out.println("Usuário atualizado com sucesso!");
        System.out.println(atualizado);
    }

    private static void removerUsuario() {
        String cpf = lerTexto("CPF do usuário que será removido: ");
        biblioteca.removerUsuario(cpf);
        System.out.println("Usuário removido com sucesso!");
    }

    // -------------------------------------------------- MENU EMPRÉSTIMOS

    private static void menuEmprestimos() {
        int opcao;
        do {
            System.out.println();
            System.out.println("--- EMPRÉSTIMOS ---");
            System.out.println("1 - Registrar empréstimo");
            System.out.println("2 - Listar empréstimos");
            System.out.println("3 - Buscar empréstimo pelo código");
            System.out.println("4 - Atualizar situação do empréstimo");
            System.out.println("0 - Voltar");
            opcao = lerOpcao();

            try {
                if (opcao == 1) {
                    registrarEmprestimo();
                } else if (opcao == 2) {
                    listarEmprestimos();
                } else if (opcao == 3) {
                    buscarEmprestimo();
                } else if (opcao == 4) {
                    atualizarSituacao();
                } else if (opcao != 0) {
                    System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (BibliotecaException e) {
                System.out.println("Não foi possível concluir: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    private static void registrarEmprestimo() {
        String cpf = lerTexto("CPF do usuário: ");
        String isbn = lerTexto("ISBN do livro: ");
        Emprestimo emprestimo = biblioteca.registrarEmprestimo(cpf, isbn);
        System.out.println("Empréstimo registrado com sucesso!");
        System.out.println(emprestimo);
    }

    private static void listarEmprestimos() {
        List<Emprestimo> emprestimos = biblioteca.listarEmprestimos();
        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum empréstimo registrado.");
            return;
        }
        for (Emprestimo emprestimo : emprestimos) {
            System.out.println(emprestimo);
        }
    }

    private static void buscarEmprestimo() {
        int codigo = lerInteiro("Código do empréstimo: ");
        System.out.println(biblioteca.obterEmprestimo(codigo));
    }

    private static void atualizarSituacao() {
        int codigo = lerInteiro("Código do empréstimo: ");
        Emprestimo emprestimo = biblioteca.obterEmprestimo(codigo);
        System.out.println("Empréstimo atual: " + emprestimo);
        System.out.println("Nova situação:");
        System.out.println("  1 - Ativo");
        System.out.println("  2 - Atrasado");
        System.out.println("  3 - Devolvido");
        int escolha = lerInteiro("Escolha: ");

        SituacaoEmprestimo nova;
        if (escolha == 1) {
            nova = SituacaoEmprestimo.ATIVO;
        } else if (escolha == 2) {
            nova = SituacaoEmprestimo.ATRASADO;
        } else if (escolha == 3) {
            nova = SituacaoEmprestimo.DEVOLVIDO;
        } else {
            throw new BibliotecaException("Situação inválida. Escolha 1, 2 ou 3.");
        }

        Emprestimo atualizado = biblioteca.atualizarSituacaoEmprestimo(codigo, nova);
        System.out.println("Situação atualizada com sucesso!");
        System.out.println(atualizado);
    }

    // ------------------------------------------------------- DEVOLUÇÃO

    private static void registrarDevolucao() {
        try {
            int codigo = lerInteiro("Código do empréstimo a devolver: ");
            Emprestimo emprestimo = biblioteca.registrarDevolucao(codigo);
            System.out.println("Devolução registrada com sucesso! O livro voltou a ficar disponível.");
            System.out.println(emprestimo);
        } catch (BibliotecaException e) {
            System.out.println("Não foi possível concluir: " + e.getMessage());
        }
    }

    // ------------------------------------------------ LEITURA DE DADOS

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.out.println("Entrada encerrada. Sistema finalizado.");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }

    private static int converterParaInteiro(String texto) {
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new BibliotecaException("Digite um número inteiro válido.");
        }
    }

    private static int lerInteiro(String mensagem) {
        return converterParaInteiro(lerTexto(mensagem));
    }

    /** Lê a opção de um menu. Se não for número, devolve -1 (opção inválida). */
    private static int lerOpcao() {
        String texto = lerTexto("Escolha uma opção: ");
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
