# 🗄️ REPOSITORIES - Cómo Spring guarda y recupera datos

## ¿Qué es un Repository?

Un **Repository** es una interfaz (clase especial) que Spring usa para acceder a la base de datos. Spring genera automáticamente toda la lógica SQL.

---

## 📝 Ejemplo: EmpresaRepository

```java
package org.example.BolsaDeEmpleo.logic.empresa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Integer> {
    // Solo heredamos de JpaRepository y ¡listo!
    // Spring genera automáticamente los métodos SQL
}
```

**Explicación:**
- `@Repository` - Le dice a Spring que es un repositorio
- `extends JpaRepository<Empresa, Integer>` - Hereda de JpaRepository:
  - `Empresa` = clase/tabla que maneja
  - `Integer` = tipo de dato del ID

---

## 🔧 Métodos que Spring genera automáticamente

### 1️⃣ GUARDAR (INSERT/UPDATE)
```java
// Guardar una empresa nueva o actualizar existente
Empresa empresa = new Empresa();
empresa.setNombre("Mi Empresa");
empresa.setTelefono("+123456789");

empresaRepository.save(empresa);
// SQL: INSERT INTO empresa (nombre, telefono) VALUES ('Mi Empresa', '+123456789')
// ó UPDATE empresa SET nombre='Mi Empresa' WHERE id=...
```

### 2️⃣ BUSCAR por ID (SELECT)
```java
// Buscar una empresa por su ID
Optional<Empresa> empresa = empresaRepository.findById(1);

if (empresa.isPresent()) {
    Empresa e = empresa.get();
    System.out.println(e.getNombre());
} else {
    System.out.println("Empresa no encontrada");
}
// SQL: SELECT * FROM empresa WHERE idUsuario = 1
```

### 3️⃣ OBTENER TODAS (SELECT ALL)
```java
// Obtener todas las empresas
List<Empresa> empresas = empresaRepository.findAll();

for (Empresa e : empresas) {
    System.out.println(e.getNombre());
}
// SQL: SELECT * FROM empresa
```

### 4️⃣ CONTAR registros (COUNT)
```java
// Contar cuántas empresas hay
long cantidad = empresaRepository.count();
System.out.println("Total empresas: " + cantidad);
// SQL: SELECT COUNT(*) FROM empresa
```

### 5️⃣ ELIMINAR por ID (DELETE)
```java
// Eliminar una empresa por ID
empresaRepository.deleteById(1);
// SQL: DELETE FROM empresa WHERE idUsuario = 1
```

### 6️⃣ ELIMINAR un objeto (DELETE)
```java
// Eliminar la empresa completa
Empresa empresa = empresaRepository.findById(1).get();
empresaRepository.delete(empresa);
// SQL: DELETE FROM empresa WHERE idUsuario = 1
```

### 7️⃣ VERIFICAR si existe (EXISTS)
```java
// Verificar si existe una empresa con ID 1
boolean existe = empresaRepository.existsById(1);
// SQL: SELECT EXISTS(SELECT 1 FROM empresa WHERE idUsuario = 1)
```

---

## 💡 Cómo se usa en Services.java

```java
@Service
public class Services {
    
    @Autowired
    private EmpresaRepository empresaRepository;

    // Registrar una nueva empresa
    public Empresa registrarEmpresa(Empresa empresa) {
        // Validar datos
        if (empresa.getNombre() == null) {
            throw new Exception("Nombre requerido");
        }
        
        // Guardar en BD (automático)
        return empresaRepository.save(empresa);
    }

    // Obtener todas las empresas
    public List<Empresa> obtenerTodasLasEmpresas() {
        return empresaRepository.findAll();
    }

    // Buscar por ID
    public Empresa buscarPorId(Integer id) {
        return empresaRepository.findById(id).orElse(null);
    }

    // Eliminar
    public boolean eliminarEmpresa(Integer id) {
        try {
            empresaRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
```

---

## 🔌 Cómo se usa en Controller.java

```java
@Controller
public class mainController {
    
    @Autowired
    private Services services;

    // Mostrar formulario
    @GetMapping("/crear-empresa")
    public String mostrarFormulario(Model model) {
        model.addAttribute("empresa", new Empresa());
        return "crear-empresa";
    }

    // Recibir datos del formulario
    @PostMapping("/registrar-empresa")
    public String registrarEmpresa(@ModelAttribute Empresa empresa) {
        // El Controller pasa los datos al Service
        services.registrarEmpresa(empresa);
        
        // Redirecciona a otra página
        return "redirect:/crear-empresa?success=true";
    }

    // Listar todas
    @GetMapping("/empresas")
    public String listarEmpresas(Model model) {
        model.addAttribute("empresas", services.obtenerTodasLasEmpresas());
        return "listar-empresas";
    }
}
```

---

## 🎯 Flujo completo: Registrar y mostrar una empresa

```
1. Usuario llena el form y presiona "Guardar"
   ↓
2. POST /registrar-empresa
   ↓
3. mainController.registrarEmpresa(empresa)
   ↓
4. Services.registrarEmpresa(empresa)
   ↓
5. empresaRepository.save(empresa)
   ↓
6. Spring genera: INSERT INTO empresa VALUES (...)
   ↓
7. MySQL guarda los datos
   ↓
8. Return redirect:/crear-empresa?success=true
```

---

## ⚙️ Componentes de un Repository

### @Repository
```java
@Repository  // ← Spring inyecta automáticamente
public interface EmpresaRepository extends JpaRepository<Empresa, Integer> {
    // ...
}
```

### Genéricos <T, ID>
```java
extends JpaRepository<Empresa, Integer>
                      ↑        ↑
                   Entidad   Tipo de ID
```

### Métodos heredados

| Método | SQL | Retorna |
|--------|-----|---------|
| `save(T)` | INSERT/UPDATE | T guardado |
| `findById(ID)` | SELECT BY ID | Optional<T> |
| `findAll()` | SELECT * | List<T> |
| `count()` | COUNT(*) | long |
| `existsById(ID)` | EXISTS | boolean |
| `deleteById(ID)` | DELETE BY ID | void |
| `delete(T)` | DELETE | void |

---

## 🔍 Spring Data JPA - La magia

Spring usa **JPA (Java Persistence API)** para:
1. **Leer** la anotación `@Entity` en la clase
2. **Mapear** la clase con la tabla de BD
3. **Generar** SQL automáticamente
4. **Ejecutar** las operaciones sin que escribas código SQL

```
Código Java → JPA → Hibernate → SQL → MySQL → BD
```

---

## ✨ Resumen

| Operación | Código | Resultado |
|-----------|--------|-----------|
| **Guardar** | `empresaRepository.save(empresa)` | INSERT/UPDATE |
| **Buscar 1** | `empresaRepository.findById(1)` | SELECT WHERE id=1 |
| **Buscar todo** | `empresaRepository.findAll()` | SELECT * |
| **Contar** | `empresaRepository.count()` | COUNT(*) |
| **Existe** | `empresaRepository.existsById(1)` | EXISTS |
| **Eliminar** | `empresaRepository.deleteById(1)` | DELETE |

¡Eso es todo! Spring se encarga de todo. 🚀
