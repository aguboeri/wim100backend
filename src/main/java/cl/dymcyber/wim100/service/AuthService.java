package cl.dymcyber.wim100.service;

import cl.dymcyber.wim100.dto.LoginRequest;
import cl.dymcyber.wim100.dto.LoginResponse;
import cl.dymcyber.wim100.exception.CredencialesInvalidasException;
import cl.dymcyber.wim100.model.Usuario;
import cl.dymcyber.wim100.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Inicio de sesion.
 *
 * La clave que llega viaja en texto, pero en la base esta cifrada. BCrypt no
 * descifra: vuelve a cifrar lo recibido y compara los hashes. Por eso el
 * mensaje de error es el mismo si falla el usuario o la clave, para no revelar
 * cual de los dos existe.
 */
@Service
public class AuthService {

    private final UsuarioRepository repositorio;
    private final PasswordEncoder cifrador;

    public AuthService(UsuarioRepository repositorio, PasswordEncoder cifrador) {
        this.repositorio = repositorio;
        this.cifrador = cifrador;
    }

    @Transactional(readOnly = true)
    public LoginResponse autenticar(LoginRequest datos) {
        Usuario usuario = repositorio.findByUsuarioIgnoreCase(datos.getUsuario().trim())
                .orElseThrow(() -> new CredencialesInvalidasException("Usuario o clave incorrectos"));

        if (!cifrador.matches(datos.getClave(), usuario.getClave())) {
            throw new CredencialesInvalidasException("Usuario o clave incorrectos");
        }

        return new LoginResponse(
                usuario.getId(),
                usuario.getUsuario(),
                usuario.getNombre(),
                usuario.getPerfil().name()
        );
    }
}
