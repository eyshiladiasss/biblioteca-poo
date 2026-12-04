package biblioteca;

import java.util.ArrayList;
import java.util.List;

/**
 * Gerencia livros, usuários e empréstimos.
 * Guarda tudo em memória, usando repositórios genéricos (ArrayList por baixo).
 * As regras de cada objeto ficam nas próprias classes; aqui só coordenamos.
 */
public class Biblioteca {

    public static final int TIPO_ALUNO = 1;
    public static final int TIPO_PROFESSOR = 2;
    public static final int TIPO_COMUNIDADE = 3;

    private final Repositorio<Livro, String> livros = new RepositorioEmMemoria<>();
    private final Repositorio<Usuario, String> usuarios = new RepositorioEmMemoria<>();
    private final Repositorio<Emprestimo, Integer> emprestimos = new RepositorioEmMemoria<>();
    private int proximoCodigo = 1;

    // ---------------------------------------------------------- LIVROS

    public Livro cadastrarLivro(String titulo, String autor, String isbn, int quantidade) {
        Livro livro = new Livro(titulo, autor, isbn, quantidade); // valida os campos
        if (livros.existe(livro.getIsbn())) {
            throw new BibliotecaException("Já existe um livro cadastrado com o ISBN " + livro.getIsbn() + ".");
        }
        livros.adicionar(livro);
        return livro;
    }

    public List<Livro> listarLivros() {
        return livros.listarTodos();
    }

    /** Busca pelo ISBN exato ou por parte do título (sem diferenciar maiúsculas). */
    public List<Livro> buscarLivros(String termo) {
        String busca = Validador.exigirTexto(termo, "O termo de busca").toLowerCase();
        List<Livro> encontrados = new ArrayList<>();
        for (Livro livro : livros.listarTodos()) {
            boolean mesmoIsbn = livro.getIsbn().equalsIgnoreCase(busca);
            boolean tituloContem = livro.getTitulo().toLowerCase().contains(busca);
            if (mesmoIsbn || tituloContem) {
                encontrados.add(livro);
            }
        }
        return encontrados;
    }

    public Livro obterLivro(String isbn) {
        Livro livro = livros.buscarPorId(isbn == null ? "" : isbn.trim());
        if (livro == null) {
            throw new BibliotecaException("Nenhum livro encontrado com o ISBN informado.");
        }
        return livro;
    }

    public Livro atualizarLivro(String isbn, String titulo, String autor, int quantidadeTotal) {
        Livro livro = obterLivro(isbn);
        livro.atualizarQuantidadeTotal(quantidadeTotal); // a regra de estoque fica no Livro
        livro.setTitulo(titulo);
        livro.setAutor(autor);
        return livro;
    }

    public void removerLivro(String isbn) {
        Livro livro = obterLivro(isbn);
        if (livro.temExemplaresEmprestados()) {
            throw new BibliotecaException("Não é possível excluir \"" + livro.getTitulo()
                    + "\": existem exemplares emprestados.");
        }
        livros.remover(livro.getIsbn());
    }

    // -------------------------------------------------------- USUÁRIOS

    public Usuario cadastrarUsuario(String nome, String cpf, int tipo) {
        Usuario usuario = criarUsuario(tipo, nome, cpf); // valida os campos
        if (usuarios.existe(usuario.getCpf())) {
            throw new BibliotecaException("Já existe um usuário cadastrado com o CPF " + usuario.getCpf() + ".");
        }
        usuarios.adicionar(usuario);
        return usuario;
    }

    public List<Usuario> listarUsuarios() {
        return usuarios.listarTodos();
    }

    public Usuario obterUsuario(String cpf) {
        Usuario usuario = usuarios.buscarPorId(cpf == null ? "" : cpf.trim());
        if (usuario == null) {
            throw new BibliotecaException("Usuário não cadastrado (CPF não encontrado).");
        }
        return usuario;
    }

    /** Atualiza só o nome, mantendo o tipo atual. */
    public Usuario atualizarUsuario(String cpf, String novoNome) {
        Usuario usuario = obterUsuario(cpf);
        usuario.setNome(novoNome);
        return usuario;
    }

    /** Atualiza nome e tipo (1 = Aluno, 2 = Professor, 3 = Comunidade). */
    public Usuario atualizarUsuario(String cpf, String novoNome, int novoTipo) {
        Usuario atual = obterUsuario(cpf);
        Usuario novo = criarUsuario(novoTipo, novoNome, atual.getCpf());
        if (novo.getTipo().equals(atual.getTipo())) {
            atual.setNome(novoNome);
            return atual;
        }
        if (contarEmprestimosAbertos(atual.getCpf()) > 0) {
            throw new BibliotecaException("Não é possível mudar o tipo de " + atual.getNome()
                    + ": o usuário tem empréstimos em aberto.");
        }
        usuarios.substituir(novo); // polimorfismo: troca por outro tipo de Usuario
        return novo;
    }

    public void removerUsuario(String cpf) {
        Usuario usuario = obterUsuario(cpf);
        if (contarEmprestimosAbertos(usuario.getCpf()) > 0) {
            throw new BibliotecaException("Não é possível excluir " + usuario.getNome()
                    + ": o usuário tem empréstimos em aberto.");
        }
        usuarios.remover(usuario.getCpf());
    }

    /** Devolve um Aluno, Professor ou Comunidade, mas o resto do sistema só vê Usuario. */
    private Usuario criarUsuario(int tipo, String nome, String cpf) {
        if (tipo == TIPO_ALUNO) {
            return new Aluno(nome, cpf);
        } else if (tipo == TIPO_PROFESSOR) {
            return new Professor(nome, cpf);
        } else if (tipo == TIPO_COMUNIDADE) {
            return new Comunidade(nome, cpf);
        }
        throw new BibliotecaException("Tipo de usuário inválido. Escolha 1 (Aluno), 2 (Professor) ou 3 (Comunidade).");
    }

    // ----------------------------------------------------- EMPRÉSTIMOS

    public Emprestimo registrarEmprestimo(String cpf, String isbn) {
        Usuario usuario = obterUsuario(cpf); // não deixa emprestar para quem não é cadastrado
        Livro livro = obterLivro(isbn);
        usuario.verificarLimite(contarEmprestimosAbertos(usuario.getCpf()));
        Emprestimo emprestimo = new Emprestimo(proximoCodigo, livro, usuario); // falha se não houver exemplar
        emprestimos.adicionar(emprestimo);
        proximoCodigo++;
        return emprestimo;
    }

    public List<Emprestimo> listarEmprestimos() {
        return emprestimos.listarTodos();
    }

    public Emprestimo obterEmprestimo(int codigo) {
        Emprestimo emprestimo = emprestimos.buscarPorId(codigo);
        if (emprestimo == null) {
            throw new BibliotecaException("Nenhum empréstimo encontrado com o código " + codigo + ".");
        }
        return emprestimo;
    }

    public Emprestimo atualizarSituacaoEmprestimo(int codigo, SituacaoEmprestimo novaSituacao) {
        Emprestimo emprestimo = obterEmprestimo(codigo);
        emprestimo.atualizarSituacao(novaSituacao);
        return emprestimo;
    }

    public Emprestimo registrarDevolucao(int codigo) {
        Emprestimo emprestimo = obterEmprestimo(codigo);
        emprestimo.devolver();
        return emprestimo;
    }

    private int contarEmprestimosAbertos(String cpf) {
        int total = 0;
        for (Emprestimo emprestimo : emprestimos.listarTodos()) {
            if (emprestimo.estaAberto() && emprestimo.getUsuario().getCpf().equals(cpf)) {
                total++;
            }
        }
        return total;
    }
}
