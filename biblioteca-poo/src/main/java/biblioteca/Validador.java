package biblioteca;

/**
 * Validações básicas reaproveitadas pelas classes do modelo.
 */
public class Validador {

    // Não permite criar objetos desta classe: só tem métodos estáticos.
    private Validador() {
    }

    /** Exige texto preenchido e devolve o texto sem espaços nas pontas. */
    public static String exigirTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new BibliotecaException(campo + " é obrigatório e não pode ficar vazio.");
        }
        return valor.trim();
    }

    /** Exige número maior ou igual a zero. */
    public static void exigirNaoNegativo(int valor, String campo) {
        if (valor < 0) {
            throw new BibliotecaException(campo + " não pode ser negativa.");
        }
    }
}
