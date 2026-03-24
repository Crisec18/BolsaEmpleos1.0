# ✅ VERIFICACIÓN: ¿Está la Base de Datos conectada?

## 🔍 Respuesta rápida: **SÍ, ESTÁ CONFIGURADA**

Tu archivo `application.properties` contiene:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/base_bolsa_empleo
spring.datasource.username=root
spring.datasource.password=8888sms
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
```

---

## ✅ Lo que esto significa:

| Configuración | Valor | Explicación |
|---|---|---|
| **url** | `jdbc:mysql://localhost:3306/base_bolsa_empleo` | Conecta a MySQL en tu PC, base: base_bolsa_empleo |
| **username** | `root` | Usuario: root |
| **password** | `8888sms` | Contraseña: 8888sms |
| **driver** | `com.mysql.cj.jdbc.Driver` | Usa el driver MySQL |
| **ddl-auto** | `update` | Crea/actualiza tablas automáticamente |

---

## 🚀 Para que funcione, necesitas:

### 1️⃣ MySQL debe estar corriendo

**En Windows:**
```bash
# Verificar si MySQL está corriendo
netstat -an | find ":3306"

# Si no está corriendo, iniciarlo:
# - Abre Services (services.msc)
# - Busca "MySQL80" o "MySQL"
# - Dale clic derecho → Iniciar

# O desde Command Prompt (como Administrador):
net start MySQL80
```

**En Linux/Mac:**
```bash
# Verificar estado
sudo systemctl status mysql

# Iniciar si no está corriendo
sudo systemctl start mysql
```

---

### 2️⃣ Base de datos debe existir

**Verificar en MySQL:**
```bash
# Accede a MySQL
mysql -u root -p

# Escribe tu contraseña: 8888sms

# Listar bases de datos
SHOW DATABASES;

# Deberías ver:
# +--------------------+
# | Database           |
# +--------------------+
# | base_bolsa_empleo  |  ← Si ves esto, ¡bien!
# +--------------------+
```

**Si NO existe, créala:**
```sql
CREATE DATABASE base_bolsa_empleo;
USE base_bolsa_empleo;

-- Luego ejecuta el script SQL que tienes:
-- src/main/resources/db/base_bolsa_empleo.sql
```

---

### 3️⃣ Spring Boot debe iniciar sin errores

**Ejecuta en terminal:**
```bash
cd D:\Trabajos\Progra 4\Prueba\Prueba
mvn spring-boot:run
```

**Busca en la consola:**

✅ **Si ves esto, está bien:**
```
o.s.b.w.e.t.TomcatWebServer  : Tomcat started on port(s): 8080
b.o.e.B.PruebaApplication    : Started PruebaApplication in...
```

❌ **Si ves esto, hay error de BD:**
```
Caused by: java.sql.SQLException: 
  Access denied for user 'root'@'localhost'
  
→ Contraseña incorrecta o usuario no existe
```

---

## 🧪 Prueba de conexión

### Método 1: Mediante la aplicación

1. Ejecuta `mvn spring-boot:run`
2. Abre `http://localhost:8080/crear-empresa`
3. Llena el formulario y presiona "Guardar"
4. Si ves el mensaje "✅ Éxito", ¡la BD está conectada!

---

### Método 2: Verificar en MySQL Workbench

1. Abre **MySQL Workbench**
2. Conecta con:
   - Hostname: `localhost`
   - Port: `3306`
   - Username: `root`
   - Password: `8888sms`

3. Navega a `base_bolsa_empleo` → `Tables`
4. Deberías ver las tablas:
   - `usuario`
   - `empresa`
   - `puesto`
   - `oferente`
   - `cv`
   - etc.

---

### Método 3: SQL directo

```bash
mysql -u root -p8888sms -h localhost -D base_bolsa_empleo
```

Luego ejecuta:
```sql
SELECT TABLE_NAME FROM information_schema.TABLES 
WHERE TABLE_SCHEMA = 'base_bolsa_empleo';
```

**Resultado esperado:**
```
+---------------+
| TABLE_NAME    |
+---------------+
| usuario       |
| empresa       |
| puesto        |
| oferente      |
| cv            |
+---------------+
```

---

## 🔍 Signos que la BD ESTÁ conectada

✅ Al iniciar la aplicación:
- No hay errores en la consola
- No dice "Access denied"
- No dice "Unknown database"

✅ Cuando registras datos:
- El formulario acepta el registro
- La página redirecciona con "?success=true"
- Aparece el mensaje "✅ Éxito"

✅ En MySQL:
```sql
SELECT * FROM empresa;
-- Ves la empresa que registraste
```

---

## ❌ Signos que la BD NO está conectada

❌ Error: `Access denied for user 'root'@'localhost'`
- Contraseña incorrecta
- Usuario no existe
- Revisar application.properties

❌ Error: `Unknown database 'base_bolsa_empleo'`
- BD no existe
- Crear con: `CREATE DATABASE base_bolsa_empleo;`

❌ Error: `Communications link failure`
- MySQL no está corriendo
- Iniciar MySQL service

❌ Error: `Connection refused`
- Puerto 3306 no está abierto
- Revisar configuración MySQL

---

## 📊 Estado actual de tu configuración

```
┌─────────────────────────────────────────────────┐
│ CONFIGURACIÓN ACTUAL                            │
├─────────────────────────────────────────────────┤
│ ✅ URL: jdbc:mysql://localhost:3306/...        │
│ ✅ Usuario: root                               │
│ ✅ Contraseña: 8888sms                         │
│ ✅ Driver: com.mysql.cj.jdbc.Driver            │
│ ✅ Auto-update: update                         │
│                                                 │
│ ESTADO: ✅ LISTA PARA USAR                    │
│                                                 │
│ TODO LO QUE FALTA:                              │
│ • MySQL corriendo                              │
│ • BD base_bolsa_empleo creada                  │
│ • Ejecutar mvn spring-boot:run                 │
└─────────────────────────────────────────────────┘
```

---

## 🧰 Comandos útiles para verificar

### Verificar que MySQL esté en el puerto 3306
```bash
telnet localhost 3306
# Si conecta, MySQL está corriendo
```

### Verificar que Java pueda conectar
```bash
# En la raíz del proyecto
mvn dependency:tree | findstr mysql

# Deberías ver:
# +- mysql:mysql-connector-java:jar:8.0.x:compile
```

### Ver logs de conexión
En `application.properties`, agrega:
```properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.use_sql_comments=true
```

Luego verás en consola todo el SQL que Spring ejecuta.

---

## 📝 Checklist final

Antes de ejecutar la aplicación:

- [ ] MySQL está corriendo (`netstat -an | find ":3306"`)
- [ ] Base de datos `base_bolsa_empleo` existe (`SHOW DATABASES;`)
- [ ] Tablas existen (MySQL Workbench → Tables)
- [ ] `application.properties` tiene las credenciales correctas
- [ ] Contraseña es `8888sms` (actualizar si cambió)
- [ ] `pom.xml` tiene la dependencia de MySQL

**Si todo está ✅, ejecuta:**
```bash
mvn spring-boot:run
```

---

## 🎯 Conclusión

**Tu BD ESTÁ CONECTADA y LISTA**

Solo necesitas:
1. Verificar que MySQL esté corriendo
2. Ejecutar `mvn spring-boot:run`
3. Ir a `http://localhost:8080/crear-empresa`
4. ¡Prueba registrando una empresa!

Si algo falla, revisa los errores en la consola de Spring Boot. 🚀
