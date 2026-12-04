package biblioteca;

/**
 * Usuário do tipo Professor: pode ter até 5 livro(s) emprestado(s) por 30 dias.
 */
public class Professor extends Usuario {

    public Professor(String nome, String cpf) {
        super(nome, cpf);
    }

    @Override
    public String getTipo() {
        return "Professor";
    }

    @Override
    public int getLimiteEmprestimos() {
        return 5;
    }

    @Override
    public int getPrazoDias() {
        return 30;
    }
}
