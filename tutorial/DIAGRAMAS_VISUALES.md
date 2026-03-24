# 🎨 DIAGRAMA VISUAL - Cómo funciona tu aplicación

## 1️⃣ DIAGRAMA GENERAL (Todas las capas)

```
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
┃              NAVEGADOR WEB (Cliente)                      ┃
┃  http://localhost:8080/crear-empresa                      ┃
┗━━━━━━━━━━━━━━┳━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛
               │
               │ GET /crear-empresa
               ▼
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
┃        SPRING BOOT - SERVIDOR (Localhost:8080)           ┃
┃                                                            ┃
┃  ┌─────────────────────────────────────────────────────┐  ┃
┃  │ 📌 CONTROLLER (mainController.java)                 │  ┃
┃  │                                                      │  ┃
┃  │ @GetMapping("/crear-empresa")                       │  ┃
┃  │ public String mostrarCrearEmpresa() {               │  ┃
┃  │   return "crear-empresa.html";                      │  ┃
┃  │ }                                                    │  ┃
┃  └─────────────────────────────────────────────────────┘  ┃
┃                         │                                  ┃
┃                         │ return HTML                      ┃
┃                         ▼                                  ┃
┃  ┌─────────────────────────────────────────────────────┐  ┃
┃  │ 📄 HTML TEMPLATE (crear-empresa.html)               │  ┃
┃  │                                                      │  ┃
┃  │ <form method="POST" action="/registrar-empresa">   │  ┃
┃  │   <input name="nombre">                             │  ┃
┃  │   <input name="telefono">                           │  ┃
┃  │   <textarea name="descripcion">                     │  ┃
┃  │   <button>Guardar</button>                          │  ┃
┃  │ </form>                                              │  ┃
┃  └─────────────────────────────────────────────────────┘  ┃
┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛
               │
               │ POST /registrar-empresa + datos del form
               ▼
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
┃        SPRING BOOT - SERVIDOR (Procesamiento)            ┃
┃                                                            ┃
┃  ┌─────────────────────────────────────────────────────┐  ┃
┃  │ 📌 CONTROLLER (@PostMapping)                        │  ┃
┃  │                                                      │  ┃
┃  │ @PostMapping("/registrar-empresa")                  │  ┃
┃  │ public String registrarEmpresa(                     │  ┃
┃  │     @ModelAttribute Empresa empresa) {              │  ┃
┃  │   services.registrarEmpresa(empresa);               │  ┃
┃  │   return "redirect:/crear-empresa?success=true";    │  ┃
┃  │ }                                                    │  ┃
┃  │                                                      │  ┃
┃  │ → Crea objeto Empresa con datos del form            │  ┃
┃  │ → Llama al Service                                  │  ┃
┃  └──────────┬──────────────────────────────────────────┘  ┃
┃             │                                              ┃
┃             │ registrarEmpresa(empresa)                    ┃
┃             ▼                                              ┃
┃  ┌─────────────────────────────────────────────────────┐  ┃
┃  │ ⚙️  SERVICE (Services.java)                          │  ┃
┃  │                                                      │  ┃
┃  │ public Empresa registrarEmpresa(Empresa e) {        │  ┃
┃  │   // Validaciones                                   │  ┃
┃  │   if (e.getNombre() == null) {                      │  ┃
┃  │     throw new Exception("Nombre requerido");        │  ┃
┃  │   }                                                  │  ┃
┃  │   // Guardar                                        │  ┃
┃  │   return empresaRepository.save(e);                 │  ┃
┃  │ }                                                    │  ┃
┃  └──────────┬──────────────────────────────────────────┘  ┃
┃             │                                              ┃
┃             │ save(empresa)                                ┃
┃             ▼                                              ┃
┃  ┌─────────────────────────────────────────────────────┐  ┃
┃  │ 🗄️ REPOSITORY (EmpresaRepository.java)              │  ┃
┃  │                                                      │  ┃
┃  │ @Repository                                         │  ┃
┃  │ public interface EmpresaRepository                  │  ┃
┃  │   extends JpaRepository<Empresa, Integer> {         │  ┃
┃  │ }                                                    │  ┃
┃  │                                                      │  ┃
┃  │ → Spring genera SQL automáticamente                 │  ┃
┃  │ → INSERT INTO empresa (nombre, telefono...)         │  ┃
┃  └──────────┬──────────────────────────────────────────┘  ┃
┃             │                                              ┃
┃             │ Query SQL                                    ┃
┃             ▼                                              ┃
┃  ┌─────────────────────────────────────────────────────┐  ┃
┃  │ 💾 HIBERNATE (ORM - Object Relational Mapping)      │  ┃
┃  │                                                      │  ┃
┃  │ INSERT INTO empresa                                 │  ┃
┃  │ (nombre, localizacion, telefono, descripcion)       │  ┃
┃  │ VALUES (?, ?, ?, ?)                                 │  ┃
┃  └──────────┬──────────────────────────────────────────┘  ┃
┗━━━━━━━━━━━━━┿━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛
               │
               │ JDBC (Java Database Connectivity)
               ▼
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
┃              MYSQL SERVER (Localhost:3306)               ┃
┃                                                            ┃
┃  base_bolsa_empleo                                         ┃
┃    ├─ tabla: usuario                                       ┃
┃    ├─ tabla: empresa           ← SE INSERTA AQUÍ           ┃
┃    ├─ tabla: puesto                                        ┃
┃    ├─ tabla: oferente                                      ┃
┃    ├─ tabla: cv                                            ┃
┃    ├─ tabla: postulacion                                   ┃
┃    └─ tabla: ...                                           ┃
┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛
               │
               │ ✅ Datos insertados en la tabla
               ▼
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
┃              SPRING BOOT - SERVIDOR (Respuesta)          ┃
┃                                                            ┃
┃  302 Found - Redirect                                      ┃
┃  Location: /crear-empresa?success=true                     ┃
┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛
               │
               │ Redirecciona
               ▼
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
┃              NAVEGADOR (Muestra página de éxito)          ┃
┃  ✅ ¡Empresa registrada exitosamente!                    ┃
┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛
```

---

## 2️⃣ DIAGRAMA DE CLASES

```
                        ┌─────────────────┐
                        │   @Entity       │
                        │   Empresa       │
                        ├─────────────────┤
                        │ - id            │
                        │ - nombre        │
                        │ - telefono      │
                        │ - localizacion  │
                        │ - descripcion   │
                        │ + getters       │
                        │ + setters       │
                        └────────┬────────┘
                                 │
                                 │ mapped by
                                 │
                    ┌────────────────────────────┐
                    │ @Repository                │
                    │ EmpresaRepository          │
                    ├────────────────────────────┤
                    │ - save(Empresa)            │
                    │ - findById(Integer)        │
                    │ - findAll()                │
                    │ - delete(Empresa)         │
                    │ - deleteById(Integer)      │
                    │ - count()                  │
                    │ - existsById(Integer)      │
                    └────────────┬───────────────┘
                                 │
                                 │ uses
                                 │
                    ┌────────────────────────────┐
                    │ @Service                   │
                    │ Services                   │
                    ├────────────────────────────┤
                    │ - registrarEmpresa()       │
                    │ - obtenerTodasLasEmpresas()
                    │ - buscarEmpresaPorId()     │
                    │ - eliminarEmpresa()        │
                    │ + métodos de Puesto        │
                    │ + métodos de Oferente      │
                    └────────────┬───────────────┘
                                 │
                                 │ calls
                                 │
                    ┌────────────────────────────┐
                    │ @Controller                │
                    │ mainController             │
                    ├────────────────────────────┤
                    │ + GET /crear-empresa       │
                    │ + POST /registrar-empresa  │
                    │ + GET /crear-puesto        │
                    │ + POST /registrar-puesto   │
                    │ + GET /buscar-puestos      │
                    └────────────┬───────────────┘
                                 │
                                 │ renders
                                 │
                    ┌────────────────────────────┐
                    │ HTML Templates             │
                    │ (Thymeleaf)                │
                    ├────────────────────────────┤
                    │ - crear-empresa.html       │
                    │ - crear-puesto.html        │
                    │ - BuscaPuestos.html        │
                    │ - index.html               │
                    └────────────────────────────┘
```

---

## 3️⃣ DIAGRAMA DE FLUJO: Registrar Empresa

```
┌─────────────────────────────────────────────────────────────────┐
│ Usuario abre http://localhost:8080/crear-empresa               │
└────────────────────┬────────────────────────────────────────────┘
                     │
                     ▼
        ┌────────────────────────────┐
        │ GET /crear-empresa         │
        │ mainController.java        │
        │ @GetMapping("/crear-empresa")
        └────────────┬───────────────┘
                     │
                     ▼
        ┌────────────────────────────┐
        │ return "crear-empresa.html"│
        └────────────┬───────────────┘
                     │
                     ▼
        ┌────────────────────────────┐
        │ Mostrar formulario HTML    │
        │ (crear-empresa.html)       │
        └────────────┬───────────────┘
                     │
                     │ Usuario llena el formulario:
                     │ - Nombre: "Mi Empresa"
                     │ - Teléfono: "+123456789"
                     │ - Localización: "Bogotá"
                     │ - Descripción: "..."
                     │
                     ▼
        ┌────────────────────────────┐
        │ Usuario presiona "Guardar" │
        └────────────┬───────────────┘
                     │
                     ▼
        ┌────────────────────────────────────┐
        │ POST /registrar-empresa            │
        │ + datos del formulario             │
        └────────────┬──────────────────────┘
                     │
                     ▼
        ┌────────────────────────────────────┐
        │ mainController.java                │
        │ @PostMapping("/registrar-empresa") │
        │                                    │
        │ @ModelAttribute crea:              │
        │ Empresa {                          │
        │   nombre: "Mi Empresa",            │
        │   telefono: "+123456789",          │
        │   localizacion: "Bogotá",          │
        │   descripcion: "..."               │
        │ }                                  │
        └────────────┬──────────────────────┘
                     │
                     ▼
        ┌────────────────────────────────────┐
        │ services.registrarEmpresa(empresa) │
        └────────────┬──────────────────────┘
                     │
                     ▼
        ┌────────────────────────────────────┐
        │ Services.java                      │
        │ registrarEmpresa(Empresa empresa) │
        │                                    │
        │ 1. Validar                         │
        │ 2. empresaRepository.save(empresa) │
        └────────────┬──────────────────────┘
                     │
                     ▼
        ┌────────────────────────────────────┐
        │ EmpresaRepository.java             │
        │ extends JpaRepository               │
        │                                    │
        │ save(empresa)                      │
        │ ↓ (automático)                     │
        │ INSERT INTO empresa (nombre,       │
        │   telefono, localizacion,          │
        │   descripcion)                     │
        │ VALUES (?, ?, ?, ?)                │
        └────────────┬──────────────────────┘
                     │
                     ▼
        ┌────────────────────────────────────┐
        │ MySQL                              │
        │ base_bolsa_empleo.empresa          │
        │                                    │
        │ ✅ Fila insertada                  │
        └────────────┬──────────────────────┘
                     │
                     ▼
        ┌────────────────────────────────────┐
        │ return Empresa (guardada)          │
        └────────────┬──────────────────────┘
                     │
                     ▼
        ┌────────────────────────────────────┐
        │ Controller retorna:                │
        │ redirect:/crear-empresa?success=true
        └────────────┬──────────────────────┘
                     │
                     ▼
        ┌────────────────────────────────────┐
        │ Navegador redirecciona a           │
        │ /crear-empresa?success=true        │
        └────────────┬──────────────────────┘
                     │
                     ▼
        ┌────────────────────────────────────┐
        │ Se vuelve a cargar la página       │
        │ El JavaScript detecta ?success=true│
        │                                    │
        │ ✅ Muestra mensaje: "¡Éxito!"     │
        └────────────────────────────────────┘
```

---

## 4️⃣ DIAGRAMA DE ESTADOS DE LA EMPRESA

```
        ┌───────────────┐
        │ NO EXISTE     │
        └───────┬───────┘
                │
                │ POST /registrar-empresa
                ▼
        ┌───────────────────────────────┐
        │ NUEVA                         │
        │                               │
        │ @ModelAttribute crea objeto   │
        │ Empresa (sin ID aún)          │
        └───────┬───────────────────────┘
                │
                │ Services.registrarEmpresa()
                ▼
        ┌───────────────────────────────┐
        │ VALIDANDO                     │
        │                               │
        │ ¿Nombre != null?              │
        │ ¿Teléfono válido?             │
        │ ¿...más validaciones?         │
        └───────┬───────────────────────┘
                │
                │ Si todo está bien
                ▼
        ┌───────────────────────────────┐
        │ GUARDANDO                     │
        │                               │
        │ empresaRepository.save()      │
        └───────┬───────────────────────┘
                │
                │ INSERT INTO empresa
                ▼
        ┌───────────────────────────────┐
        │ GUARDADA EN BD                │
        │                               │
        │ - idUsuario: 5                │
        │ - nombre: "Mi Empresa"        │
        │ - telefono: "+123456789"      │
        │ - localizacion: "Bogotá"      │
        │ - descripcion: "..."          │
        │                               │
        │ ✅ Estado: EXISTE             │
        └───────────────────────────────┘
```

---

## 5️⃣ CICLO CRUD COMPLETO

```
C - CREATE
─────────
HTML Form (crear-empresa.html)
    ↓
POST /registrar-empresa
    ↓
Services.registrarEmpresa(empresa)
    ↓
EmpresaRepository.save(empresa)
    ↓
INSERT INTO empresa
    ✅ Nueva empresa creada


R - READ (Leer/Obtener)
───────────────────────
GET /buscar-puestos
    ↓
Services.obtenerTodosLosPuestos()
    ↓
PuestoRepository.findAll()
    ↓
SELECT * FROM puesto
    ✅ Lista de puestos obtenida


U - UPDATE (Actualizar)
───────────────────────
POST /actualizar-empresa (necesita crear)
    ↓
Services.actualizarEmpresa(empresa)
    ↓
EmpresaRepository.save(empresa_modificada)
    ↓ (si existe el ID, hace UPDATE)
UPDATE empresa SET ... WHERE id=?
    ✅ Empresa actualizada


D - DELETE (Eliminar)
─────────────────────
GET /eliminar-empresa/{id}
    ↓
Services.eliminarEmpresa(id)
    ↓
EmpresaRepository.deleteById(id)
    ↓
DELETE FROM empresa WHERE id=?
    ✅ Empresa eliminada
```

---

## 6️⃣ COMUNICACIÓN HTTP

```
Request (Navegador → Servidor)
├─ GET /crear-empresa
│  └─ Mostrar formulario
│
├─ POST /registrar-empresa
│  ├─ Content-Type: application/x-www-form-urlencoded
│  └─ Body: nombre=...&telefono=...&localizacion=...&descripcion=...
│
└─ GET /buscar-puestos
   └─ Obtener lista de puestos


Response (Servidor → Navegador)
├─ 200 OK - HTML del formulario
├─ 302 Found - Redirect a otra URL
└─ 500 Error - Si hay error en el servidor
```

---

## 7️⃣ RESUMEN EN UNA IMAGEN

```
     USUARIO
        │
        │ "Clic en Guardar"
        ▼
   ┌─────────────────────────────────┐
   │  HTML Form (Browser)            │
   └─────────────────────────────────┘
        │
        │ POST /registrar-empresa + data
        ▼
   ┌─────────────────────────────────┐
   │  Controller (recibe)            │
   │  @PostMapping                   │
   └─────────────────────────────────┘
        │
        │ services.registrar(empresa)
        ▼
   ┌─────────────────────────────────┐
   │  Service (valida)               │
   │  Lógica de negocio              │
   └─────────────────────────────────┘
        │
        │ empresaRepository.save()
        ▼
   ┌─────────────────────────────────┐
   │  Repository (SQL automático)    │
   │  INSERT INTO...                 │
   └─────────────────────────────────┘
        │
        │ JDBC
        ▼
   ┌─────────────────────────────────┐
   │  MySQL (guarda)                 │
   │  base_bolsa_empleo              │
   └─────────────────────────────────┘
        │
        │ ✅ Éxito
        ▼
   ┌─────────────────────────────────┐
   │  Redirige a página de éxito     │
   │  Muestra mensaje: "¡Registrado!"│
   └─────────────────────────────────┘
```

¡Esto es todo lo que sucede cuando presionas "Guardar" en el formulario! 🚀
