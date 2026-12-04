package biblioteca;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Empréstimo de um Livro para um Usuario (associação).
 * As regras de emprestar e devolver ficam aqui dentro (modelo rico).
 */
public class Emprestimo implements Identificavel<Integer> {

    private final int codigo;
    private final Livro livro;
    private final Usuario usuario;
    private final LocalDate dataEmprestimo;
    private final LocalDate dataPrevista;
    private LocalDate dataDevolucao;
    private SituacaoEmprestimo situacao;

    /**
     * Ao criar o empréstimo, um exemplar sai do estoque do livro.
     * Se o livro não tiver exemplares, o empréstimo não é criado.
     */
    public Emprestimo(int codigo, Livro livro, Usuario usuario) {
        if (livro == null) {
            throw new BibliotecaException("O empréstimo precisa de um livro.");
        }
        if (usuario == null) {
            throw new BibliotecaException("O empréstimo precisa de um usuário.");
        }
        livro.emprestar();
        this.codigo = codigo;
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = LocalDate.now();
        this.dataPrevista = dataEmprestimo.plusDays(usuario.getPrazoDias());
        this.situacao = SituacaoEmprestimo.ATIVO;
    }

    @Override
    public Integer getId() {
        return codigo;
    }

    public int getCodigo() {
        return codigo;
    }

    public Livro getLivro() {
        return livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public SituacaoEmprestimo getSituacao() {
        return situacao;
    }

    public boolean estaAberto() {
        return situacao != SituacaoEmprestimo.DEVOLVIDO;
    }

    /** Registra a devolução e devolve o exemplar ao estoque do livro. */
    public void devolver() {
        if (situacao == SituacaoEmprestimo.DEVOLVIDO) {
            throw new BibliotecaException("O empréstimo " + codigo + " já foi devolvido.");
        }
        livro.devolver();
        dataDevolucao = LocalDate.now();
        situacao = SituacaoEmprestimo.DEVOLVIDO;
    }

    /** Muda a situação (Ativo, Atrasado ou Devolvido). */
    public void atualizarSituacao(SituacaoEmprestimo novaSituacao) {
        if (situacao == SituacaoEmprestimo.DEVOLVIDO) {
            throw new BibliotecaException("O empréstimo " + codigo
                    + " já foi devolvido e não pode mais ser alterado.");
        }
        if (novaSituacao == SituacaoEmprestimo.DEVOLVIDO) {
            devolver(); // devolver também atualiza o estoque
        } else if (novaSituacao == situacao) {
            throw new BibliotecaException("O empréstimo já está com a situação " + situacao.getDescricao() + ".");
        } else {
            situacao = novaSituacao;
        }
    }

    private String formatar(LocalDate data) {
        return data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    @Override
    public String toString() {
        String texto = "Empréstimo " + codigo
                + " | Livro: " + livro.getTitulo()
                + " | Usuário: " + usuario.getNome() + " (" + usuario.getTipo() + ")"
                + " | Saída: " + formatar(dataEmprestimo)
                + " | Previsto: " + formatar(dataPrevista)
                + " | Situação: " + situacao.getDescricao();
        if (dataDevolucao != null) {
            texto += " | Devolvido em: " + formatar(dataDevolucao);
        }
        return texto;
    }
}
