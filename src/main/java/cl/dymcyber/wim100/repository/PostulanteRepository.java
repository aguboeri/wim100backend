package cl.dymcyber.wim100.repository;

import cl.dymcyber.wim100.model.EtapaPostulacion;
import cl.dymcyber.wim100.model.Postulante;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * Acceso a la tabla de postulantes.
 *
 * Al heredar de JpaRepository ya existen save, findAll, findById y deleteById
 * sin escribir una linea de SQL. Spring crea la implementacion al arrancar.
 * Los metodos de abajo los deduce del nombre: findByCorreo se traduce solo a
 * "WHERE correo = ?".
 */
public interface PostulanteRepository extends JpaRepository<Postulante, Long> {

    Optional<Postulante> findByCorreoIgnoreCase(String correo);

    boolean existsByCorreoIgnoreCase(String correo);

    List<Postulante> findByEtapaOrderByRegistradaEnDesc(EtapaPostulacion etapa);

    List<Postulante> findAllByOrderByRegistradaEnDesc();
}
