
package seguridad;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidadorClaveTest {

    private final ValidadorClave validador = new ValidadorClave();
    private static final String CEDULA = "0912345678";

    @Test
    void rechazaClaveDeOnceCaracteres() {
        assertFalse(validador.esValida("Abcdefghi1x", CEDULA));
    }

    @Test
    void aceptaClaveDeDoceCaracteresQueCumpleTodo() {
        assertTrue(validador.esValida("Abcdefghij1x", CEDULA));
    }

    @Test
    void rechazaClaveSinMayusculas() {
        assertFalse(validador.esValida("abcdefghij1x", CEDULA));
    }
    @Test
    void rechazaClaveSinNumeros() {
    assertFalse(validador.esValida("Abcdefghijkl", CEDULA));
    }
    @Test
    void rechazaClaveQueContieneLaCedula() {
    assertFalse(validador.esValida("Abc0912345678", CEDULA));
    }
    @Test
    void rechazaClaveNula() {
    assertFalse(validador.esValida(null, CEDULA));
    }
}
