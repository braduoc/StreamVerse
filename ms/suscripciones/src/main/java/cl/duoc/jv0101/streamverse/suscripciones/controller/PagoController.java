package cl.duoc.jv0101.streamverse.suscripciones.controller;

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
import cl.duoc.jv0101.streamverse.suscripciones.model.Pago;
import cl.duoc.jv0101.streamverse.suscripciones.service.PagoService;

/**
 * Recurso anidado: /api/suscripciones/{suscripcionId}/pagos
 * Para el video (IE7/IE8): crear una suscripcion, luego crear un pago
 * contra ella y mostrar como queda la relacion al hacer GET de la
 * suscripcion (el arreglo "pagos" aparece embebido).
 */
@RestController
@RequestMapping("/api/suscripciones/{suscripcionId}/pagos")
public class PagoController {

    private final PagoService service;

    public PagoController(PagoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Pago>> listar(@PathVariable Long suscripcionId) {
        return ResponseEntity.ok(service.findBySuscripcion(suscripcionId));
    }

    @PostMapping
    public ResponseEntity<Pago> crear(@PathVariable Long suscripcionId,
            @Valid @RequestBody Pago pago) {
        return service.create(suscripcionId, pago)
                .map(creado -> ResponseEntity.status(HttpStatus.CREATED).body(creado))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{pagoId}")
    public ResponseEntity<Void> eliminar(@PathVariable Long suscripcionId, @PathVariable Long pagoId) {
        return service.delete(suscripcionId, pagoId) ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
