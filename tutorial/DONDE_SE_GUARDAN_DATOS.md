# 📊 RESUMEN: Dónde se guardan los datos en tu aplicación

## 1️⃣ REGISTRAR EMPRESA

| Paso | Ubicación | Archivo | Función |
|------|-----------|---------|---------|
| 1. Usuario llena formulario | `static/` | `crear-empresa.html` | Formulario HTML |
| 2. Envía datos (POST) | - | `/registrar-empresa` | URL POST |
| 3. **Controller recibe** | `controller/` | `mainController.java` | Método `registrarEmpresa()` |
| 4. **Service procesa** | `logic/` | `Services.java` | Método `registrarEmpresa()` |
| 5. **Repository guarda** | `logic/empresa/` | `EmpresaRepository.java` | Método `save()` (automático) |
| 6. **Se guarda en BD** | MySQL | Base: `base_bolsa_empleo`, Tabla: `empresa` | INSERT |

**Flujo del código:**
```
HTML Form → POST /registrar-empresa → mainController.registrarEmpresa()
                                    → Services.registrarEmpresa()
                                    → EmpresaRepository.save()
                                    → MySQL: INSERT INTO empresa...
```

---

## 2️⃣ REGISTRAR PUESTO

| Paso | Ubicación | Archivo | Función |
|------|-----------|---------|---------|
| 1. Usuario llena formulario | `static/` | `crear-puesto.html` | Formulario HTML |
| 2. Envía datos (POST) | - | `/registrar-puesto` | URL POST |
| 3. **Controller recibe** | `controller/` | `mainController.java` | Método `registrarPuesto()` |
| 4. **Service procesa** | `logic/` | `Services.java` | Método `registrarPuesto()` |
| 5. **Repository guarda** | `logic/empresa/` | `PuestoRepository.java` | Método `save()` (automático) |
| 6. **Se guarda en BD** | MySQL | Base: `base_bolsa_empleo`, Tabla: `puesto` | INSERT |

---

## 3️⃣ REGISTRAR OFERENTE

| Paso | Ubicación | Archivo | Función |
|------|-----------|---------|---------|
| 1. Usuario llena formulario | `static/` | `registro-oferente.html` | Formulario HTML |
| 2. Envía datos (POST) | - | `/registrar-oferente` | URL POST |
| 3. **Controller recibe** | `controller/` | `mainController.java` | Método `registrarOferente()` |
| 4. **Service procesa** | `logic/` | `Services.java` | Método `registrarOferente()` |
| 5. **Repository guarda** | `logic/oferente/` | `OferenteRepository.java` | Método `save()` (automático) |
| 6. **Se guarda en BD** | MySQL | Base: `base_bolsa_empleo`, Tabla: `oferente` | INSERT |

---

## 📍 Ubicación de archivos clave

```
Prueba/
├── src/main/java/org/example/BolsaDeEmpleo/
│   ├── controller/
│   │   └── mainController.java         ← RECIBE peticiones HTTP
│   ├── logic/
│   │   ├── Services.java               ← PROCESA datos
│   │   ├── empresa/
│   │   │   ├── Empresa.java            ← ENTIDAD
│   │   │   ├── EmpresaRepository.java   ← ACCESO BD (NUEVO)
│   │   │   ├── Puesto.java             ← ENTIDAD
│   │   │   └── PuestoRepository.java    ← ACCESO BD (NUEVO)
│   │   └── oferente/
│   │       ├── Oferente.java           ← ENTIDAD
│   │       ├── OferenteRepository.java  ← ACCESO BD (NUEVO)
│   │       └── Usuario.java            ← ENTIDAD (base)
│   └── data/
│       ├── Cliente.java
│       └── puestos.java
│
├── src/main/resources/
│   ├── application.properties           ← CONFIG BD
│   ├── static/
│   │   ├── crear-empresa.html
│   │   ├── crear-puesto.html
│   │   └── BuscaPuestos.html
│   └── db/
│       └── base_bolsa_empleo.sql        ← SCRIPT BD
│
└── GUIA_SPRING_BOOT.md                  ← ESTA GUÍA
```

---

## 🔗 Flujo técnico: Paso a paso

### **Ejemplo real: Registrar Empresa**

#### 1️⃣ HTML (crear-empresa.html)
```html
<form method="POST" action="/registrar-empresa">
    <input type="text" name="nombre" required>
    <input type="text" name="telefono" required>
    <input type="text" name="localizacion" required>
    <textarea name="descripcion"></textarea>
    <button type="submit">Guardar Empresa</button>
</form>
```

#### 2️⃣ Controller recibe (mainController.java)
```java
@PostMapping("/registrar-empresa")
public String registrarEmpresa(@ModelAttribute Empresa empresa) {
    // Spring crea: Empresa { nombre: "...", telefono: "...", ... }
    services.registrarEmpresa(empresa);  // ← Pasa al Service
    return "redirect:/crear-empresa?success=true";
}
```

#### 3️⃣ Service procesa (Services.java)
```java
public Empresa registrarEmpresa(Empresa empresa) {
    // Aquí puedes hacer validaciones
    if (empresa.getNombre() == null) {
        throw new Exception("Nombre requerido");
    }
    return empresaRepository.save(empresa);  // ← Pasa al Repository
}
```

#### 4️⃣ Repository guarda (EmpresaRepository.java)
```java
public interface EmpresaRepository extends JpaRepository<Empresa, Integer> {
    // save() es automático (heredado de JpaRepository)
    // Spring genera: INSERT INTO empresa (nombre, telefono, ...) VALUES (?, ?, ...)
}
```

#### 5️⃣ Base de datos (MySQL)
```sql
INSERT INTO empresa (nombre, telefono, localizacion, descripcion) 
VALUES ('Mi Empresa SAS', '+123456789', 'Bogotá', 'Empresa de tecnología...');
```

**Resultado:** El nuevo registro está en la tabla `empresa` de `base_bolsa_empleo`

---

## 🔄 Recuperar datos

### Para LISTAR todas las empresas:
```java
// En Services.java
public List<Empresa> obtenerTodasLasEmpresas() {
    return empresaRepository.findAll();
}

// En mainController.java
@GetMapping("/empresas")
public String verEmpresas(Model model) {
    model.addAttribute("empresas", services.obtenerTodasLasEmpresas());
    return "listar-empresas";  // HTML que muestra la lista
}
```

### Para BUSCAR una empresa por ID:
```java
public Empresa buscarEmpresaPorId(Integer id) {
    return empresaRepository.findById(id).orElse(null);
}
```

### Para ELIMINAR una empresa:
```java
public boolean eliminarEmpresa(Integer id) {
    try {
        empresaRepository.deleteById(id);
        return true;
    } catch (Exception e) {
        return false;
    }
}
```

---

## ✅ Verificación: ¿Está la BD conectada?

Tu archivo `application.properties` contiene:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/base_bolsa_empleo
spring.datasource.username=root
spring.datasource.password=8888sms
spring.jpa.hibernate.ddl-auto=update
```

**Esto significa:**
- ✅ Conecta a MySQL en `localhost:3306`
- ✅ Usa base de datos `base_bolsa_empleo`
- ✅ Usuario: `root`, Contraseña: `8888sms`
- ✅ Modo `update`: Crea/actualiza automáticamente tablas según entidades

**Para que funcione:**
1. ✅ MySQL debe estar corriendo
2. ✅ Base de datos `base_bolsa_empleo` debe existir
3. ✅ Las tablas se crearán automáticamente en el primer inicio (Hibernate)

---

## 🚀 Resumen de arquitectura

```
┌─────────────────────────────────────────────┐
│           VISTA (HTML)                      │
│  (crear-empresa.html, crear-puesto.html)   │
└──────────────────┬──────────────────────────┘
                   │
        POST /registrar-empresa
                   │
┌──────────────────▼──────────────────────────┐
│        CONTROLADOR                          │
│   (mainController.java)                     │
│   @PostMapping("/registrar-empresa")        │
└──────────────────┬──────────────────────────┘
                   │ Instancia objeto Empresa
                   │
┌──────────────────▼──────────────────────────┐
│        SERVICIO (Lógica)                    │
│   (Services.java)                           │
│   registrarEmpresa(empresa)                 │
└──────────────────┬──────────────────────────┘
                   │ Valida y procesa
                   │
┌──────────────────▼──────────────────────────┐
│        REPOSITORIO (Acceso BD)              │
│   (EmpresaRepository.java)                  │
│   save(empresa)                             │
└──────────────────┬──────────────────────────┘
                   │ Query SQL
                   │
┌──────────────────▼──────────────────────────┐
│        BASE DE DATOS (MySQL)                │
│   base_bolsa_empleo                         │
│   Tabla: empresa                            │
└─────────────────────────────────────────────┘
```

---

## 💡 Próximos pasos

Para agregar nuevas funcionalidades:

1. **Define la Entidad** en `logic/`
2. **Crea el Repository** (extiende JpaRepository)
3. **Agrega método en Services**
4. **Crea el endpoint en Controller**
5. **Diseña el HTML Form**

¡Y eso es todo! Spring se encarga del resto. 🚀
