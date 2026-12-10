package cl.duoc.jv0101.streamverse.suscripciones.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad Suscripcion. Es el lado "uno" de la relacion 1:N con Pago:
 * una suscripcion puede tener muchos pagos asociados (historial de
 * facturacion). Ver {@link Pago} para el lado @ManyToOne.
 */
@Entity
@Table(name = "suscripciones")
public class Suscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Id del suscriptor es obligatorio")
    @Column
    private Long usuarioId;

    @NotBlank(message = "Plan contratado (Basico/Estandar/Premium) es obligatorio")
    @Column
    private String plan;

    @Column
    private String estado;

    @Column
    private String fechaRenovacion;

    // Lado "uno" de la relacion OneToMany. mappedBy indica que el dueno de la
    // relacion (la FK suscripcion_id) vive en la entidad Pago. cascade=ALL +
    // orphanRemoval=true: si se borra la suscripcion, se borran sus pagos; si
    // se quita un pago de esta lista, se elimina de la base de datos.
    @OneToMany(mappedBy = "suscripcion", cascade = CascadeType.ALL,
            orphanRemoval = true, fetch = FetchType.LAZY)
    @OrderBy("fecha DESC")
    @JsonIgnoreProperties("suscripcion")
    private List<Pago> pagos = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUsuarioId() { return usuarioId; }

    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public String getPlan() { return plan; }

    public void setPlan(String plan) { this.plan = plan; }

    public String getEstado() { return estado; }

    public void setEstado(String estado) { this.estado = estado; }

    public String getFechaRenovacion() { return fechaRenovacion; }

    public void setFechaRenovacion(String fechaRenovacion) { this.fechaRenovacion = fechaRenovacion; }

    public List<Pago> getPagos() { return pagos; }

    public void setPagos(List<Pago> pagos) { this.pagos = pagos; }

    /** Metodo de conveniencia que mantiene sincronizados ambos lados de la relacion. */
    public void addPago(Pago pago) {
        pagos.add(pago);
        pago.setSuscripcion(this);
    }

}