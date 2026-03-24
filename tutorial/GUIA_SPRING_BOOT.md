# 🎯 GUÍA COMPLETA: Cómo funciona el registro de datos en Spring Boot

## 📊 Flujo de datos (Arquitectura en capas)

```
┌─────────────────────┐
│   HTML FORM (View)  │  ← Usuario llena el formulario
└──────────┬──────────┘
           │ (POST request)
┌──────────▼──────────────────────┐
│  mainController (Controller)    │  ← Recibe los datos del form
│  @PostMapping("/registrar-*")   │
└──────────┬──────────────────────┘
           │ (Crea objeto)
┌──────────▼──────────────────────┐
│  Services (Service/Lógica)      │  ← Valida y procesa
│  registrarEmpresa()             │
│  registrarPuesto()              │
└──────────┬──────────────────────┘
           │ (Llama save())
┌──────────▼──────────────────────┐
│  *Repository (Repositorio)      │  ← Acceso a BD
│  EmpresaRepository              │
│  PuestoRepository               │
└──────────┬──────────────────────┘
           │ (JPA/Hibernate)
┌──────────▼──────────────────────┐
│  MySQL - base_bolsa_empleo      │  ← Guarda en la BD
│  (Tablas: empresa, puesto, etc) │
└─────────────────────────────────┘
```

---

## 🗂️ Componentes en tu proyecto

### 1️⃣ **ENTIDADES (Models/Datos)**
Ubicación: `src/main/java/org/example/BolsaDeEmpleo/logic/`

- **Empresa.java** → Define tabla "empresa"
- **Puesto.java** → Define tabla "puesto"
- **Oferente.java** → Define tabla "oferente"
- **Usuario.java** → Define tabla "usuario"

La anotación `@Entity` le dice a Spring que esta clase representa una tabla en BD.

**Ejemplo de Empresa:**
```java
@Entity
@Table(name = "empresa")
public class Empresa {
    @Id
    private Integer id;
    
    @Column(name = "nombre")
    private String nombre;
    
    // getters y setters...
}
```

---

### 2️⃣ **REPOSITORIES (Acceso a Datos)**
Ubicación: `src/main/java/org/example/BolsaDeEmpleo/logic/`

**Archivos creados:**
- `EmpresaRepository.java`
- `PuestoRepository.java`
- `OferenteRepository.java`

Heredan de `JpaRepository<T, ID>` y Spring genera automáticamente:
- `save(T)` → Guardar/Actualizar
- `findById(ID)` → Buscar por ID
- `findAll()` → Obtener todos
- `delete(T)` → Eliminar
- `deleteById(ID)` → Eliminar por ID

**Ejemplo:**
```java
@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Integer> {
    // No necesitas escribir implementación, Spring la crea automáticamente
}
```

---

### 3️⃣ **SERVICES (Lógica de Negocio)**
Ubicación: `src/main/java/org/example/BolsaDeEmpleo/logic/Services.java`

Aquí escribes la lógica:
```java
@Service
public class Services {
    @Autowired
    private EmpresaRepository empresaRepository;
    
    public Empresa registrarEmpresa(Empresa empresa) {
        // Aquí puedes hacer validaciones
        if (empresa.getNombre() == null) {
            throw new Exception("El nombre es obligatorio");
        }
        // Luego guardas
        return empresaRepository.save(empresa);
    }
}
```

---

### 4️⃣ **CONTROLLERS (Recibe Peticiones HTTP)**
Ubicación: `src/main/java/org/example/BolsaDeEmpleo/controller/mainController.java`

Conecta HTML con Service:
```java
@Controller
public class mainController {
    @Autowired
    private Services services;
    
    @PostMapping("/registrar-empresa")
    public String registrarEmpresa(@ModelAttribute Empresa empresa) {
        services.registrarEmpresa(empresa);
        return "redirect:/crear-empresa?success=true";
    }
}
```

---

## 🔄 Ejemplo completo: Registrar una Empresa

### **Paso 1: HTML Form (crear-empresa.html)**
```html
<form method="POST" action="/registrar-empresa">
    <input type="text" name="nombre" placeholder="Nombre de empresa" required>
    <input type="email" name="email" placeholder="Email" required>
    <input type="text" name="telefono" placeholder="Teléfono" required>
    <textarea name="descripcion" placeholder="Descripción"></textarea>
    <button type="submit">Registrar Empresa</button>
</form>
```

### **Paso 2: Controller recibe el POST**
```java
@PostMapping("/registrar-empresa")
public String registrarEmpresa(@ModelAttribute Empresa empresa) {
    // @ModelAttribute crea objeto Empresa con los datos del form
    services.registrarEmpresa(empresa);
    return "redirect:/crear-empresa?success=true";
}
```

### **Paso 3: Service procesa y guarda**
```java
public Empresa registrarEmpresa(Empresa empresa) {
    return empresaRepository.save(empresa); // Guarda en BD
}
```

### **Paso 4: Repository guarda en BD**
```java
public interface EmpresaRepository extends JpaRepository<Empresa, Integer> {
    // Spring ejecuta: INSERT INTO empresa (nombre, email, telefono, descripcion) 
    //                VALUES (?, ?, ?, ?)
}
```

### **Paso 5: MySQL guarda los datos**
```sql
INSERT INTO empresa (nombre, email, telefono, descripcion) 
VALUES ('Mi Empresa', 'info@empresa.com', '1234567890', 'Descripción...');
```

---

## 📝 Anotaciones importantes

| Anotación | Dónde | Qué hace |
|-----------|-------|----------|
| `@Entity` | Clase entidad | Indica que es una tabla BD |
| `@Table(name="")` | Clase entidad | Especifica nombre de tabla |
| `@Id` | Campo de entidad | Define la clave primaria |
| `@Column(name="")` | Campo de entidad | Especifica nombre de columna |
| `@Repository` | Interfaz Repository | Spring la inyecta automáticamente |
| `@Service` | Clase Service | Contiene lógica de negocio |
| `@Controller` | Clase Controller | Maneja peticiones HTTP |
| `@Autowired` | Campos/Métodos | Inyecta dependencias |
| `@PostMapping()` | Método Controller | Mapea peticiones POST |
| `@GetMapping()` | Método Controller | Mapea peticiones GET |
| `@ModelAttribute` | Parámetro método | Crea objeto desde form |

---

## 🧪 Prueba rápida en el navegador

1. **Registrar empresa:** `http://localhost:8080/crear-empresa`
2. **Buscar puestos:** `http://localhost:8080/buscar-puestos`
3. **Crear puesto:** `http://localhost:8080/crear-puesto`

---

## 🔐 Base de datos - Configuración

Tu `application.properties` ya está configurado:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/base_bolsa_empleo
spring.datasource.username=root
spring.datasource.password=8888sms
spring.jpa.hibernate.ddl-auto=update
```

**¿Está conectada?** Sí, pero necesitas:
1. ✅ MySQL corriendo
2. ✅ Base de datos `base_bolsa_empleo` creada
3. ✅ Tablas creadas (desde el SQL que tienes en `src/main/resources/db/base_bolsa_empleo.sql`)

---

## 💡 Próximos pasos

Para cada nueva funcionalidad (registrar usuarios, postulaciones, etc.):

1. Crea la **Entidad** (si no existe)
2. Crea el **Repository** (heredando de JpaRepository)
3. Agrega método en **Services**
4. Agrega método en **Controller** (@PostMapping o @GetMapping)
5. Crea el **HTML Form** en templates/static

¡Así es como funciona Spring Boot! 🚀
