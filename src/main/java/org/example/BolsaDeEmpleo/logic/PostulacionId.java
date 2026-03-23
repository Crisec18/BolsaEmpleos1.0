package org.example.BolsaDeEmpleo.logic;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class PostulacionId implements Serializable {
    private static final long serialVersionUID = 5725951342657736301L;
    @NotNull
    @Column(name = "idUsuario", nullable = false)
    private Integer idUsuario;

    @NotNull
    @Column(name = "idPuesto", nullable = false)
    private Integer idPuesto;

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Integer getIdPuesto() {
        return idPuesto;
    }

    public void setIdPuesto(Integer idPuesto) {
        this.idPuesto = idPuesto;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PostulacionId entity = (PostulacionId) o;
        return Objects.equals(this.idUsuario, entity.idUsuario) &&
                Objects.equals(this.idPuesto, entity.idPuesto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idUsuario, idPuesto);
    }
}