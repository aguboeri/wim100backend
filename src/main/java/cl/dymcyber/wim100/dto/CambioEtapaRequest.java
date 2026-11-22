package cl.dymcyber.wim100.dto;

import cl.dymcyber.wim100.model.EtapaPostulacion;
import jakarta.validation.constraints.NotNull;

/** Cuerpo del PATCH que mueve una postulacion de etapa. */
public class CambioEtapaRequest {

    @NotNull(message = "La etapa es obligatoria")
    private EtapaPostulacion etapa;

    public EtapaPostulacion getEtapa() { return etapa; }
    public void setEtapa(EtapaPostulacion etapa) { this.etapa = etapa; }
}
