# 📦 ESTRUCTURA COMPLETA DEL PROYECTO SPRING BOOT

## 🏗️ Arquitectura de 4 capas

```
┌─────────────────────────────────────┐
│ PRESENTATION LAYER (Presentación)   │
│ HTML, CSS, JavaScript                │
│ (vistas en templates/ o static/)     │
└────────────────┬────────────────────┘
                 │
┌────────────────▼────────────────────┐
│ CONTROLLER LAYER (Controlador)      │
│ Recibe peticiones HTTP               │
│ Rutea a Services                     │
│ (mainController.java)                │
└────────────────┬────────────────────┘
                 │
┌────────────────▼────────────────────┐
│ SERVICE LAYER (Servicios/Lógica)    │
│ Valida datos                         │
│ Procesa información                  │
│ (Services.java)                      │
└────────────────┬────────────────────┘
                 │
┌────────────────▼────────────────────┐
│ REPOSITORY LAYER (Repositorios)     │
│ Acceso a datos                       │
│ Operaciones CRUD                     │
│ (*Repository.java)                   │
└────────────────┬────────────────────┘
                 │
┌────────────────▼────────────────────┐
│ DATABASE LAYER (Base de Datos)      │
│ MySQL                                │
│ base_bolsa_empleo                    │
└─────────────────────────────────────┘
```

---

## 📂 Estructura de carpetas

```
Prueba/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/example/BolsaDeEmpleo/
│   │   │       ├── PruebaApplication.java          ← Punto de entrada
│   │   │       │
│   │   │       ├── controller/
│   │   │       │   └── mainController.java         ← CONTROLADORES
│   │   │       │
│   │   │       ├── logic/
│   │   │       │   ├── Services.java               ← SERVICIOS
│   │   │       │   ├── Postulacion.java            ← ENTIDAD
│   │   │       │   ├── PostulacionId.java          ← CLAVE COMPUESTA
│   │   │       │   │
│   │   │       │   ├── empresa/                    ← Módulo Empresas
│   │   │       │   │   ├── Empresa.java            ← ENTIDAD
│   │   │       │   │   ├── EmpresaRepository.java  ← REPOSITORY (NUEVO)
│   │   │       │   │   ├── Puesto.java             ← ENTIDAD
│   │   │       │   │   ├── PuestoRepository.java   ← REPOSITORY (NUEVO)
│   │   │       │   │   ├── Caracteristica.java     ← ENTIDAD
│   │   │       │   │   ├── RequisitoPuesto.java    ← ENTIDAD
│   │   │       │   │   └── RequisitoPuestoId.java  ← CLAVE COMPUESTA
│   │   │       │   │
│   │   │       │   └── oferente/                   ← Módulo Oferentes
│   │   │       │       ├── Oferente.java           ← ENTIDAD
│   │   │       │       ├── OferenteRepository.java ← REPOSITORY (NUEVO)
│   │   │       │       ├── Usuario.java            ← ENTIDAD
│   │   │       │       ├── Cv.java                 ← ENTIDAD
│   │   │       │       ├── HabilidadOferente.java  ← ENTIDAD
│   │   │       │       └── HabilidadOferenteId.java ← CLAVE COMPUESTA
│   │   │       │
│   │   │       ├── data/
│   │   │       │   ├── Cliente.java
│   │   │       │   └── puestos.java
│   │   │       │
│   │   │       └── presentation/
│   │   │           (Aquí irían DTO si los necesitas)
│   │   │
│   │   └── resources/
│   │       ├── application.properties               ← CONFIG DE BD
│   │       ├── static/                              ← HTML, CSS público
│   │       │   ├── BuscaPuestos.html
│   │       │   ├── Css/
│   │       │   │   └── Principal.css
│   │       │   ├── login/
│   │       │   │   ├── LoginEmpresa.html
│   │       │   │   └── LoginUsuario.html
│   │       │   └── principal/
│   │       │       └── index.html
│   │       ├── templates/                           ← HTML con Thymeleaf
│   │       │   ├── crear-empresa.html   (NUEVO)
│   │       │   ├── crear-puesto.html    (NUEVO)
│   │       │   └── ...más templates...
│   │       └── db/
│   │           └── base_bolsa_empleo.sql            ← SCRIPT BD
│   │
│   └── test/
│       └── java/
│           └── org/example/BolsaDeEmpleo/
│               └── PruebaApplicationTests.java
│
├── pom.xml                                          ← DEPENDENCIAS MAVEN
├── mvnw / mvnw.cmd                                  ← Maven wrapper
│
└── DOCUMENTACIÓN (Nuevos archivos)
    ├── GUIA_SPRING_BOOT.md
    ├── DONDE_SE_GUARDAN_DATOS.md
    ├── REPOSITORIES_EXPLICACION.md
    └── ESTRUCTURA_PROYECTO.md (este archivo)
```

---

## 🔄 Flujos de datos según operación

### ➕ CREAR (registrar nuevo)

```
HTML Form 
  ↓ (POST /registrar-empresa)
Controller (@PostMapping)
  ↓ services.registrarEmpresa(empresa)
Services (validación)
  ↓ empresaRepository.save(empresa)
Repository
  ↓ INSERT INTO empresa
MySQL
  ↓ ✅ Empresa guardada
Controller redirecciona (success=true)
```

**Archivos involucrados:**
- `crear-empresa.html` - Formulario
- `mainController.java` - Mapea POST
- `Services.java` - Valida
- `EmpresaRepository.java` - Accesa BD
- `application.properties` - Configuración BD

---

### 📖 LEER (obtener datos)

```
URL /empresas (GET)
  ↓
Controller (@GetMapping)
  ↓ services.obtenerTodasLasEmpresas()
Services
  ↓ empresaRepository.findAll()
Repository
  ↓ SELECT * FROM empresa
MySQL
  ↓ Retorna List<Empresa>
Controller pasa a vista
  ↓ model.addAttribute("empresas", lista)
Thymeleaf renderiza HTML
  ↓ ✅ Página con datos mostrados
```

---

### ✏️ ACTUALIZAR (modificar)

```
HTML Form (con datos existentes)
  ↓ (POST /actualizar-empresa)
Controller
  ↓ services.actualizarEmpresa(empresa)
Services
  ↓ empresaRepository.save(empresa_modificada)
Repository (detecta que ya existe por ID)
  ↓ UPDATE empresa SET ...
MySQL
  ↓ ✅ Empresa actualizada
```

---

### 🗑️ ELIMINAR

```
URL /eliminar-empresa/1
  ↓
Controller (@GetMapping)
  ↓ services.eliminarEmpresa(1)
Services
  ↓ empresaRepository.deleteById(1)
Repository
  ↓ DELETE FROM empresa WHERE id=1
MySQL
  ↓ ✅ Empresa eliminada
Controller redirecciona
```

---

## 🎯 Dónde agregar cada cosa

### Si quieres agregar CRUD para Usuarios

1. **Entidad ya existe:** `Usuario.java`
2. **Crear Repository:**
   ```java
   package org.example.BolsaDeEmpleo.logic.oferente;
   
   @Repository
   public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
   }
   ```
3. **Agregar en Services.java:**
   ```java
   @Autowired
   private UsuarioRepository usuarioRepository;
   
   public Usuario registrarUsuario(Usuario usuario) {
       return usuarioRepository.save(usuario);
   }
   ```
4. **Agregar en mainController.java:**
   ```java
   @PostMapping("/registrar-usuario")
   public String registrarUsuario(@ModelAttribute Usuario usuario) {
       services.registrarUsuario(usuario);
       return "redirect:/...";
   }
   ```
5. **Crear HTML:** `registro-usuario.html`

---

## 🔌 Conexión a BD - application.properties

```properties
# Configuración de la BD
spring.datasource.url=jdbc:mysql://localhost:3306/base_bolsa_empleo
spring.datasource.username=root
spring.datasource.password=8888sms
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
```

**¿Qué significa cada línea?**
- `url` - Dónde está MySQL y cuál BD
- `username/password` - Credenciales
- `ddl-auto=update` - Crea/actualiza tablas automáticamente

---

## 📝 Anotaciones principales

### En Entidades
```java
@Entity                           // Es una tabla
@Table(name = "empresa")         // Nombre de tabla
@Id                              // Clave primaria
@Column(name = "nombre")         // Nombre de columna
@ManyToOne                       // Relación muchos a uno
@OneToMany                       // Relación uno a muchos
@GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-increment
```

### En Repositories
```java
@Repository                      // Es un repositorio
extends JpaRepository<T, ID>    // Hereda métodos CRUD
```

### En Services
```java
@Service                         // Es un servicio
@Autowired                       // Inyecta dependencias
```

### En Controllers
```java
@Controller                      // Es un controlador
@PostMapping("/ruta")           // Mapea peticiones POST
@GetMapping("/ruta")            // Mapea peticiones GET
@ModelAttribute                  // Convierte form a objeto
Model model                      // Pasa datos a vista
```

---

## 🚀 Flujo de inicio de la aplicación

```
1. Ejecutas: mvn spring-boot:run
   ↓
2. Spring busca @SpringBootApplication
   ↓
3. Spring escanea @Component, @Service, @Repository, @Controller
   ↓
4. Spring crea instancias y las inyecta (@Autowired)
   ↓
5. Hibernate lee @Entity y crea tablas (ddl-auto=update)
   ↓
6. Spring Boot inicia servidor en puerto 8080
   ↓
7. Aplicación lista en http://localhost:8080
   ↓
8. Las peticiones van a los @Controller
   ↓
9. Los Controllers llaman a @Service
   ↓
10. Los Services usan @Repository
    ↓
11. Los Repositories acceden a MySQL
```

---

## 💡 Checklist: Lo que necesitas para agregar una nueva funcionalidad

- [ ] Entidad creada (@Entity)
- [ ] Repository creado (JpaRepository)
- [ ] Método en Services
- [ ] Endpoint en Controller (@PostMapping/@GetMapping)
- [ ] HTML Form en templates/static
- [ ] application.properties configurado
- [ ] Tabla existe en BD (o dejar que Hibernate la cree)

¡Listo! Ya entiendes cómo funciona Spring Boot 🎉
