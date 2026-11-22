package cl.dymcyber.wim100.dto;

/**
 * Respuesta del login. No devuelve la clave ni ningun token: para este MVP
 * basta con saber quien entro y con que perfil.
 */
public class LoginResponse {

    private final Long id;
    private final String usuario;
    private final String nombre;
    private final String perfil;

    public LoginResponse(Long id, String usuario, String nombre, String perfil) {
        this.id = id;
        this.usuario = usuario;
        this.nombre = nombre;
        this.perfil = perfil;
    }

    public Long getId() { return id; }
    public String getUsuario() { return usuario; }
    public String getNombre() { return nombre; }
    public String getPerfil() { return perfil; }
}
