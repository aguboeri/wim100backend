package cl.dymcyber.wim100.config;

import cl.dymcyber.wim100.model.EtapaPostulacion;
import cl.dymcyber.wim100.model.PerfilUsuario;
import cl.dymcyber.wim100.model.Postulante;
import cl.dymcyber.wim100.model.Usuario;
import cl.dymcyber.wim100.repository.PostulanteRepository;
import cl.dymcyber.wim100.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Carga datos de prueba al arrancar el servidor.
 *
 * Solo inserta si la tabla esta vacia, asi que reiniciar no duplica nada. Todos
 * los datos son ficticios, como exige el caso: ningun nombre, correo o telefono
 * corresponde a una persona real.
 */
@Component
public class CargaDatosDemo implements CommandLineRunner {

    private final PostulanteRepository postulantes;
    private final UsuarioRepository usuarios;
    private final PasswordEncoder cifrador;

    public CargaDatosDemo(PostulanteRepository postulantes,
                          UsuarioRepository usuarios,
                          PasswordEncoder cifrador) {
        this.postulantes = postulantes;
        this.usuarios = usuarios;
        this.cifrador = cifrador;
    }

    @Override
    public void run(String... args) {
        cargarUsuarios();
        cargarPostulantes();
    }

    private void cargarUsuarios() {
        if (usuarios.count() > 0) {
            return;
        }
        usuarios.save(crearUsuario("evaluadora", "wim2026", "Paula Lagos", PerfilUsuario.EVALUADORA));
        usuarios.save(crearUsuario("direccion", "wim2026", "Ignacia Bravo", PerfilUsuario.DIRECCION));
        System.out.println("Usuarios de prueba creados: evaluadora / direccion (clave wim2026)");
    }

    private Usuario crearUsuario(String usuario, String clave, String nombre, PerfilUsuario perfil) {
        Usuario u = new Usuario();
        u.setUsuario(usuario);
        u.setClave(cifrador.encode(clave));
        u.setNombre(nombre);
        u.setPerfil(perfil);
        return u;
    }

    private void cargarPostulantes() {
        if (postulantes.count() > 0) {
            return;
        }
        postulantes.save(crear(
                "Camila Soto", "camila.soto@ejemplo.cl", "+56 9 1111 2222",
                "Respuesta a incidentes", 6,
                "Analista de un centro de operaciones de seguridad, con foco en contencion de incidentes y manejo de evidencia.",
                "https://www.linkedin.com/in/camila-soto-ficticia", EtapaPostulacion.EVALUADA));

        postulantes.save(crear(
                "Valentina Rojas", "valentina.rojas@ejemplo.cl", "+56 9 3333 4444",
                "Seguridad ofensiva", 4,
                "Realiza pruebas de intrusion en aplicaciones web y reporta hallazgos con planes de mitigacion.",
                "https://www.linkedin.com/in/valentina-rojas-ficticia", EtapaPostulacion.EVALUADA));

        postulantes.save(crear(
                "Josefa Munoz", "josefa.munoz@example.com", "+56 9 5555 6666",
                "Gobernanza y riesgo", 9,
                "Lidera programas de cumplimiento y gestion de riesgo tecnologico en empresas de servicios.",
                "https://www.linkedin.com/in/josefa-munoz-ficticia", EtapaPostulacion.EN_REVISION));

        postulantes.save(crear(
                "Antonia Fuentes", "antonia.fuentes@test.cl", "+56 9 7777 8888",
                "Seguridad en la nube", 3,
                "Administra identidades y accesos en entornos de nube publica y automatiza controles basicos.",
                "https://www.linkedin.com/in/antonia-fuentes-ficticia", EtapaPostulacion.RECIBIDA));

        postulantes.save(crear(
                "Daniela Herrera", "daniela.herrera@ejemplo.cl", "+56 9 9999 0000",
                "Analisis forense", 7,
                "Perita evidencia digital y documenta cadenas de custodia para procesos internos.",
                "https://www.linkedin.com/in/daniela-herrera-ficticia", EtapaPostulacion.RECIBIDA));

        postulantes.save(crear(
                "Martina Vega", "martina.vega@ejemplo.cl", "+56 9 2468 1357",
                "Concientizacion y formacion", 2,
                "Disena campanas internas de concientizacion y mide su impacto con simulaciones de phishing.",
                "https://www.linkedin.com/in/martina-vega-ficticia", EtapaPostulacion.RECIBIDA));

        postulantes.save(crear(
                "Isidora Mella", "isidora.mella@ejemplo.cl", "+56 9 1357 2468",
                "Analisis forense", 5,
                "Especialista en analisis forense de equipos y reconstruccion de incidentes de seguridad.",
                "https://www.linkedin.com/in/isidora-mella-ficticia", EtapaPostulacion.RECIBIDA));

        postulantes.save(crear(
                "Emilia Salinas", "emilia.salinas@test.cl", "+56 9 8642 1357",
                "Seguridad en la nube", 8,
                "Disena controles de acceso, monitoreo de recursos y politicas preventivas en plataformas de nube.",
                "https://www.linkedin.com/in/emilia-salinas-ficticia", EtapaPostulacion.EN_REVISION));

        postulantes.save(crear(
                "Florencia Paredes", "florencia.paredes@example.com", "+56 9 7531 8642",
                "Gobernanza y riesgo", 3,
                "Evalua riesgos tecnologicos, controles de cumplimiento y planes de mejora en escenarios simulados.",
                "https://www.linkedin.com/in/florencia-paredes-ficticia", EtapaPostulacion.RECIBIDA));

        System.out.println("Postulantes de prueba cargadas: " + postulantes.count());
    }

    private Postulante crear(String nombre, String correo, String telefono, String especialidad,
                             int anios, String sintesis, String perfilWeb, EtapaPostulacion etapa) {
        Postulante p = new Postulante();
        p.setNombre(nombre);
        p.setCorreo(correo);
        p.setTelefono(telefono);
        p.setEspecialidad(especialidad);
        p.setAniosTrayectoria(anios);
        p.setSintesis(sintesis);
        p.setPerfilWeb(perfilWeb);
        p.setEtapa(etapa);
        p.setRegistradaEn(System.currentTimeMillis());
        p.setRegistradaPor("Equipo WIM");
        return p;
    }
}
