package cl.duoc.jv0101.streamverse.catalogo.controller;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import cl.duoc.jv0101.streamverse.catalogo.model.Resena;
import cl.duoc.jv0101.streamverse.catalogo.service.ResenaService;

/** Recurso anidado: /api/contenidos/{contenidoId}/resenas */
@RestController
@RequestMapping("/api/contenidos/{contenidoId}/resenas")
public class ResenaController {

    private final ResenaService service;

    public ResenaController(ResenaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Resena>> listar(@PathVariable Long contenidoId) {
        return ResponseEntity.ok(service.findByContenido(contenidoId));
    }

    @PostMapping
    public ResponseEntity<Resena> crear(@PathVariable Long contenidoId,
            @Valid @RequestBody Resena resena) {
        return service.create(contenidoId, resena)
                .map(creada -> ResponseEntity.status(HttpStatus.CREATED).body(creada))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{resenaId}")
    public ResponseEntity<Void> eliminar(@PathVariable Long contenidoId, @PathVariable Long resenaId) {
        return service.delete(contenidoId, resenaId) ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
