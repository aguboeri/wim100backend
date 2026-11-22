package cl.dymcyber.wim100.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Datos que llegan al crear o editar una postulante.
 *
 * Las anotaciones son las mismas reglas que valida la app, repetidas aqui a
 * proposito: el servidor nunca confia en que el cliente ya valido. Si algo no
 * cumple, Spring responde 400 con el detalle de cada campo.
 */
public class PostulanteRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 60, message = "El nombre debe tener entre 3 y 60 caracteres")
    private String nombre;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo no tiene un formato valido")
    @Pattern(
            regexp = "^[\\w.%+-]+@(ejemplo\\.cl|example\\.com|test\\.cl)$",
            message = "Solo se aceptan dominios de prueba: ejemplo.cl, example.com o test.cl"
    )
    private String correo;

    @NotBlank(message = "El telefono es obligatorio")
    @Size(max = 20, message = "El telefono no puede superar los 20 caracteres")
    private String telefono;

    @NotBlank(message = "La especialidad es obligatoria")
    @Size(max = 60, message = "La especialidad no puede superar los 60 caracteres")
    private String especialidad;

    @NotNull(message = "Los anios de trayectoria son obligatorios")
    @Min(value = 0, message = "Los anios no pueden ser negativos")
    @Max(value = 50, message = "Maximo 50 anios de trayectoria")
    private Integer aniosTrayectoria;

    @NotBlank(message = "La sintesis es obligatoria")
    @Size(min = 30, max = 500, message = "La sintesis debe tener entre 30 y 500 caracteres")
    private String sintesis;

    @NotBlank(message = "El perfil profesional es obligatorio")
    @Pattern(
            regexp = "^https://(www\\.)?linkedin\\.com/in/[\\w-]{3,100}/?$",
            message = "El perfil debe ser un enlace https de LinkedIn"
    )
    private String perfilWeb;

    private String cvNombre;

    @NotBlank(message = "Falta quien registra la postulacion")
    @Size(max = 80)
    private String registradaPor;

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

    public String getRegistradaPor() { return registradaPor; }
    public void setRegistradaPor(String registradaPor) { this.registradaPor = registradaPor; }
}
