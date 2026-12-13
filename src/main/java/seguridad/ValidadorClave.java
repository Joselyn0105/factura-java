package seguridad;

public class ValidadorClave {

    private static final int LONGITUD_MINIMA = 12;

    public boolean esValida(String clave, String cedula) {
        return clave != null
                && clave.length() >= LONGITUD_MINIMA
                && clave.matches(".*[A-Z].*")
                && clave.matches(".*[0-9].*")
                && (cedula == null || !clave.contains(cedula));
    }
}