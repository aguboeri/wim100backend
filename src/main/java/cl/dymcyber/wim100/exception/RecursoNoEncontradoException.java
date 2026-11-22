package cl.dymcyber.wim100.exception;

/** Se lanza cuando se pide una postulante que no existe. Termina en un 404. */
public class RecursoNoEncontradoException extends RuntimeException {
    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
