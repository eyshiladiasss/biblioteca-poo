package biblioteca;

/**
 * Interface genérica: todo objeto que possui um identificador único
 * (ISBN do livro, CPF do usuário, código do empréstimo).
 *
 * @param <ID> tipo do identificador
 */
public interface Identificavel<ID> {

    ID getId();
}
