package cl.dymcyber.wim100.controller;

import cl.dymcyber.wim100.dto.CambioEtapaRequest;
import cl.dymcyber.wim100.dto.PostulanteRequest;
import cl.dymcyber.wim100.dto.PostulanteResponse;
import cl.dymcyber.wim100.model.EtapaPostulacion;
import cl.dymcyber.wim100.service.PostulanteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Endpoints REST de postulantes.
 *
 * El controlador solo recibe la peticion, valida el JSON con @Valid y delega en
 * el servicio. Cada metodo devuelve el codigo HTTP que corresponde: 201 al
 * crear, 204 al borrar, 404 si no existe y 409 si el correo esta repetido.
 */
@RestController
@RequestMapping("/api/postulantes")
@CrossOrigin(origins = "*")
public class PostulanteController {

    private final PostulanteService servicio;

    public PostulanteController(PostulanteService servicio) {
        this.servicio = servicio;
    }

    /** GET /api/postulantes */
    @GetMapping
    public List<PostulanteResponse> listar() {
        return servicio.listar().stream().map(PostulanteResponse::desde).toList();
    }

    /** GET /api/postulantes/etapa/{etapa} */
    @GetMapping("/etapa/{etapa}")
    public List<PostulanteResponse> listarPorEtapa(@PathVariable EtapaPostulacion etapa) {
        return servicio.listarPorEtapa(etapa).stream().map(PostulanteResponse::desde).toList();
    }

    /** GET /api/postulantes/{id} */
    @GetMapping("/{id}")
    public PostulanteResponse ver(@PathVariable Long id) {
        return PostulanteResponse.desde(servicio.buscar(id));
    }

    /** POST /api/postulantes */
    @PostMapping
    public ResponseEntity<PostulanteResponse> crear(@Valid @RequestBody PostulanteRequest datos) {
        PostulanteResponse creada = PostulanteResponse.desde(servicio.crear(datos));
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    /** PUT /api/postulantes/{id} */
    @PutMapping("/{id}")
    public PostulanteResponse editar(@PathVariable Long id, @Valid @RequestBody PostulanteRequest datos) {
        return PostulanteResponse.desde(servicio.editar(id, datos));
    }

    /** PATCH /api/postulantes/{id}/etapa */
    @PatchMapping("/{id}/etapa")
    public PostulanteResponse cambiarEtapa(@PathVariable Long id,
                                           @Valid @RequestBody CambioEtapaRequest datos) {
        return PostulanteResponse.desde(servicio.cambiarEtapa(id, datos.getEtapa()));
    }

    /** DELETE /api/postulantes/{id} */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
