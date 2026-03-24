# 🎬 EJEMPLO PASO A PASO: Registrar una empresa

## 🎯 Objetivo
Mostrar exactamente qué sucede en cada paso cuando registras una empresa.

---

## 📋 Paso 1: Usuario abre el formulario

**URL:** `http://localhost:8080/crear-empresa`

**Lo que sucede:**
```
Browser                           Server
  │                                  │
  ├─── GET /crear-empresa ────────→  │
  │                                  │
  │  mainController.java             │
  │  @GetMapping("/crear-empresa")   │
  │  public String mostrarCrearEmpresa(Model model) {
  │    model.addAttribute("empresa", new Empresa());
  │    return "crear-empresa.html";  │
  │  }                               │
  │                                  │
  │  ← ────── HTML ────────────────  │
  │  (crear-empresa.html)            │
  │                                  │
```

**Lo que ve el usuario:**
```html
Formulario con campos:
┌─────────────────────────────────┐
│ Nombre de la Empresa *          │
│ [                              ] │
│                                 │
│ Localización *                  │
│ [                              ] │
│                                 │
│ Teléfono *                      │
│ [                              ] │
│                                 │
│ Descripción de la Empresa *     │
│ [                              ] │
│ [                              ] │
│                                 │
│ [ Registrar Empresa ]           │
└─────────────────────────────────┘
```

---

## ✍️ Paso 2: Usuario llena el formulario

**Datos ingresados:**
```
Nombre: "Tech Solutions SAS"
Localización: "Bogotá, Colombia"
Teléfono: "+57 (1) 3245678"
Descripción: "Somos una empresa de tecnología especializada en desarrollo web y móvil"
```

**HTML del formulario:**
```html
<form method="POST" action="/registrar-empresa">
    <input name="nombre" value="Tech Solutions SAS">
    <input name="localizacion" value="Bogotá, Colombia">
    <input name="telefono" value="+57 (1) 3245678">
    <textarea name="descripcion">Somos una empresa...</textarea>
    <button type="submit">Registrar Empresa</button>
</form>
```

---

## 🔘 Paso 3: Usuario presiona "Registrar Empresa"

**Evento disparado:**
1. JavaScript valida (si hay)
2. Se prepara POST request
3. Datos se envían al servidor

**HTTP Request:**
```
POST /registrar-empresa HTTP/1.1
Host: localhost:8080
Content-Type: application/x-www-form-urlencoded
Content-Length: 156

nombre=Tech+Solutions+SAS&localizacion=Bogot%C3%A1%2C+Colombia&telefono=%2B57+(1)+3245678&descripcion=Somos+una+empresa+de+tecnolog%C3%ADa...
```

---

## 🎯 Paso 4: Controller recibe la petición

**Archivo:** `mainController.java`

**Código:**
```java
@PostMapping("/registrar-empresa")
public String registrarEmpresa(@ModelAttribute Empresa empresa) {
    // Spring crea automáticamente:
    // Empresa {
    //   nombre: "Tech Solutions SAS",
    //   localizacion: "Bogotá, Colombia",
    //   telefono: "+57 (1) 3245678",
    //   descripcion: "Somos una empresa..."
    // }
    
    services.registrarEmpresa(empresa);
    return "redirect:/crear-empresa?success=true";
}
```

**Explicación:**
- `@PostMapping("/registrar-empresa")` = Mapea peticiones POST
- `@ModelAttribute Empresa empresa` = Crea objeto Empresa con los datos
- Spring usa los nombres del HTML (name="nombre") para llenar las propiedades

**Objeto Java creado:**
```java
Empresa empresa = new Empresa();
empresa.setNombre("Tech Solutions SAS");
empresa.setLocalizacion("Bogotá, Colombia");
empresa.setTelefono("+57 (1) 3245678");
empresa.setDescripcion("Somos una empresa...");

// ↓ Se envía al Service
services.registrarEmpresa(empresa);
```

---

## ⚙️ Paso 5: Service valida y procesa

**Archivo:** `Services.java`

**Código:**
```java
public Empresa registrarEmpresa(Empresa empresa) {
    try {
        // Validación 1: ¿Nombre no vacío?
        if (empresa.getNombre() == null || empresa.getNombre().isEmpty()) {
            throw new Exception("Nombre requerido");
        }
        
        // Validación 2: ¿Teléfono no vacío?
        if (empresa.getTelefono() == null || empresa.getTelefono().isEmpty()) {
            throw new Exception("Teléfono requerido");
        }
        
        // Si todo está bien, guardar en BD
        return empresaRepository.save(empresa);
        
    } catch (Exception e) {
        System.err.println("Error al registrar empresa: " + e.getMessage());
        return null;
    }
}
```

**Lo que sucede:**
1. ✅ Valida que nombre no sea null → PASA
2. ✅ Valida que teléfono no sea null → PASA
3. ✅ Todas las validaciones pasaron
4. ✅ Se procede a guardar

---

## 💾 Paso 6: Repository guarda en BD

**Archivo:** `EmpresaRepository.java`

**Código:**
```java
@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Integer> {
    // No hay código, todo es automático
}
```

**Lo que Spring hace automáticamente:**
```
empresaRepository.save(empresa)
    ↓
Hibernate detecta que es un objeto nuevo (sin ID)
    ↓
Genera SQL INSERT:
    INSERT INTO empresa (nombre, localizacion, telefono, descripcion)
    VALUES ('Tech Solutions SAS', 'Bogotá, Colombia', '+57 (1) 3245678', 'Somos una empresa...')
    ↓
JDBC envía el SQL a MySQL
    ↓
MySQL ejecuta:
    INSERT INTO empresa (nombre, localizacion, telefono, descripcion)
    VALUES ('Tech Solutions SAS', 'Bogotá, Colombia', '+57 (1) 3245678', 'Somos una empresa...')
```

---

## 🗄️ Paso 7: MySQL guarda los datos

**Base de datos:** `base_bolsa_empleo`
**Tabla:** `empresa`

**Antes:**
```
mysql> SELECT * FROM empresa;
Empty set (0.00 sec)
```

**SQL ejecutado:**
```sql
INSERT INTO empresa (nombre, localizacion, telefono, descripcion)
VALUES ('Tech Solutions SAS', 'Bogotá, Colombia', '+57 (1) 3245678', 'Somos una empresa de tecnología...');
```

**Después:**
```
mysql> SELECT * FROM empresa;
+----------+---------------------+---------------------+-------------------------------------+-------------------------------------+
| idUsuario | nombre              | localizacion        | telefono            | descripcion         |
+----------+---------------------+---------------------+-------------------------------------+-------------------------------------+
| 1        | Tech Solutions SAS  | Bogotá, Colombia    | +57 (1) 3245678     | Somos una empresa...| 
+----------+---------------------+---------------------+-------------------------------------+-------------------------------------+
```

**Resultado:**
- ✅ Fila insertada en la tabla
- ✅ Auto-ID generado: 1
- ✅ Todos los datos guardados

---

## 📤 Paso 8: Server responde al navegador

**HTTP Response:**
```
HTTP/1.1 302 Found
Location: http://localhost:8080/crear-empresa?success=true
Set-Cookie: JSESSIONID=...
Content-Length: 0
```

**Explicación:**
- Código 302 = "Found" (redirige)
- Location = Nueva URL
- El navegador automáticamente va a la nueva URL

---

## 🔄 Paso 9: Navegador sigue la redirección

**Nueva URL:** `http://localhost:8080/crear-empresa?success=true`

**Lo que sucede:**
```
Browser obtiene: ?success=true
    ↓
JavaScript detecta en crear-empresa.html:
    window.location.search contiene "success=true"
    ↓
Ejecuta:
    document.getElementById('successMessage').style.display = 'block';
    ↓
Muestra:
    ✅ ¡Empresa registrada exitosamente!
```

---

## ✅ Paso 10: Usuario ve el resultado

**En la pantalla:**
```
┌─────────────────────────────────┐
│ ✅ ¡Empresa registrada         │
│    exitosamente!               │
└─────────────────────────────────┘

Formulario vacío listo para nuevo registro:
┌─────────────────────────────────┐
│ Nombre de la Empresa *          │
│ [                              ] │
│                                 │
│ Localización *                  │
│ [                              ] │
│                                 │
│ Teléfono *                      │
│ [                              ] │
│                                 │
│ Descripción de la Empresa *     │
│ [                              ] │
│ [                              ] │
│                                 │
│ [ Registrar Empresa ]           │
└─────────────────────────────────┘
```

---

## 🔍 Paso 11: Verificar en MySQL

**Terminal/MySQL Workbench:**
```sql
mysql> SELECT * FROM empresa;
+----------+---------------------+---------------------+-----------------+-------------------------------------+
| idUsuario | nombre              | localizacion        | telefono        | descripcion                         |
+----------+---------------------+---------------------+-----------------+-------------------------------------+
| 1        | Tech Solutions SAS  | Bogotá, Colombia    | +57 (1) 3245678 | Somos una empresa de tecnología...  |
+----------+---------------------+---------------------+-----------------+-------------------------------------+
1 row in set (0.00 sec)
```

**Verificado:** ✅ Datos en la BD

---

## 📊 RESUMEN DE TODO EL FLUJO

```
1. GET /crear-empresa
   ↓ → Controller muestra formulario

2. Usuario llena: nombre, localizacion, telefono, descripcion
   ↓

3. POST /registrar-empresa
   ↓ → @ModelAttribute crea Empresa

4. services.registrarEmpresa(empresa)
   ↓ → Service valida

5. empresaRepository.save(empresa)
   ↓ → Repository genera SQL

6. INSERT INTO empresa VALUES (...)
   ↓ → MySQL guarda

7. 302 Redirect a /crear-empresa?success=true
   ↓ → Browser redirecciona

8. JavaScript muestra: ✅ Éxito
   ↓

9. SELECT * FROM empresa
   ✅ Datos en la BD
```

---

## 🔐 ARCHIVOS INVOLUCRADOS

| Paso | Archivo | Método | Acción |
|------|---------|--------|--------|
| 1 | mainController.java | GET | Mostrar form |
| 3 | mainController.java | POST | Recibir datos |
| 4 | Services.java | registrarEmpresa() | Validar |
| 5 | EmpresaRepository.java | save() | Guardar |
| 6 | Hibernate | insert() | SQL → MySQL |
| 7 | MySQL | INSERT | Guardar en BD |
| 8 | mainController.java | redirect | Response |
| 9 | crear-empresa.html | JavaScript | Mostrar éxito |

---

## 🎓 LO QUE APRENDISTE

### 1. HTML Form → Controller
- El formulario envía POST
- El Controller recibe con @PostMapping
- @ModelAttribute crea el objeto

### 2. Controller → Service
- El Controller llama al Service
- Pasa el objeto creado

### 3. Service → Repository
- El Service valida
- El Service llama al Repository

### 4. Repository → MySQL
- Repository es una interfaz
- Spring genera SQL automáticamente
- SQL se ejecuta en MySQL

### 5. MySQL → Browser
- BD retorna resultado
- Controller redirecciona
- Browser muestra mensaje

---

## 💡 CLAVE DEL FLUJO

**Todo se conecta automáticamente:**
- No escribes SQL
- No escribes conexión
- Solo defines la lógica
- Spring hace el resto

**Flujo típico:**
```
Form → Controller → Service → Repository → BD
       ↓            ↓         ↓           ↓
       Recibe       Valida    SQL         Guarda
```

---

## 🚀 PRÓXIMA FUNCIÓN: Registrar Puesto

El mismo flujo funciona para:
1. Crear puesto → EmpresaRepository.save()
2. Crear oferente → OferenteRepository.save()
3. Crear usuario → UsuarioRepository.save()

¡Solo repite el patrón! 🎉
