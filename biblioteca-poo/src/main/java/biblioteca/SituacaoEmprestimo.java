package biblioteca;

/**
 * Situações possíveis de um empréstimo.
 */
public enum SituacaoEmprestimo {
    ATIVO("Ativo"),
    ATRASADO("Atrasado"),
    DEVOLVIDO("Devolvido");

    private final String descricao;

    SituacaoEmprestimo(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
