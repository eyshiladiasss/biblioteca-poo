package biblioteca;

/**
 * Usuário do tipo Aluno: pode ter até 3 livro(s) emprestado(s) por 14 dias.
 */
public class Aluno extends Usuario {

    public Aluno(String nome, String cpf) {
        super(nome, cpf);
    }

    @Override
    public String getTipo() {
        return "Aluno";
    }

    @Override
    public int getLimiteEmprestimos() {
        return 3;
    }

    @Override
    public int getPrazoDias() {
        return 14;
    }
}
