package biblioteca;

/**
 * Classe abstrata: representa um usuário da biblioteca, mas nunca é criada
 * diretamente. Só existem Aluno, Professor e Comunidade.
 * Cada tipo define seu próprio limite de livros e prazo de devolução (polimorfismo).
 */
public abstract class Usuario implements Identificavel<String> {

    private String nome;
    private final String cpf;

    public Usuario(String nome, String cpf) {
        this.nome = Validador.exigirTexto(nome, "Nome");
        this.cpf = Validador.exigirTexto(cpf, "CPF");
    }

    /** Nome do tipo de usuário: "Aluno", "Professor" ou "Comunidade". */
    public abstract String getTipo();

    /** Quantos livros o usuário pode ter emprestados ao mesmo tempo. */
    public abstract int getLimiteEmprestimos();

    /** Quantos dias o usuário tem para devolver um livro. */
    public abstract int getPrazoDias();

    @Override
    public String getId() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = Validador.exigirTexto(nome, "Nome");
    }

    public String getCpf() {
        return cpf;
    }

    /** Regra do usuário: não pode passar do limite do seu tipo. */
    public void verificarLimite(int emprestimosAtivos) {
        if (emprestimosAtivos >= getLimiteEmprestimos()) {
            throw new BibliotecaException(nome + " (" + getTipo() + ") já atingiu o limite de "
                    + getLimiteEmprestimos() + " livro(s) emprestado(s).");
        }
    }

    @Override
    public String toString() {
        return "Usuário | CPF: " + cpf
                + " | Nome: " + nome
                + " | Tipo: " + getTipo()
                + " | Limite: " + getLimiteEmprestimos() + " livro(s)"
                + " | Prazo: " + getPrazoDias() + " dias";
    }
}
