package org.example.BolsaDeEmpleo.data;

import org.example.BolsaDeEmpleo.logic.oferente.Oferente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//este el que maneja o hace la conexion con la base de datos
@Repository
public interface OferenteRepository extends JpaRepository<Oferente, Integer> {
    // Los métodos CRUD se generan automáticamente
}
