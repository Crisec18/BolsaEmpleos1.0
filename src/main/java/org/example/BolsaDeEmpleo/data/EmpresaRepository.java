package org.example.BolsaDeEmpleo.data;

import org.example.BolsaDeEmpleo.logic.empresa.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Integer> {
    //estos son los metodos de manejo que se generan automáticamente:
    // Los métodos CRUD
    // - save(Empresa) - Guardar/Actualizar
    // - findById(Integer) - Buscar por ID
    // - findAll() - Obtener todas
    // - delete(Empresa) - Eliminar
}
