package org.example.BolsaDeEmpleo.logic;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.example.BolsaDeEmpleo.logic.empresa.Puesto;
import org.example.BolsaDeEmpleo.logic.oferente.Oferente;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDate;

@Entity
@Table(name = "postulacion")
public class Postulacion {
    @EmbeddedId
    private PostulacionId id;

    @MapsId("idUsuario")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "idUsuario", nullable = false)
    private Oferente idUsuario;

    @MapsId("idPuesto")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "idPuesto", nullable = false)
    private Puesto idPuesto;

    @NotNull
    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    @Size(max = 50)
    @ColumnDefault("'PENDIENTE'")
    @Column(name = "estado", length = 50)
    private String estado;

    public PostulacionId getId() {
        return id;
    }

    public void setId(PostulacionId id) {
        this.id = id;
    }

    public Oferente getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Oferente idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Puesto getIdPuesto() {
        return idPuesto;
    }

    public void setIdPuesto(Puesto idPuesto) {
        this.idPuesto = idPuesto;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

}