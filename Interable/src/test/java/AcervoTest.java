import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AcervoTest {

    @Test
    void deveContarLivrosAtivosBiblioteca() {
        Biblioteca biblioteca = new Biblioteca(
                new Livro("As cronicas de Lara", true),
                new Livro("Antonio e a viagem", true),
                new Livro("Princesa Daiane", false),
                new Livro("Maria e Jose", true)
        );
        assertEquals(3, Acervo.contarLivrosAtivosBiblioteca(biblioteca));
    }

    @Test
    void deveContarTotalLivrosBiblioteca() {
        Biblioteca biblioteca = new Biblioteca(
                new Livro("As cronicas de Lara", true),
                new Livro("Antonio e a viagem", true),
                new Livro("Princesa Daiane", false),
                new Livro("Maria e Jose", true)
        );
        assertEquals(4, Acervo.contarTotalLivrosBiblioteca(biblioteca));
    }
}
