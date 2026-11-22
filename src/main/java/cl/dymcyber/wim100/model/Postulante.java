package cl.dymcyber.wim100.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Una postulacion al programa WIM 100, guardada en MySQL.
 *
 * Tiene los mismos campos que la clase Postulante de la app, menos cvUri: esa
 * ruta apunta a un archivo dentro del telefono y no sirve en el servidor, asi
 * que aqui solo se guarda el nombre del archivo.
 */
@Entity
@Table(name = "postulantes")
public class Postulante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 60)
    private String nombre;

    /** Unico: la base impide registrar dos veces el mismo correo. */
    @Column(nullable = false, unique = true, length = 120)
    private String correo;

    @Column(nullable = false, length = 20)
    private String telefono;

    @Column(nullable = false, length = 60)
    private String especialidad;

    @Column(nullable = false)
    private Integer aniosTrayectoria;

    @Column(nullable = false, length = 500)
    private String sintesis;

    @Column(nullable = false, length = 200)
    private String perfilWeb;

    @Column(length = 200)
    private String cvNombre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EtapaPostulacion etapa = EtapaPostulacion.RECIBIDA;

    /** Milisegundos desde 1970, igual que System.currentTimeMillis() en la app. */
    @Column(nullable = false)
    private Long registradaEn;

    @Column(nullable = false, length = 80)
    private String registradaPor;

    public Postulante() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public Integer getAniosTrayectoria() { return aniosTrayectoria; }
    public void setAniosTrayectoria(Integer aniosTrayectoria) { this.aniosTrayectoria = aniosTrayectoria; }

    public String getSintesis() { return sintesis; }
    public void setSintesis(String sintesis) { this.sintesis = sintesis; }

    public String getPerfilWeb() { return perfilWeb; }
    public void setPerfilWeb(String perfilWeb) { this.perfilWeb = perfilWeb; }

    public String getCvNombre() { return cvNombre; }
    public void setCvNombre(String cvNombre) { this.cvNombre = cvNombre; }

    public EtapaPostulacion getEtapa() { return etapa; }
    public void setEtapa(EtapaPostulacion etapa) { this.etapa = etapa; }

    public Long getRegistradaEn() { return registradaEn; }
    public void setRegistradaEn(Long registradaEn) { this.registradaEn = registradaEn; }

    public String getRegistradaPor() { return registradaPor; }
    public void setRegistradaPor(String registradaPor) { this.registradaPor = registradaPor; }
}
