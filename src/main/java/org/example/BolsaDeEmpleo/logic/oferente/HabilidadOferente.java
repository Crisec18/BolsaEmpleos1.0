package org.example.BolsaDeEmpleo.logic.oferente;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.example.BolsaDeEmpleo.logic.empresa.Caracteristica;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "habilidad_oferente")
public class HabilidadOferente {
    @EmbeddedId
    private HabilidadOferenteId id;

    @MapsId("idUsuario")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "idUsuario", nullable = false)
    private Oferente idUsuario;

    @MapsId("idCaracteristica")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "idCaracteristica", nullable = false)
    private Caracteristica idCaracteristica;

    @NotNull
    @Column(name = "nivel", nullable = false)
    private Integer nivel;

    public HabilidadOferenteId getId() {
        return id;
    }

    public void setId(HabilidadOferenteId id) {
        this.id = id;
    }

    public Oferente getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Oferente idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Caracteristica getIdCaracteristica() {
        return idCaracteristica;
    }

    public void setIdCaracteristica(Caracteristica idCaracteristica) {
        this.idCaracteristica = idCaracteristica;
    }

    public Integer getNivel() {
        return nivel;
    }

    public void setNivel(Integer nivel) {
        this.nivel = nivel;
    }

}