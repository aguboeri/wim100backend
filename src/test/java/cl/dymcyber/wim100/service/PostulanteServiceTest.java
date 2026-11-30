package cl.dymcyber.wim100.service;

import cl.dymcyber.wim100.dto.PostulanteRequest;
import cl.dymcyber.wim100.exception.CorreoDuplicadoException;
import cl.dymcyber.wim100.exception.RecursoNoEncontradoException;
import cl.dymcyber.wim100.model.EtapaPostulacion;
import cl.dymcyber.wim100.model.Postulante;
import cl.dymcyber.wim100.repository.PostulanteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PostulanteServiceTest {

    @Mock
    private PostulanteRepository repositorio;

    @InjectMocks
    private PostulanteService servicio;

    private PostulanteRequest crearRequestValido(String correo) {
        PostulanteRequest req = new PostulanteRequest();
        req.setNombre("Ana Perez");
        req.setCorreo(correo);
        req.setTelefono("+56 9 1234 5678");
        req.setEspecialidad("Seguridad ofensiva");
        req.setAniosTrayectoria(4);
        req.setSintesis("Especialista en seguridad de aplicaciones web y analisis de vulnerabilidades.");
        req.setPerfilWeb("https://www.linkedin.com/in/ana-perez-ficticia");
        req.setRegistradaPor("evaluadora");
        return req;
    }

    @Test
    void crearConCorreoDuplicadoLanzaExcepcion() {
        PostulanteRequest req = crearRequestValido("ana.perez@ejemplo.cl");
        when(repositorio.existsByCorreoIgnoreCase("ana.perez@ejemplo.cl")).thenReturn(true);

        assertThrows(CorreoDuplicadoException.class, () -> servicio.crear(req));
        verify(repositorio, never()).save(any());
    }

    @Test
    void buscarIdInexistenteLanzaExcepcion() {
        when(repositorio.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RecursoNoEncontradoException.class, () -> servicio.buscar(99L));
    }

    @Test
    void crearGuardaCorreoEnMinusculas() {
        PostulanteRequest req = crearRequestValido("ANA.PEREZ@EJEMPLO.CL");
        when(repositorio.existsByCorreoIgnoreCase("ana.perez@ejemplo.cl")).thenReturn(false);
        when(repositorio.save(any(Postulante.class))).thenAnswer(inv -> inv.getArgument(0));

        Postulante guardada = servicio.crear(req);

        ArgumentCaptor<Postulante> captor = ArgumentCaptor.forClass(Postulante.class);
        verify(repositorio).save(captor.capture());
        assertEquals("ana.perez@ejemplo.cl", captor.getValue().getCorreo());
        assertEquals("ana.perez@ejemplo.cl", guardada.getCorreo());
    }

    @Test
    void cambiarEtapaActualizaEtapaDeLaPostulante() {
        Postulante existente = new Postulante();
        existente.setId(1L);
        existente.setEtapa(EtapaPostulacion.RECIBIDA);

        when(repositorio.findById(1L)).thenReturn(Optional.of(existente));
        when(repositorio.save(any(Postulante.class))).thenAnswer(inv -> inv.getArgument(0));

        Postulante actualizada = servicio.cambiarEtapa(1L, EtapaPostulacion.EVALUADA);

        assertEquals(EtapaPostulacion.EVALUADA, actualizada.getEtapa());
        verify(repositorio).save(existente);
    }
}
