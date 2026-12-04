package biblioteca;

/**
 * Exceção usada quando uma regra de negócio é violada
 * (campo vazio, livro indisponível, CPF duplicado etc.).
 * A mensagem é mostrada para o usuário no menu.
 */
public class BibliotecaException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public BibliotecaException(String mensagem) {
        super(mensagem);
    }
}
