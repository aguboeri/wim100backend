package cl.dymcyber.wim100.service;

import cl.dymcyber.wim100.dto.PostulanteRequest;
import cl.dymcyber.wim100.exception.CorreoDuplicadoException;
import cl.dymcyber.wim100.exception.RecursoNoEncontradoException;
import cl.dymcyber.wim100.model.EtapaPostulacion;
import cl.dymcyber.wim100.model.Postulante;
import cl.dymcyber.wim100.repository.PostulanteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Reglas de negocio de las postulaciones.
 *
 * El controlador no decide nada: recibe la peticion y la delega aqui. Esta
 * separacion es la que permite probar las reglas sin levantar el servidor.
 */
@Service
public class PostulanteService {

    private final PostulanteRepository repositorio;

    public PostulanteService(PostulanteRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Transactional(readOnly = true)
    public List<Postulante> listar() {
        return repositorio.findAllByOrderByRegistradaEnDesc();
    }

    @Transactional(readOnly = true)
    public List<Postulante> listarPorEtapa(EtapaPostulacion etapa) {
        return repositorio.findByEtapaOrderByRegistradaEnDesc(etapa);
    }

    @Transactional(readOnly = true)
    public Postulante buscar(Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la postulante con id " + id));
    }

    /**
     * Registra una postulacion.
     *
     * El correo se normaliza a minusculas antes de comparar, para que
     * "Ana@ejemplo.cl" y "ana@ejemplo.cl" no se cuelen como dos personas.
     */
    @Transactional
    public Postulante crear(PostulanteRequest datos) {
        String correo = datos.getCorreo().trim().toLowerCase();
        if (repositorio.existsByCorreoIgnoreCase(correo)) {
            throw new CorreoDuplicadoException("Ya existe una postulacion con el correo " + correo);
        }

        Postulante p = new Postulante();
        copiarDatos(datos, p);
        p.setCorreo(correo);
        p.setEtapa(EtapaPostulacion.RECIBIDA);
        p.setRegistradaEn(System.currentTimeMillis());
        return repositorio.save(p);
    }

    /** Edita los datos. El correo solo se revisa si cambio. */
    @Transactional
    public Postulante editar(Long id, PostulanteRequest datos) {
        Postulante p = buscar(id);
        String correo = datos.getCorreo().trim().toLowerCase();

        if (!correo.equalsIgnoreCase(p.getCorreo()) && repositorio.existsByCorreoIgnoreCase(correo)) {
            throw new CorreoDuplicadoException("Ya existe una postulacion con el correo " + correo);
        }

        copiarDatos(datos, p);
        p.setCorreo(correo);
        return repositorio.save(p);
    }

    /** Mueve la postulacion de etapa: la usa la evaluacion y la resolucion. */
    @Transactional
    public Postulante cambiarEtapa(Long id, EtapaPostulacion etapa) {
        Postulante p = buscar(id);
        p.setEtapa(etapa);
        return repositorio.save(p);
    }

    @Transactional
    public void eliminar(Long id) {
        Postulante p = buscar(id);
        repositorio.delete(p);
    }

    private void copiarDatos(PostulanteRequest datos, Postulante p) {
        p.setNombre(datos.getNombre().trim());
        p.setTelefono(datos.getTelefono().trim());
        p.setEspecialidad(datos.getEspecialidad().trim());
        p.setAniosTrayectoria(datos.getAniosTrayectoria());
        p.setSintesis(datos.getSintesis().trim());
        p.setPerfilWeb(datos.getPerfilWeb().trim());
        p.setCvNombre(datos.getCvNombre());
        p.setRegistradaPor(datos.getRegistradaPor().trim());
    }
}
