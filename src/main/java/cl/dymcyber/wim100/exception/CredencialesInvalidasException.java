package cl.dymcyber.wim100.exception;

/** Se lanza cuando el usuario o la clave no calzan. Termina en un 401. */
public class CredencialesInvalidasException extends RuntimeException {
    public CredencialesInvalidasException(String mensaje) {
        super(mensaje);
    }
}
