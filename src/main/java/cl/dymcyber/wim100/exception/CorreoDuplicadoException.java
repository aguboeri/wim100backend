package cl.dymcyber.wim100.exception;

/** Se lanza cuando el correo ya esta registrado. Termina en un 409. */
public class CorreoDuplicadoException extends RuntimeException {
    public CorreoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
