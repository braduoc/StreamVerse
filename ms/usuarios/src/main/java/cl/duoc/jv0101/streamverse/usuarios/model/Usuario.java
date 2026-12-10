package cl.duoc.jv0101.streamverse.usuarios.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nombre completo del suscriptor es obligatorio")
    @Column
    private String nombre;

    @NotBlank(message = "Correo de la cuenta es obligatorio")
    @Column
    private String email;

    @Column
    private String plan;

    @Column
    private String estado;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public String getPlan() { return plan; }

    public void setPlan(String plan) { this.plan = plan; }

    public String getEstado() { return estado; }

    public void setEstado(String estado) { this.estado = estado; }

}