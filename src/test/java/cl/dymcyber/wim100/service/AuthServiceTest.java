package cl.dymcyber.wim100.service;

import cl.dymcyber.wim100.dto.LoginRequest;
import cl.dymcyber.wim100.dto.LoginResponse;
import cl.dymcyber.wim100.exception.CredencialesInvalidasException;
import cl.dymcyber.wim100.model.PerfilUsuario;
import cl.dymcyber.wim100.model.Usuario;
import cl.dymcyber.wim100.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UsuarioRepository repositorio;

    @Mock
    private PasswordEncoder cifrador;

    @InjectMocks
    private AuthService servicio;

    private LoginRequest crearLogin(String usuario, String clave) {
        LoginRequest req = new LoginRequest();
        req.setUsuario(usuario);
        req.setClave(clave);
        return req;
    }

    @Test
    void autenticarConCredencialesCorrectasDevuelvePerfilCorrecto() {
        Usuario u = new Usuario();
        u.setId(1L);
        u.setUsuario("evaluadora");
        u.setNombre("Paula Lagos");
        u.setClave("$2a$10$hashDePrueba");
        u.setPerfil(PerfilUsuario.EVALUADORA);

        when(repositorio.findByUsuarioIgnoreCase("evaluadora")).thenReturn(Optional.of(u));
        when(cifrador.matches("wim2026", "$2a$10$hashDePrueba")).thenReturn(true);

        LoginResponse respuesta = servicio.autenticar(crearLogin("evaluadora", "wim2026"));

        assertEquals("evaluadora", respuesta.getUsuario());
        assertEquals("Paula Lagos", respuesta.getNombre());
        assertEquals("EVALUADORA", respuesta.getPerfil());
    }

    @Test
    void autenticarConClaveIncorrectaLanzaExcepcion() {
        Usuario u = new Usuario();
        u.setUsuario("evaluadora");
        u.setClave("$2a$10$hashDePrueba");

        when(repositorio.findByUsuarioIgnoreCase("evaluadora")).thenReturn(Optional.of(u));
        when(cifrador.matches("claveMala", "$2a$10$hashDePrueba")).thenReturn(false);

        CredencialesInvalidasException ex = assertThrows(
                CredencialesInvalidasException.class,
                () -> servicio.autenticar(crearLogin("evaluadora", "claveMala"))
        );
        assertEquals("Usuario o clave incorrectos", ex.getMessage());
    }

    @Test
    void autenticarConUsuarioInexistenteLanzaMismaExcepcionYMensaje() {
        when(repositorio.findByUsuarioIgnoreCase("noexiste")).thenReturn(Optional.empty());

        CredencialesInvalidasException ex = assertThrows(
                CredencialesInvalidasException.class,
                () -> servicio.autenticar(crearLogin("noexiste", "wim2026"))
        );
        assertEquals("Usuario o clave incorrectos", ex.getMessage());
    }
}