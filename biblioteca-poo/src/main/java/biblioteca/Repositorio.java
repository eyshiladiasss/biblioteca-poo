package biblioteca;

import java.util.List;

/**
 * Contrato genérico para guardar e buscar objetos.
 *
 * @param <T>  tipo do objeto guardado (Livro, Usuario, Emprestimo)
 * @param <ID> tipo do identificador desse objeto
 */
public interface Repositorio<T, ID> {

    void adicionar(T item);

    List<T> listarTodos();

    /** Devolve o objeto ou null se não existir. */
    T buscarPorId(ID id);

    boolean existe(ID id);

    /** Troca o objeto que tem o mesmo id pelo objeto novo. */
    void substituir(T novo);

    void remover(ID id);
}
