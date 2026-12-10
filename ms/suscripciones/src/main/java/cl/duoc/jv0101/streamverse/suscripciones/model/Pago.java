package cl.duoc.jv0101.streamverse.suscripciones.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

/**
 * Entidad Pago. Es el lado "muchos" de la relacion N:1 con Suscripcion:
 * cada pago pertenece exactamente a una suscripcion (historial de
 * facturacion / cobros de la pasarela de pago).
 */
@Entity
@Table(name = "pagos")
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Lado "muchos" de la relacion. @JoinColumn define la columna FK
    // (suscripcion_id) en la tabla pagos. Esta es la entidad dueña de la
    // relacion: aqui es donde JPA realmente escribe la clave foranea.
    @NotNull(message = "La suscripcion asociada es obligatoria")
    @ManyToOne
    @JoinColumn(name = "suscripcion_id", nullable = false)
    @JsonIgnoreProperties("pagos")
    private Suscripcion suscripcion;

    @NotNull(message = "El monto del pago es obligatorio")
    @Positive(message = "El monto debe ser mayor a 0")
    @Column
    private BigDecimal monto;

    @NotBlank(message = "El metodo de pago es obligatorio")
    @Column
    private String metodoPago;

    @Column
    private String estado;

    @Column
    private String fecha;

    @Column
    private String referenciaPasarela;

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public Suscripcion getSuscripcion() { return suscripcion; }

    public void setSuscripcion(Suscripcion suscripcion) { this.suscripcion = suscripcion; }

    public BigDecimal getMonto() { return monto; }

    public void setMonto(BigDecimal monto) { this.monto = monto; }

    public String getMetodoPago() { return metodoPago; }

    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }

    public String getEstado() { return estado; }

    public void setEstado(String estado) { this.estado = estado; }

    public String getFecha() { return fecha; }

    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getReferenciaPasarela() { return referenciaPasarela; }

    public void setReferenciaPasarela(String referenciaPasarela) { this.referenciaPasarela = referenciaPasarela; }
}
