package cl.dymcyber.wim100.dto;

import cl.dymcyber.wim100.model.Postulante;

/**
 * Lo que el servidor devuelve de una postulante.
 *
 * Se usa una clase aparte de la entidad para no exponer la tabla tal cual: si
 * manana la entidad cambia, el contrato de la API puede quedarse igual.
 */
public class PostulanteResponse {

    private Long id;
    private String nombre;
    private String correo;
    private String telefono;
    private String especialidad;
    private Integer aniosTrayectoria;
    private String sintesis;
    private String perfilWeb;
    private String cvNombre;
    private String etapa;
    private Long registradaEn;
    private String registradaPor;

    public PostulanteResponse() {
    }

    /** Convierte la entidad de la base en la respuesta JSON. */
    public static PostulanteResponse desde(Postulante p) {
        PostulanteResponse r = new PostulanteResponse();
        r.id = p.getId();
        r.nombre = p.getNombre();
        r.correo = p.getCorreo();
        r.telefono = p.getTelefono();
        r.especialidad = p.getEspecialidad();
        r.aniosTrayectoria = p.getAniosTrayectoria();
        r.sintesis = p.getSintesis();
        r.perfilWeb = p.getPerfilWeb();
        r.cvNombre = p.getCvNombre();
        r.etapa = p.getEtapa().name();
        r.registradaEn = p.getRegistradaEn();
        r.registradaPor = p.getRegistradaPor();
        return r;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getTelefono() { return telefono; }
    public String getEspecialidad() { return especialidad; }
    public Integer getAniosTrayectoria() { return aniosTrayectoria; }
    public String getSintesis() { return sintesis; }
    public String getPerfilWeb() { return perfilWeb; }
    public String getCvNombre() { return cvNombre; }
    public String getEtapa() { return etapa; }
    public Long getRegistradaEn() { return registradaEn; }
    public String getRegistradaPor() { return registradaPor; }
}
