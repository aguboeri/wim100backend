package cl.dymcyber.wim100.model;

/**
 * Etapas por las que avanza una postulacion.
 *
 * Los nombres son identicos a los del enum EtapaPostulacion de la app Android,
 * porque viajan como texto dentro del JSON. Si cambia uno, hay que cambiarlo
 * en los dos lados.
 */
public enum EtapaPostulacion {
    RECIBIDA,
    EN_REVISION,
    EVALUADA,
    SELECCIONADA,
    DESCARTADA;

    /** Una postulacion resuelta por Direccion ya no admite nuevas valoraciones. */
    public boolean estaCerrada() {
        return this == SELECCIONADA || this == DESCARTADA;
    }
}
