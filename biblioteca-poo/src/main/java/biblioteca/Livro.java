package biblioteca;

/**
 * Livro do acervo. As regras de estoque ficam aqui dentro (modelo rico):
 * quem quer emprestar ou devolver chama livro.emprestar() / livro.devolver().
 */
public class Livro implements Identificavel<String> {

    private String titulo;
    private String autor;
    private final String isbn;
    private int quantidadeTotal;
    private int quantidadeDisponivel;

    public Livro(String titulo, String autor, String isbn, int quantidade) {
        this.titulo = Validador.exigirTexto(titulo, "Título");
        this.autor = Validador.exigirTexto(autor, "Autor");
        this.isbn = Validador.exigirTexto(isbn, "ISBN");
        Validador.exigirNaoNegativo(quantidade, "Quantidade");
        this.quantidadeTotal = quantidade;
        this.quantidadeDisponivel = quantidade;
    }

    @Override
    public String getId() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = Validador.exigirTexto(titulo, "Título");
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = Validador.exigirTexto(autor, "Autor");
    }

    public String getIsbn() {
        return isbn;
    }

    public int getQuantidadeTotal() {
        return quantidadeTotal;
    }

    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    public boolean estaDisponivel() {
        return quantidadeDisponivel > 0;
    }

    public boolean temExemplaresEmprestados() {
        return quantidadeDisponivel < quantidadeTotal;
    }

    /**
     * Muda a quantidade total de exemplares, sem deixar o estoque inconsistente.
     * Os exemplares que estão emprestados continuam contando.
     */
    public void atualizarQuantidadeTotal(int novaQuantidade) {
        Validador.exigirNaoNegativo(novaQuantidade, "Quantidade");
        int emprestados = quantidadeTotal - quantidadeDisponivel;
        if (novaQuantidade < emprestados) {
            throw new BibliotecaException("A quantidade não pode ser menor que "
                    + emprestados + " (exemplares que estão emprestados).");
        }
        quantidadeTotal = novaQuantidade;
        quantidadeDisponivel = novaQuantidade - emprestados;
    }

    /** Tira um exemplar do estoque. */
    public void emprestar() {
        if (!estaDisponivel()) {
            throw new BibliotecaException("O livro \"" + titulo + "\" não tem exemplares disponíveis.");
        }
        quantidadeDisponivel--;
    }

    /** Devolve um exemplar ao estoque. */
    public void devolver() {
        if (!temExemplaresEmprestados()) {
            throw new BibliotecaException("Todos os exemplares de \"" + titulo + "\" já estão na biblioteca.");
        }
        quantidadeDisponivel++;
    }

    @Override
    public String toString() {
        return "Livro | ISBN: " + isbn
                + " | Título: " + titulo
                + " | Autor: " + autor
                + " | Disponíveis: " + quantidadeDisponivel + " de " + quantidadeTotal;
    }
}
