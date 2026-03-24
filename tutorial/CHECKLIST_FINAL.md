# ✅ CHECKLIST: Qué hacer ahora

## 🎯 Objetivo
Verificar que todo está listo y funcionando.

---

## 📋 CHECKLIST PRE-EJECUCIÓN

### Hardware y Software requerido
- [ ] Tienes Java instalado (versión 17+)
- [ ] Tienes Maven instalado
- [ ] Tienes MySQL instalado y corriendo
- [ ] Tienes Git instalado (opcional)

### Comandos para verificar
```bash
# Java
java -version

# Maven
mvn -version

# MySQL (debe responder con versión)
mysql -u root -p8888sms -e "SELECT VERSION();"
```

---

## 📁 VERIFICAR ESTRUCTURA

- [ ] Carpeta `src/` existe
- [ ] Carpeta `src/main/java` existe
- [ ] Carpeta `src/main/resources` existe
- [ ] Archivo `pom.xml` existe
- [ ] Archivo `application.properties` existe

**Comando:**
```bash
dir D:\Trabajos\Progra 4\Prueba\Prueba\src
```

---

## 🗄️ VERIFICAR BASE DE DATOS

### 1. MySQL debe estar corriendo
- [ ] Servicio MySQL iniciado

**En Windows:**
```bash
# Verificar si está corriendo
netstat -an | findstr :3306

# Debe mostrar: TCP    127.0.0.1:3306

# Si no está, iniciar:
net start MySQL80
```

### 2. Base de datos debe existir
- [ ] Base de datos `base_bolsa_empleo` creada

**Verificar:**
```bash
mysql -u root -p8888sms -e "SHOW DATABASES;" | findstr base_bolsa_empleo
```

**Si no existe, crear:**
```bash
mysql -u root -p8888sms -e "CREATE DATABASE base_bolsa_empleo;"
```

### 3. Tablas deben existir
- [ ] Tabla `empresa` existe
- [ ] Tabla `puesto` existe
- [ ] Tabla `oferente` existe

**Verificar:**
```bash
mysql -u root -p8888sms -D base_bolsa_empleo -e "SHOW TABLES;"
```

**Si no existen, ejecutar script:**
```bash
mysql -u root -p8888sms -D base_bolsa_empleo < src/main/resources/db/base_bolsa_empleo.sql
```

---

## 📂 VERIFICAR ARCHIVOS CREADOS

### Repositories
- [ ] `src/main/java/org/example/BolsaDeEmpleo/logic/empresa/EmpresaRepository.java` existe
- [ ] `src/main/java/org/example/BolsaDeEmpleo/logic/empresa/PuestoRepository.java` existe
- [ ] `src/main/java/org/example/BolsaDeEmpleo/logic/oferente/OferenteRepository.java` existe

### Código actualizado
- [ ] `src/main/java/org/example/BolsaDeEmpleo/logic/Services.java` tiene nuevos métodos
- [ ] `src/main/java/org/example/BolsaDeEmpleo/controller/mainController.java` tiene nuevos endpoints

### Templates
- [ ] `src/main/resources/templates/crear-empresa.html` existe
- [ ] `src/main/resources/templates/crear-puesto.html` existe

### Documentación
- [ ] `RESUMEN_FINAL.md` existe
- [ ] `GUIA_SPRING_BOOT.md` existe
- [ ] `DIAGRAMAS_VISUALES.md` existe
- [ ] Otros documentos existen

**Verificar:**
```bash
# Repositories
dir "src/main/java/org/example/BolsaDeEmpleo/logic/empresa" | findstr Repository

# Templates
dir "src/main/resources/templates" | findstr .html
```

---

## 🔧 VERIFICAR CONFIGURACIÓN

### application.properties
- [ ] `spring.datasource.url` = `jdbc:mysql://localhost:3306/base_bolsa_empleo`
- [ ] `spring.datasource.username` = `root`
- [ ] `spring.datasource.password` = `8888sms`
- [ ] `spring.jpa.hibernate.ddl-auto` = `update`

**Verificar:**
```bash
type src/main/resources/application.properties
```

---

## 🚀 VERIFICAR COMPILACIÓN

### 1. Limpiar proyecto
```bash
cd D:\Trabajos\Progra 4\Prueba\Prueba
mvn clean
```
- [ ] Comando ejecutado sin errores

### 2. Compilar código
```bash
mvn compile
```
- [ ] Compilación exitosa
- [ ] No hay errores

**Resultado esperado:**
```
[INFO] BUILD SUCCESS
```

**Error común:**
```
[ERROR] COMPILATION ERROR
→ Revisar imports, nombres de clases, sintaxis
```

---

## ▶️ VERIFICAR EJECUCIÓN

### 1. Iniciar aplicación
```bash
mvn spring-boot:run
```

- [ ] Aplicación inicia sin errores
- [ ] Muestra: `Tomcat started on port(s): 8080`
- [ ] Muestra: `Started PruebaApplication`

**Esperar a que diga:**
```
o.s.b.w.e.t.TomcatWebServer  : Tomcat started on port(s): 8080
```

### 2. Abrir navegador
- [ ] Abre: `http://localhost:8080/`
- [ ] Debería cargar la página principal

### 3. Probar crear empresa
- [ ] Abre: `http://localhost:8080/crear-empresa`
- [ ] Se carga el formulario

**Si no carga:**
- Revisa la consola de Spring Boot
- Busca error: `FileNotFoundException`, `TemplateNotFoundException`

---

## 📝 PRUEBA FUNCIONAL

### 1. Registrar empresa
- [ ] Abre: `http://localhost:8080/crear-empresa`
- [ ] Llena los campos:
  - Nombre: "Mi Primera Empresa"
  - Localización: "Bogotá"
  - Teléfono: "+57123456789"
  - Descripción: "Descripción de prueba"
- [ ] Presiona "Registrar Empresa"
- [ ] Ve el mensaje: ✅ ¡Empresa registrada exitosamente!

### 2. Verificar en MySQL
```bash
mysql -u root -p8888sms -D base_bolsa_empleo -e "SELECT * FROM empresa;"
```

- [ ] Ves la empresa que registraste
- [ ] Los datos están correctos

**Resultado esperado:**
```
+----------+---------------------+---------------------+---------------------+
| idUsuario | nombre              | localizacion        | telefono            |
+----------+---------------------+---------------------+---------------------+
| 1        | Mi Primera Empresa  | Bogotá              | +57123456789        |
+----------+---------------------+---------------------+---------------------+
```

### 3. Probar crear puesto
- [ ] Abre: `http://localhost:8080/crear-puesto`
- [ ] Se carga el formulario

---

## 📚 DOCUMENTACIÓN

### Leer en orden
1. [ ] `INDICE_COMPLETO.md` - Navegar documentación
2. [ ] `RESUMEN_FINAL.md` - Qué se hizo
3. [ ] `GUIA_SPRING_BOOT.md` - Cómo funciona
4. [ ] `EJEMPLO_PASO_A_PASO.md` - Ejemplo detallado
5. [ ] Otros documentos según necesites

---

## 🎓 APRENDIZAJE

### Entender la arquitectura
- [ ] Leíste `GUIA_SPRING_BOOT.md`
- [ ] Viste `DIAGRAMAS_VISUALES.md`
- [ ] Entiendes: Controller → Service → Repository → BD

### Examinar el código
- [ ] Abriste `mainController.java`
- [ ] Viste `@PostMapping` y `@GetMapping`
- [ ] Entiendes `@ModelAttribute`

- [ ] Abriste `Services.java`
- [ ] Viste métodos de `registrarEmpresa()`
- [ ] Entiendes validación

- [ ] Abriste `EmpresaRepository.java`
- [ ] Entiendes que es una interfaz
- [ ] Entiendes que Spring genera los métodos

- [ ] Abriste `crear-empresa.html`
- [ ] Viste el formulario HTML
- [ ] Entiendes cómo se envían los datos

---

## 🔄 PRÓXIMAS ACCIONES

### Después de verificar que todo funciona:

1. [ ] Crea más pruebas registrando datos
2. [ ] Intenta crear otro formulario (crear-usuario.html)
3. [ ] Crea el Repository para Usuario
4. [ ] Agrega método en Services para Usuario
5. [ ] Agrega endpoint en Controller para Usuario
6. [ ] Prueba que funcione

### Para agregar una nueva funcionalidad:
- [ ] Sigue el patrón de Empresa
- [ ] Crea Repository si no existe
- [ ] Agrega método en Services
- [ ] Agrega endpoint en Controller
- [ ] Crea formulario HTML
- [ ] Prueba que funcione

---

## ❌ ERRORES COMUNES Y SOLUCIONES

### Error: "Unknown database 'base_bolsa_empleo'"
```
Solución:
1. Conectar a MySQL: mysql -u root -p
2. Crear: CREATE DATABASE base_bolsa_empleo;
3. Usar: USE base_bolsa_empleo;
4. Ejecutar script: source src/main/resources/db/base_bolsa_empleo.sql;
```

### Error: "Access denied for user 'root'@'localhost'"
```
Solución:
1. Verificar contraseña en application.properties
2. Asegurarse que sea: 8888sms
3. O cambiar en application.properties si cambió
```

### Error: "Tomcat Address already in use"
```
Solución:
1. Puerto 8080 ya está en uso
2. Matar proceso: netstat -ano | findstr :8080
3. Luego: taskkill /PID <PID> /F
4. O cambiar puerto en application.properties
```

### Error: "FileNotFoundException" (HTML no encontrado)
```
Solución:
1. Verificar que crear-empresa.html está en src/main/resources/templates/
2. Verificar que el nombre es exacto
3. Ejecutar: mvn clean compile
```

---

## 📞 SOPORTE RÁPIDO

### Si algo no funciona:
1. [ ] Revisa los logs en la consola de Spring Boot
2. [ ] Busca "ERROR" o "Exception"
3. [ ] Lee el mensaje de error completo
4. [ ] Googlea el error
5. [ ] Revisa los documentos

### Si no sabes qué hacer:
1. [ ] Ve a `INDICE_COMPLETO.md`
2. [ ] Busca tu problema en "Preguntas frecuentes"
3. [ ] Lee el documento recomendado

---

## ✅ CHECKLIST FINAL

Antes de decir "¡Funciona!":

- [ ] MySQL está corriendo
- [ ] Base de datos existe
- [ ] Tablas existen
- [ ] Java/Maven compilar sin errores
- [ ] Spring Boot inicia sin errores
- [ ] Puedo acceder a `http://localhost:8080`
- [ ] Puedo ver el formulario en `/crear-empresa`
- [ ] Puedo registrar una empresa
- [ ] El mensaje de éxito aparece
- [ ] Los datos están en MySQL
- [ ] Entiendo cómo funciona el flujo
- [ ] He leído la documentación

**Si todo está marcado: ✅ ¡ÉXITO! Tu aplicación funciona perfectamente** 🎉

---

## 🎉 ¡LISTO!

**Eres capaz de:**
- Registrar datos en la BD
- Entender el flujo completo
- Agregar nuevas funcionalidades
- Debuggear problemas

**¡Felicidades, eres un desarrollador Spring Boot!** 🚀
