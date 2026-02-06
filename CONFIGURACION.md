# Guía de Configuración - GEMP Backend

## Archivo de Configuración Principal

**Ubicación:** `src/main/resources/application.properties`

## 1. Configuración de Base de Datos

### PostgreSQL

```properties
# Conexión a base de datos
spring.datasource.url=jdbc:postgresql://localhost:5432/gemp
spring.datasource.username=postgres
spring.datasource.password=tu_contraseña_segura

# Driver
spring.datasource.driver-class-name=org.postgresql.Driver

# Pool de conexiones HikariCP
spring.datasource.hikari.maximum-pool-size=10
spring.datasource.hikari.minimum-idle=5
spring.datasource.hikari.connection-timeout=30000
spring.datasource.hikari.idle-timeout=600000
spring.datasource.hikari.max-lifetime=1800000
```

### Instalación PostgreSQL

**Windows:**
1. Descargar PostgreSQL desde https://www.postgresql.org/download/windows/
2. Ejecutar instalador y configurar contraseña para usuario `postgres`
3. Crear base de datos:
```sql
CREATE DATABASE gemp;
```

**Linux:**
```bash
sudo apt-get update
sudo apt-get install postgresql postgresql-contrib
sudo -u postgres createdb gemp
sudo -u postgres psql
\password postgres
```

### Importar Schema

```bash
psql -U postgres -d gemp -f src/main/resources/schema.sql
psql -U postgres -d gemp -f src/main/resources/schema2.sql
```

### Conexión Remota

Para conectarse a base de datos remota:

```properties
spring.datasource.url=jdbc:postgresql://servidor.dominio.com:5432/gemp
spring.datasource.username=usuario_remoto
spring.datasource.password=contraseña_remota
```

Asegurar que PostgreSQL permita conexiones remotas editando `postgresql.conf`:
```
listen_addresses = '*'
```

Y `pg_hba.conf`:
```
host    all             all             0.0.0.0/0               md5
```

## 2. Configuración de MyBatis

```properties
# Paquete de alias para entidades
mybatis.type-aliases-package=com.ptech.gemp.domain

# Ubicación de mappers XML
mybatis.mapper-locations=classpath:mappers/*.xml

# Configuración de camelCase
mybatis.configuration.map-underscore-to-camel-case=true

# Log de SQL (desarrollo)
mybatis.configuration.log-impl=org.apache.ibatis.logging.stdout.StdOutImpl
```

**Nota:** En producción, deshabilitar el log de SQL para mejor rendimiento.

## 3. Configuración de Seguridad JWT

### Configuración Básica

```properties
# Clave secreta JWT (CAMBIAR EN PRODUCCIÓN)
jwt.secret=CambiarEstaClaveEnProduccionPorUnaSegura256BitsMinimo!@#$%

# Duración del access token (en milisegundos)
# 79200000 = 22 horas
jwt.accessTokenExpirationMs=79200000

# Duración del refresh token (en milisegundos)
# 2592000000 = 30 días
jwt.refreshTokenExpirationMs=2592000000
```

### Generación de Clave Secreta Segura

**Método 1 - Java:**
```java
SecureRandom random = new SecureRandom();
byte[] key = new byte[32];
random.nextBytes(key);
String secret = Base64.getEncoder().encodeToString(key);
System.out.println(secret);
```

**Método 2 - OpenSSL:**
```bash
openssl rand -base64 32
```

**Método 3 - PowerShell:**
```powershell
[Convert]::ToBase64String((1..32 | ForEach-Object { Get-Random -Minimum 0 -Maximum 256 }))
```

### Configuración en Producción

**CRÍTICO:** Usar variables de entorno en producción:

```properties
jwt.secret=${JWT_SECRET}
jwt.accessTokenExpirationMs=${JWT_ACCESS_EXPIRATION:79200000}
jwt.refreshTokenExpirationMs=${JWT_REFRESH_EXPIRATION:2592000000}
```

Establecer variables:
```bash
export JWT_SECRET="clave_generada_segura_base64"
export JWT_ACCESS_EXPIRATION=79200000
export JWT_REFRESH_EXPIRATION=2592000000
```

### Tiempos de Expiración Recomendados

| Entorno | Access Token | Refresh Token |
|---------|--------------|---------------|
| Desarrollo | 22 horas (79200000ms) | 30 días (2592000000ms) |
| Producción | 1 hora (3600000ms) | 7 días (604800000ms) |
| Alta Seguridad | 15 minutos (900000ms) | 1 día (86400000ms) |

## 4. Configuración de Correo Electrónico

### Gmail SMTP

```properties
# Servidor SMTP
spring.mail.host=smtp.gmail.com
spring.mail.port=587

# Credenciales
spring.mail.username=tu_correo@gmail.com
spring.mail.password=tu_contraseña_aplicacion

# Propiedades SMTP
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
spring.mail.properties.mail.smtp.starttls.required=true
```

### Obtener Contraseña de Aplicación Gmail

1. Ir a https://myaccount.google.com/security
2. Activar verificación en 2 pasos
3. Ir a "Contraseñas de aplicaciones"
4. Generar contraseña para "Correo"
5. Usar esa contraseña en `spring.mail.password`

### Otros Proveedores

**Outlook/Hotmail:**
```properties
spring.mail.host=smtp-mail.outlook.com
spring.mail.port=587
```

**Yahoo:**
```properties
spring.mail.host=smtp.mail.yahoo.com
spring.mail.port=587
```

**Servidor SMTP Personalizado:**
```properties
spring.mail.host=mail.tudominio.com
spring.mail.port=465
spring.mail.properties.mail.smtp.ssl.enable=true
```

## 5. Configuración de SUNAT

### Credenciales SOL

```properties
# Usuario SOL SUNAT
sunat.sol.user=20523799623MODDATOS

# Clave SOL SUNAT
sunat.sol.password=moddatos

# Certificado digital (.pfx)
sunat.certificate.path=/ruta/certificado.pfx
sunat.certificate.password=contraseña_certificado

# Ambiente (beta o producción)
sunat.environment=beta
```

### Configuración de Certificado Digital

1. Obtener certificado digital de SUNAT o proveedor autorizado
2. Colocar archivo `.pfx` en directorio seguro
3. Configurar ruta absoluta en `sunat.certificate.path`

**Ejemplo:**
```properties
sunat.certificate.path=C:/certificados/empresa.pfx
sunat.certificate.password=MiContraseñaSegura
```

### Endpoints SUNAT

**Ambiente Beta (pruebas):**
```properties
sunat.webservice.url=https://e-beta.sunat.gob.pe/ol-ti-itcpfegem-beta/billService
```

**Ambiente Producción:**
```properties
sunat.webservice.url=https://e-factura.sunat.gob.pe/ol-ti-itcpfegem/billService
```

## 6. Configuración de Archivos Multiparte

```properties
# Habilitar carga de archivos
spring.servlet.multipart.enabled=true

# Tamaño máximo por archivo
spring.servlet.multipart.max-file-size=10MB

# Tamaño máximo de request
spring.servlet.multipart.max-request-size=10MB
```

Ajustar según necesidades:
- PDFs de documentos: 1-5MB
- Imágenes: 2-10MB
- Excel grandes: 10-50MB

## 7. Configuración de Actuator

```properties
# Endpoints a exponer
management.endpoints.web.exposure.include=health,info,metrics

# Puerto de actuator (opcional, diferente al principal)
management.server.port=8082

# Base path
management.endpoints.web.base-path=/actuator
```

### Endpoints Disponibles

- `/actuator/health` - Estado de salud del sistema
- `/actuator/info` - Información de la aplicación
- `/actuator/metrics` - Métricas de rendimiento

## 8. Configuración de Logging

```properties
# Nivel de log general
logging.level.root=INFO

# Log de la aplicación
logging.level.com.ptech.gemp=DEBUG

# Log de SQL (MyBatis)
logging.level.com.ptech.gemp.mappers=DEBUG

# Log de Spring Security
logging.level.org.springframework.security=DEBUG

# Archivo de log
logging.file.name=logs/gemp-backend.log
logging.file.max-size=10MB
logging.file.max-history=30
```

### Niveles de Log por Entorno

| Entorno | Root | Aplicación | SQL | Security |
|---------|------|------------|-----|----------|
| Desarrollo | DEBUG | DEBUG | DEBUG | DEBUG |
| Pruebas | INFO | DEBUG | INFO | INFO |
| Producción | WARN | INFO | WARN | WARN |

## 9. Configuración de CORS

Configurado en `CORSFilter.java`. Para modificar orígenes permitidos:

```java
response.setHeader("Access-Control-Allow-Origin", "http://localhost:4200");
```

Para múltiples orígenes:
```java
String[] allowedOrigins = {"http://localhost:4200", "https://app.miempresa.com"};
```

## 10. Perfiles de Spring

### Desarrollo

Crear `application-dev.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/gemp_dev
logging.level.root=DEBUG
jwt.accessTokenExpirationMs=86400000
```

### Producción

Crear `application-prod.properties`:
```properties
spring.datasource.url=jdbc:postgresql://servidor-prod:5432/gemp
logging.level.root=WARN
jwt.accessTokenExpirationMs=3600000
```

### Activar Perfil

```bash
# Desarrollo
java -jar gemp-backend.jar --spring.profiles.active=dev

# Producción
java -jar gemp-backend.jar --spring.profiles.active=prod
```

## 11. Variables de Entorno

Ejemplo de archivo `.env` para producción:

```bash
# Base de datos
DB_HOST=servidor.dominio.com
DB_PORT=5432
DB_NAME=gemp
DB_USER=usuario_bd
DB_PASSWORD=contraseña_bd

# JWT
JWT_SECRET=clave_secreta_generada_base64
JWT_ACCESS_EXPIRATION=3600000
JWT_REFRESH_EXPIRATION=604800000

# Email
MAIL_HOST=smtp.gmail.com
MAIL_PORT=587
MAIL_USERNAME=correo@empresa.com
MAIL_PASSWORD=contraseña_aplicacion

# SUNAT
SUNAT_SOL_USER=20523799623MODDATOS
SUNAT_SOL_PASSWORD=clave_sol
SUNAT_CERT_PATH=/etc/certificados/empresa.pfx
SUNAT_CERT_PASSWORD=contraseña_certificado
SUNAT_ENVIRONMENT=production
```

Usar en `application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://${DB_HOST}:${DB_PORT}/${DB_NAME}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
```

## 12. Checklist de Configuración Pre-Producción

- [ ] Cambiar `jwt.secret` por una clave segura de 256 bits mínimo
- [ ] Configurar tiempos de expiración JWT apropiados
- [ ] Establecer nivel de log en WARN/INFO
- [ ] Deshabilitar log de SQL de MyBatis
- [ ] Configurar pool de conexiones según carga esperada
- [ ] Configurar CORS con dominios específicos
- [ ] Establecer certificado SUNAT de producción
- [ ] Configurar backup automático de base de datos
- [ ] Configurar SSL/TLS para base de datos remota
- [ ] Proteger archivo application.properties (permisos 600)
- [ ] Usar variables de entorno para credenciales
- [ ] Configurar monitoreo con Actuator
