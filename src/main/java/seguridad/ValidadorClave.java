package seguridad;

public class ValidadorClave {

    public boolean esValida(String clave, String cedula) {
        return clave != null
                && clave.length() >= 12
                && clave.matches(".*[A-Z].*")
                && clave.matches(".*[0-9].*")
                && (cedula == null || !clave.contains(cedula));
    }
}