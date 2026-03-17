package org.example.BolsaDeEmpleo.logic;
import org.springframework.beans.factory.annotation.*;

@org.springframework.stereotype.Service("services")
public class Services {
    @Autowired
    private Oferente oferente;

    public Iterable<Oferente> getAllClientes(){
        return oferente.getAllClientes();
    }
}
