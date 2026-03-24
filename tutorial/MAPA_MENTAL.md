# 🧠 MAPA MENTAL: Spring Boot y tu aplicación

## 🎯 ENTIDADES (Models - Define QUÉ se guarda)

```
                            ┌─────────────────┐
                            │    @Entity      │
                            │   Usuario       │
                            │                 │
                            │ - id (PK)       │
                            │ - correo        │
                            │ - clave         │
                            └────────┬────────┘
                                     │
                    ┌────────────────┼────────────────┐
                    │                │                │
                    ▼                ▼                ▼
              ┌─────────────┐  ┌─────────────┐  ┌──────────────┐
              │  @Entity    │  │  @Entity    │  │  @Entity     │
              │  Empresa    │  │  Oferente   │  │  ...otros    │
              │             │  │             │  │              │
              │ - idUsuario │  │ - idUsuario │  │              │
              │ - nombre    │  │ - nombre    │  │              │
              │ - teléfono  │  │ - teléfono  │  │              │
              │ - descripción
              └─────────────┘  └─────────────┘  └──────────────┘
```

---

## 📊 REPOSITORIES (DAO - Cómo se accede)

```
┌──────────────────────────────────────────────────────────┐
│  Repository = Puente entre Aplicación y Base de Datos   │
└──────────────────────────────────────────────────────────┘

                    ┌────────────────────────────┐
                    │   @Repository              │
                    │   Interface                │
                    │ extends JpaRepository       │
                    └────────────┬───────────────┘
                                 │
                 ┌───────────────┼───────────────┐
                 │               │               │
                 ▼               ▼               ▼
        ┌──────────────┐ ┌──────────────┐ ┌──────────────┐
        │ Empresa      │ │ Puesto       │ │ Oferente     │
        │ Repository   │ │ Repository   │ │ Repository   │
        ├──────────────┤ ├──────────────┤ ├──────────────┤
        │ save()       │ │ save()       │ │ save()       │
        │ findById()   │ │ findById()   │ │ findById()   │
        │ findAll()    │ │ findAll()    │ │ findAll()    │
        │ delete()     │ │ delete()     │ │ delete()     │
        │ count()      │ │ count()      │ │ count()      │
        └──────────────┘ └──────────────┘ └──────────────┘

        Métodos AUTOMÁTICOS generados por Spring
```

---

## ⚙️ SERVICES (Business Logic - QUÉ se hace)

```
                    ┌────────────────────────────┐
                    │     @Service               │
                    │     Services.java          │
                    └────────────┬───────────────┘
                                 │
         ┌───────────────────────┼───────────────────────┐
         │                       │                       │
         ▼                       ▼                       ▼
    Registrar               Obtener               Buscar
    
    registrar           obtenerTodas          buscarPorId()
    Empresa()           Empresas()
                                            
    registrar           obtenerTodos         buscarPorId()
    Puesto()            Puestos()
    
    registrar           obtenerTodos         buscarPorId()
    Oferente()          Oferentes()

    ├─ Validación de datos
    ├─ Lógica de negocio
    └─ Llamar al Repository para guardar
```

---

## 🌐 CONTROLLERS (HTTP Endpoints - CÓMO se recibe)

```
                    ┌────────────────────────────┐
                    │     @Controller            │
                    │  mainController.java       │
                    └────────────┬───────────────┘
                                 │
         ┌───────────────────────┼───────────────────────┐
         │                       │                       │
         ▼ GET                   ▼ POST                  ▼ GET
    
    /crear-empresa          /registrar-empresa    /buscar-puestos
    → Muestra form          → Recibe datos        → Lista puestos
    
    /crear-puesto           /registrar-puesto     /buscar-empresas
    → Muestra form          → Recibe datos        → Lista empresas
                            
                            /registrar-oferente
                            → Recibe datos
    
    @GetMapping: Mostrar
    @PostMapping: Guardar
    @ModelAttribute: Crea objeto desde form
```

---

## 🗄️ DATABASE (BD - DÓNDE se guarda)

```
                    ┌──────────────────────────┐
                    │  MySQL - localhost:3306  │
                    │  base_bolsa_empleo       │
                    └────────────┬─────────────┘
                                 │
         ┌───────────────────────┼───────────────────────┐
         │                       │                       │
         ▼                       ▼                       ▼
    ┌──────────────┐       ┌──────────────┐       ┌──────────────┐
    │   usuario    │       │   empresa    │       │   puesto     │
    ├──────────────┤       ├──────────────┤       ├──────────────┤
    │ idUsuario(PK)│       │ idUsuario(PK)│       │ idPuesto(PK) │
    │ correo       │       │ nombre       │       │ idEmpresa(FK)│
    │ clave        │       │ teléfono     │       │ descripcion  │
    │              │       │ descripción  │       │ salario      │
    └──────────────┘       └──────────────┘       └──────────────┘
                                                   
                           ... más tablas
```

---

## 🔄 CICLO COMPLETO

```
┌────────────────────────────────────────────────────────────┐
│                   USUARIO EN NAVEGADOR                    │
└─────────────────────────────┬──────────────────────────────┘
                              │
                     1️⃣ GET /crear-empresa
                              │
┌─────────────────────────────▼──────────────────────────────┐
│                   CONTROLLER (Mostrar)                     │
│  @GetMapping("/crear-empresa")                            │
│  → return "crear-empresa.html"                            │
└─────────────────────────────┬──────────────────────────────┘
                              │
                     2️⃣ HTML Form cargado
                              │
┌─────────────────────────────▼──────────────────────────────┐
│                    USUARIO LLENA FORM                      │
│  ┌─────────────────────────────────────┐                  │
│  │ Nombre: Tech Solutions SAS          │                  │
│  │ Teléfono: +57 1 123456789           │                  │
│  │ Localización: Bogotá                │                  │
│  │ Descripción: Empresa de tecnología  │                  │
│  │ [ Registrar Empresa ]               │                  │
│  └─────────────────────────────────────┘                  │
└─────────────────────────────┬──────────────────────────────┘
                              │
                     3️⃣ POST /registrar-empresa + datos
                              │
┌─────────────────────────────▼──────────────────────────────┐
│              CONTROLLER (Recibir)                          │
│  @PostMapping("/registrar-empresa")                       │
│  @ModelAttribute Empresa empresa                          │
│  → Crea: Empresa { nombre: "...", telefono: "...", ... }  │
│  → Llama: services.registrarEmpresa(empresa)              │
└─────────────────────────────┬──────────────────────────────┘
                              │
                     4️⃣ services.registrar()
                              │
┌─────────────────────────────▼──────────────────────────────┐
│              SERVICE (Procesar)                            │
│  public Empresa registrarEmpresa(Empresa e) {              │
│    // Validaciones                                         │
│    if (e.getNombre() == null) ...                          │
│    // Guardar                                              │
│    return empresaRepository.save(e);                       │
│  }                                                         │
└─────────────────────────────┬──────────────────────────────┘
                              │
                     5️⃣ repository.save()
                              │
┌─────────────────────────────▼──────────────────────────────┐
│         REPOSITORY (Acceso BD - Automático)               │
│  Spring genera:                                           │
│  INSERT INTO empresa (nombre, telefono, ...)              │
│  VALUES ('Tech Solutions SAS', '+57 1 123456789', ...)    │
└─────────────────────────────┬──────────────────────────────┘
                              │
                     6️⃣ JDBC → MySQL
                              │
┌─────────────────────────────▼──────────────────────────────┐
│              MYSQL (Guardar)                              │
│  base_bolsa_empleo → tabla empresa                        │
│                                                           │
│  | idUsuario | nombre              | telefono      |     │
│  |-----------|---------------------|-----------    |     │
│  | 1         | Tech Solutions SAS  | +57 1 123... |     │
│  |-----------|---------------------|-----------    |     │
└─────────────────────────────┬──────────────────────────────┘
                              │
                     7️⃣ Respuesta 302 Redirect
                              │
┌─────────────────────────────▼──────────────────────────────┐
│              CONTROLLER (Responder)                        │
│  return "redirect:/crear-empresa?success=true"            │
└─────────────────────────────┬──────────────────────────────┘
                              │
                     8️⃣ Navegador redirecciona
                              │
┌─────────────────────────────▼──────────────────────────────┐
│              JAVASCRIPT (Mostrar)                          │
│  if (urlParams.get('success') === 'true') {               │
│    mostrarMensaje("✅ ¡Éxito!");                          │
│  }                                                        │
└─────────────────────────────┬──────────────────────────────┘
                              │
┌─────────────────────────────▼──────────────────────────────┐
│              USUARIO VE:                                  │
│  ✅ ¡Empresa registrada exitosamente!                   │
└─────────────────────────────┬──────────────────────────────┘
                              │
              9️⃣ SELECT * FROM empresa
              → Datos guardados correctamente ✅
```

---

## 🎯 PATRONES

### CRUD Completo

```
CREATE (Crear)
├─ GET /crear-empresa → Controller.mostrarForm()
├─ POST /registrar-empresa → Controller.registrar()
├─ Services.registrarEmpresa()
├─ EmpresaRepository.save()
└─ MySQL: INSERT INTO

READ (Leer)
├─ GET /empresas → Controller.listar()
├─ Services.obtenerTodasLasEmpresas()
├─ EmpresaRepository.findAll()
└─ MySQL: SELECT *

UPDATE (Actualizar)
├─ GET /editar-empresa/1 → Controller.mostrarEditar()
├─ POST /actualizar-empresa → Controller.actualizar()
├─ Services.actualizarEmpresa()
├─ EmpresaRepository.save() (si existe ID, hace UPDATE)
└─ MySQL: UPDATE

DELETE (Eliminar)
├─ GET /eliminar-empresa/1 → Controller.eliminar()
├─ Services.eliminarEmpresa()
├─ EmpresaRepository.deleteById()
└─ MySQL: DELETE
```

---

## 📍 UBICACIÓN DE ARCHIVOS

```
Prueba/
│
├─ CONTROLLERS
│  └─ mainController.java
│     ├─ @GetMapping("/crear-empresa")
│     ├─ @PostMapping("/registrar-empresa")
│     ├─ @GetMapping("/buscar-puestos")
│     └─ ... más endpoints
│
├─ SERVICES
│  └─ Services.java
│     ├─ registrarEmpresa()
│     ├─ registrarPuesto()
│     ├─ obtenerTodosLosPuestos()
│     └─ ... más métodos
│
├─ REPOSITORIES
│  ├─ EmpresaRepository.java
│  ├─ PuestoRepository.java
│  └─ OferenteRepository.java
│
├─ ENTITIES
│  ├─ Empresa.java
│  ├─ Puesto.java
│  ├─ Oferente.java
│  └─ Usuario.java
│
├─ TEMPLATES (HTML)
│  ├─ crear-empresa.html
│  ├─ crear-puesto.html
│  └─ ... más templates
│
└─ CONFIG
   └─ application.properties
      ├─ spring.datasource.url
      ├─ spring.datasource.username
      ├─ spring.datasource.password
      └─ spring.jpa.hibernate.ddl-auto
```

---

## 🎓 RESUMEN CONCEPTUAL

```
                            ARQUITECTURA 4 CAPAS

    ┌──────────────────────────────────────────────────┐
    │ PRESENTATION LAYER (Presentación)                │
    │ ├─ HTML (Templates/Static)                       │
    │ ├─ CSS (Estilos)                                 │
    │ └─ JavaScript (Interactividad)                   │
    └──────────────────────────────────────────────────┘
                          ▲
                          │
                          │ HTTP Request/Response
                          │
                          ▼
    ┌──────────────────────────────────────────────────┐
    │ CONTROLLER LAYER (Controlador)                   │
    │ ├─ @GetMapping (mostrar)                         │
    │ └─ @PostMapping (guardar)                        │
    └──────────────────────────────────────────────────┘
                          ▲
                          │
                          │ Llamadas de métodos
                          │
                          ▼
    ┌──────────────────────────────────────────────────┐
    │ SERVICE LAYER (Servicios/Lógica)                 │
    │ ├─ Validación de datos                           │
    │ ├─ Reglas de negocio                             │
    │ └─ Procesamiento                                 │
    └──────────────────────────────────────────────────┘
                          ▲
                          │
                          │ SQL Queries
                          │
                          ▼
    ┌──────────────────────────────────────────────────┐
    │ REPOSITORY LAYER (Acceso a Datos)                │
    │ ├─ JpaRepository (CRUD automático)               │
    │ ├─ Generar SQL                                   │
    │ └─ Comunicarse con BD                            │
    └──────────────────────────────────────────────────┘
                          ▲
                          │
                          │ JDBC/MySQL
                          │
                          ▼
    ┌──────────────────────────────────────────────────┐
    │ DATABASE LAYER (Base de Datos)                   │
    │ ├─ MySQL Server                                  │
    │ ├─ Tablas (empresa, puesto, oferente, etc.)     │
    │ └─ Datos persistidos                             │
    └──────────────────────────────────────────────────┘
```

---

## 💡 REGLA DE ORO

```
┌─────────────────────────────────────────────────────────┐
│                   REGLA DE ORO                         │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  "Cada capa tiene una responsabilidad específica"      │
│                                                         │
│  • Controller: Recibir peticiones                      │
│  • Service: Lógica de negocio                          │
│  • Repository: Acceso a BD                             │
│  • Entity: Definir estructura                          │
│                                                         │
│  NO mezclar responsabilidades                          │
│  NO escribir SQL en Controller                         │
│  NO hacer lógica en Entity                             │
│                                                         │
└─────────────────────────────────────────────────────────┘
```

---

## ✅ CONCLUSIÓN

Ahora entiendes:
- ✅ Cómo se conectan todas las capas
- ✅ Por qué Spring es tan poderoso
- ✅ Cómo fluyen los datos
- ✅ Dónde va cada código

¡Eres experto en arquitectura Spring Boot! 🚀
