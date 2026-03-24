package org.example.BolsaDeEmpleo.logic.empresa;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "requisito_puesto")
public class RequisitoPuesto {
    @EmbeddedId
    private RequisitoPuestoId id;

    @MapsId("idPuesto")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "idPuesto", nullable = false)
    private Puesto idPuesto;

    @MapsId("idCaracteristica")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "idCaracteristica", nullable = false)
    private Caracteristica idCaracteristica;

    @NotNull
    @Column(name = "nivelDeseado", nullable = false)
    private Integer nivelDeseado;

    public RequisitoPuestoId getId() {
        return id;
    }

    public void setId(RequisitoPuestoId id) {
        this.id = id;
    }

    public Puesto getIdPuesto() {
        return idPuesto;
    }

    public void setIdPuesto(Puesto idPuesto) {
        this.idPuesto = idPuesto;
    }

    public Caracteristica getIdCaracteristica() {
        return idCaracteristica;
    }

    public void setIdCaracteristica(Caracteristica idCaracteristica) {
        this.idCaracteristica = idCaracteristica;
    }

    public Integer getNivelDeseado() {
        return nivelDeseado;
    }

    public void setNivelDeseado(Integer nivelDeseado) {
        this.nivelDeseado = nivelDeseado;
    }

}