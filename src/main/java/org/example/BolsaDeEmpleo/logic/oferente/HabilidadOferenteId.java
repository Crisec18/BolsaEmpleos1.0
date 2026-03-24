package org.example.BolsaDeEmpleo.logic.oferente;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class HabilidadOferenteId implements Serializable {
    private static final long serialVersionUID = -9040601763500104816L;
    @NotNull
    @Column(name = "idUsuario", nullable = false)
    private Integer idUsuario;

    @NotNull
    @Column(name = "idCaracteristica", nullable = false)
    private Integer idCaracteristica;

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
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
        HabilidadOferenteId entity = (HabilidadOferenteId) o;
        return Objects.equals(this.idUsuario, entity.idUsuario) &&
                Objects.equals(this.idCaracteristica, entity.idCaracteristica);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idUsuario, idCaracteristica);
    }
}