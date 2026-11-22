package cl.dymcyber.wim100.repository;

import cl.dymcyber.wim100.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/** Acceso a la tabla de usuarios. Solo se usa para el login. */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByUsuarioIgnoreCase(String usuario);

    long countByUsuarioIgnoreCase(String usuario);
}
