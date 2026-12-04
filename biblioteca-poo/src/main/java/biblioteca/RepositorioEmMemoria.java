package biblioteca;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementação do Repositorio que guarda os objetos em um ArrayList.
 * Funciona para qualquer tipo que seja Identificavel.
 */
public class RepositorioEmMemoria<T extends Identificavel<ID>, ID> implements Repositorio<T, ID> {

    private final List<T> itens = new ArrayList<>();

    @Override
    public void adicionar(T item) {
        itens.add(item);
    }

    @Override
    public List<T> listarTodos() {
        // Devolve uma cópia: quem chama não consegue mexer na lista original.
        return new ArrayList<>(itens);
    }

    @Override
    public T buscarPorId(ID id) {
        for (T item : itens) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }

    @Override
    public boolean existe(ID id) {
        return buscarPorId(id) != null;
    }

    @Override
    public void substituir(T novo) {
        for (int i = 0; i < itens.size(); i++) {
            if (itens.get(i).getId().equals(novo.getId())) {
                itens.set(i, novo);
                return;
            }
        }
    }

    @Override
    public void remover(ID id) {
        for (int i = 0; i < itens.size(); i++) {
            if (itens.get(i).getId().equals(id)) {
                itens.remove(i);
                return;
            }
        }
    }
}
