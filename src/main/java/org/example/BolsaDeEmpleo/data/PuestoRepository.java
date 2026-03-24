package org.example.BolsaDeEmpleo.data;

import org.example.BolsaDeEmpleo.logic.empresa.Puesto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PuestoRepository extends JpaRepository<Puesto, Integer> {
    // Los métodos CRUD se generan automáticamente
}
