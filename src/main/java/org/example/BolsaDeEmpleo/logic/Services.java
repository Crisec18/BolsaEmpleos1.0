package org.example.BolsaDeEmpleo.logic;
import org.example.BolsaDeEmpleo.data.EmpresaRepository;
import org.example.BolsaDeEmpleo.data.OferenteRepository;
import org.example.BolsaDeEmpleo.data.PuestoRepository;
import org.springframework.beans.factory.annotation.*;
import org.example.BolsaDeEmpleo.logic.empresa.*;
import org.example.BolsaDeEmpleo.logic.oferente.*;
import java.util.*;

// Servicio para manejar la lógica de negocio relacionada con empresas, puestos y oferentes
// y sobre todo para manejar las operaciones de registro, consulta y eliminación de datos en la base de datos.
@org.springframework.stereotype.Service("services")
public class Services {

    @Autowired
    private EmpresaRepository empresaRepository;

    @Autowired
    private PuestoRepository puestoRepository;

    @Autowired
    private OferenteRepository oferenteRepository;

    // ============ MÉTODOS PARA REGISTRAR EMPRESA ============
    public Empresa registrarEmpresa(Empresa empresa) {
        try {
            return empresaRepository.save(empresa);
        } catch (Exception e) {
            System.err.println("Error al registrar empresa: " + e.getMessage());
            return null;
        }
    }

    // ============ MÉTODOS PARA REGISTRAR PUESTO ============
    public Puesto registrarPuesto(Puesto puesto) {
        try {
            return puestoRepository.save(puesto);
        } catch (Exception e) {
            System.err.println("Error al registrar puesto: " + e.getMessage());
            return null;
        }
    }

    // ============ MÉTODOS PARA REGISTRAR OFERENTE ============
    public Oferente registrarOferente(Oferente oferente) {
        try {
            return oferenteRepository.save(oferente);
        } catch (Exception e) {
            System.err.println("Error al registrar oferente: " + e.getMessage());
            return null;
        }
    }

    // ============ MÉTODOS PARA OBTENER DATOS ============
    public List<Empresa> obtenerTodasLasEmpresas() {
        return empresaRepository.findAll();
    }

    public List<Puesto> obtenerTodosLosPuestos() {
        return puestoRepository.findAll();
    }

    public List<Oferente> obtenerTodosLosOferentes() {
        return oferenteRepository.findAll();
    }

    // ============ MÉTODOS PARA BUSCAR POR ID ============
    public Empresa buscarEmpresaPorId(Integer id) {
        return empresaRepository.findById(id).orElse(null);
    }

    public Puesto buscarPuestoPorId(Integer id) {
        return puestoRepository.findById(id).orElse(null);
    }

    public Oferente buscarOferentePorId(Integer id) {
        return oferenteRepository.findById(id).orElse(null);
    }

    // ============ MÉTODOS PARA ELIMINAR ============
    public boolean eliminarEmpresa(Integer id) {
        try {
            empresaRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            System.err.println("Error al eliminar empresa: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarPuesto(Integer id) {
        try {
            puestoRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            System.err.println("Error al eliminar puesto: " + e.getMessage());
            return false;
        }
    }

}
