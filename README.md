# GEMP Backend - Sistema de Gestión Empresarial

## Descripción

Sistema ERP (Enterprise Resource Planning) desarrollado para empresas peruanas que requieren gestión integral de operaciones comerciales, contabilidad y facturación electrónica con SUNAT.

El sistema proporciona:
- Gestión de clientes y proveedores
- Control de productos e inventario
- Registro de ingresos y egresos
- Plan de cuentas contable
- Centros de costo
- Documentos comerciales (facturas, boletas, notas)
- Facturación electrónica SUNAT
- Reportes financieros y operativos
- Gestión multiempresa

## Tecnologías

- **Java:** 21 LTS
- **Spring Boot:** 3.5.0
- **Seguridad:** JWT (JSON Web Tokens)
- **Base de datos:** PostgreSQL 42.7.3
- **Persistencia:** MyBatis 3.0.3
- **Reportes:** JasperReports 6.21.2, Apache POI 5.2.5
- **PDF:** OpenPDF 1.3.34
- **Email:** Spring Mail con SMTP

## Requisitos Previos

- Java 21 LTS o superior
- Maven 3.6 o superior
- PostgreSQL 12 o superior
- IDE compatible (IntelliJ IDEA, Eclipse, VS Code)

## Instalación

### 1. Clonar el Repositorio

```bash
cd gemp-backend
```

### 2. Configurar Base de Datos

Editar `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/gemp
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

### 3. Configurar JWT

**IMPORTANTE:** Cambiar la clave secreta en producción:

```properties
jwt.secret=CambiarEstaClaveEnProduccionPorUnaSegura256BitsMinimo!@#$%
jwt.accessTokenExpirationMs=79200000
jwt.refreshTokenExpirationMs=2592000000
```

### 4. Configurar Correo Electrónico

```properties
spring.mail.username=tu_correo@gmail.com
spring.mail.password=tu_contraseña_aplicacion
```

### 5. Compilar el Proyecto

```bash
mvn clean install
```

## Ejecución

### Modo Desarrollo

```bash
mvn spring-boot:run
```

### Modo Producción

```bash
java -jar target/gemp-backend-1.0.0.jar
```

El servidor se ejecutará en: `http://localhost:8081`

## Estructura del Proyecto

```
gemp-backend/
├── src/main/java/com/ptech/gemp/
│   ├── config/              # Configuración (Security, JWT, Database)
│   ├── controller/          # Controladores REST (56 endpoints)
│   ├── domain/              # Entidades del dominio
│   ├── dto/                 # Objetos de transferencia de datos
│   ├── exception/           # Manejo de excepciones
│   ├── mail/                # Servicios de correo
│   ├── mappers/             # Interfaces MyBatis
│   ├── service/             # Lógica de negocio
│   ├── threads/             # Procesamiento asíncrono
│   └── utils/               # Utilidades
├── src/main/resources/
│   ├── application.properties
│   ├── schema.sql
│   └── mappers/             # XMLs de MyBatis
└── pom.xml
```

## Endpoints Principales

- **Autenticación:** `/api/auth/login`, `/api/auth/refresh`
- **Clientes:** `/api/cliente`
- **Productos:** `/api/producto`
- **Documentos:** `/api/documento`
- **Ingresos:** `/api/ingreso`
- **Egresos:** `/api/egreso`
- **Reportes:** `/api/reporte`

Ver documentación completa en [API.md](API.md)

## Variables de Entorno Críticas

```bash
# Base de datos
DB_HOST=localhost
DB_PORT=5432
DB_NAME=gemp
DB_USER=postgres
DB_PASSWORD=secure_password

# JWT
JWT_SECRET=clave_secreta_segura_256bits_minimo
JWT_ACCESS_EXPIRATION=79200000
JWT_REFRESH_EXPIRATION=2592000000

# Email
MAIL_USERNAME=correo@empresa.com
MAIL_PASSWORD=contraseña_aplicacion

# SUNAT (opcional)
SUNAT_SOL_USER=usuario_sol
SUNAT_SOL_PASSWORD=contraseña_sol
```

## Actuator Endpoints

Disponibles en `/actuator`:
- `/actuator/health` - Estado del servidor
- `/actuator/info` - Información de la aplicación
- `/actuator/metrics` - Métricas del sistema

## Documentación Adicional

- [MIGRACION.md](MIGRACION.md) - Proceso de migración Spring Boot 1.4 → 3.5
- [TABLAS.md](TABLAS.md) - Documentación de tablas de base de datos
- [API.md](API.md) - Documentación completa de endpoints
- [CONFIGURACION.md](CONFIGURACION.md) - Guía de configuración detallada
- [ARQUITECTURA.md](ARQUITECTURA.md) - Arquitectura técnica del sistema
- [DESARROLLO.md](DESARROLLO.md) - Guía para desarrolladores

## Seguridad

El sistema implementa:
- Autenticación JWT con access/refresh tokens
- Filtros de seguridad Spring Security
- CORS configurado
- Protección CSRF deshabilitada (API REST)
- Validación de tokens en cada request

## Contacto y Soporte

Para consultas técnicas o reportar problemas, contactar al equipo de desarrollo.

## Licencia

Propiedad de la empresa. Todos los derechos reservados.
3. **CORS**: Actualmente permite todos los orígenes (`*`). Restringir en producción
4. **Roles y Perfiles**: Sistema de roles/perfiles original mantenido sin cambios
5. **MyBatis**: No se migró a JPA, se mantiene MyBatis como en original

## 🚨 Seguridad

### Para Producción:

1. Cambiar `jwt.secret` a valor aleatorio fuerte (256+ bits)
2. Usar variables de entorno para credenciales:
   ```bash
   export DB_PASSWORD=your_secure_password
   export JWT_SECRET=your_jwt_secret
   ```
3. Configurar CORS específico (no `*`)
4. Habilitar HTTPS
5. Configurar rate limiting en endpoints de login
6. Implementar logging de intentos de autenticación fallidos

## 📞 Soporte

Para problemas o preguntas sobre la migración, revisar:
- Logs en `logs/` (configurado en logback.xml)
- Actuator health: `http://localhost:8081/actuator/health`
- Métricas: `http://localhost:8081/actuator/metrics`

---

**Versión**: 1.0.0  
**Fecha de Migración**: Febrero 2026  
**Stack**: Spring Boot 3.5.0 | Java 21 | PostgreSQL | MyBatis | JWT
