package biblioteca;

/**
 * Usuário do tipo Comunidade: pode ter até 1 livro(s) emprestado(s) por 7 dias.
 */
public class Comunidade extends Usuario {

    public Comunidade(String nome, String cpf) {
        super(nome, cpf);
    }

    @Override
    public String getTipo() {
        return "Comunidade";
    }

    @Override
    public int getLimiteEmprestimos() {
        return 1;
    }

    @Override
    public int getPrazoDias() {
        return 7;
    }
}
