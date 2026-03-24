package org.example.BolsaDeEmpleo.logic.empresa;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class RequisitoPuestoId implements Serializable {
    private static final long serialVersionUID = -278660763356371282L;
    @NotNull
    @Column(name = "idPuesto", nullable = false)
    private Integer idPuesto;

    @NotNull
    @Column(name = "idCaracteristica", nullable = false)
    private Integer idCaracteristica;

    public Integer getIdPuesto() {
        return idPuesto;
    }

    public void setIdPuesto(Integer idPuesto) {
        this.idPuesto = idPuesto;
    }

    public Integer getIdCaracteristica() {
        return idCaracteristica;
    }

    public void setIdCaracteristica(Integer idCaracteristica) {
        this.idCaracteristica = idCaracteristica;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RequisitoPuestoId entity = (RequisitoPuestoId) o;
        return Objects.equals(this.idPuesto, entity.idPuesto) &&
                Objects.equals(this.idCaracteristica, entity.idCaracteristica);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPuesto, idCaracteristica);
    }
}