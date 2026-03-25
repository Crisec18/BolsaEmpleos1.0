package org.example.BolsaDeEmpleo.data;

import org.example.BolsaDeEmpleo.logic.oferente.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    // Buscar usuario por correo y clave (login)
    Usuario findByCorreoAndClave(String correo, String clave);

    // Buscar por correo (opcional)
    Usuario findByCorreo(String correo);
}