# Guía de Migración - Spring Boot 1.4 a 3.5

## Resumen Ejecutivo

Migración completa de GEMP Backend desde Spring Boot 1.4.0/Java 8 a Spring Boot 3.5.0/Java 21, incluyendo la eliminación de OAuth2 Resource Server e implementación de autenticación basada en JWT.

## Cambios de Versiones

### Framework y Runtime
- Spring Boot: 1.4.0 → 3.5.0
- Java: 8 → 21 LTS
- Spring Security: 4.x → 6.x
- Jakarta EE: javax.* → jakarta.*

### Base de Datos y Persistencia
- PostgreSQL Driver: 9.1 → 42.7.3
- MyBatis Spring Boot Starter: 1.1.1 → 3.0.3
- HikariCP: Configurado como pool de conexiones
- Esquema de base de datos: Sin modificaciones

### Bibliotecas y Dependencias
- JasperReports: 5.0.4 → 6.21.2
- Apache POI: 3.10 → 5.2.5
- iText: 2.1.7 → OpenPDF 1.3.34
- Commons FileUpload: 1.2.2 → 1.5
- Gson: 2.10.1
- JWT: jjwt-api 0.12.5, jjwt-impl 0.12.5, jjwt-jackson 0.12.5

## Cambios en Sistema de Autenticación

### Implementación Anterior (OAuth2 Resource Server)
Sistema basado en Spring Security OAuth2 con configuración de authorization server, client credentials y resource server protection.

### Implementación Actual (JWT)
Autenticación basada en JWT con access y refresh tokens. Spring Security 6 utiliza patrón SecurityFilterChain con filtro JWT personalizado.

**Componentes Principales:**
- JwtTokenProvider: Generación y validación de tokens
- JwtAuthenticationFilter: Filtro de autenticación por request
- JwtAuthenticationEntryPoint: Manejo de errores 401
- BCrypt: Strength 10 (preservado para compatibilidad)
- Validación refresh token: Máximo 30 días desde emisión

## Cambios en Endpoints de API

### Migración de Endpoint de Autenticación

**Endpoint OAuth2 Anterior:**
```
POST /oauth/token
Content-Type: application/x-www-form-urlencoded
Body: grant_type=password&username={user}&password={pass}&client_id={id}&client_secret={secret}
```

**Endpoint JWT Actual:**
```
POST /api/auth/login
Content-Type: application/json
Body: {"username": "admin", "password": "admin123"}
```

### Cambios en Formato de Respuesta

**Respuesta JWT Actual:**
```json
{
  "accessToken": "eyJhbGc...",
  "refreshToken": "eyJhbGc...",
  "expiresIn": 79200,
  "tokenType": "Bearer",
  "userId": 1,
  "username": "admin",
  "role": "ROLE_ADMIN"
}
```

**Campos de Respuesta:**
- accessToken: Token JWT de acceso (22 horas de validez)
- refreshToken: Token JWT de renovación (30 días máximo)
- expiresIn: Expiración del token en segundos
- tokenType: Siempre "Bearer"
- userId: Identificador de usuario en base de datos
- username: Nombre de usuario
- role: Rol del usuario

### Uso del Token

Todas las peticiones autenticadas deben incluir el token JWT en el header Authorization:

```
Authorization: Bearer {accessToken}
```

### Nuevos Endpoints

**Renovación de Token:**
```
POST /api/auth/refresh
Content-Type: application/json
Body: {"refreshToken": "eyJhbGc..."}
```

Validaciones realizadas:
- Token no expirado
- Token no mayor a 30 días desde emisión
- Tipo de token correcto (refresh)

**Validación de Token:**
```
POST /api/auth/check
Content-Type: application/json
Body: {"token": "eyJhbGc..."}
```

Respuesta:
```json
{
  "valid": true,
  "expired": false,
  "message": "Token válido y activo",
  "userId": 1,
  "username": "admin",
  "role": "ROLE_ADMIN"
}
```

## Cambios en Estructura de Código

### Archivos Nuevos

```
src/main/java/com/ptech/gemp/
├── config/security/
│   ├── JwtTokenProvider.java
│   └── JwtAuthenticationFilter.java
├── dto/
│   ├── LoginRequest.java
│   ├── RefreshTokenRequest.java
│   ├── JwtAuthResponse.java
│   └── TokenCheckResponse.java
└── controller/
    └── AuthController.java
```

### Archivos Eliminados

- AuthorizationServerConfiguration.java
- OAuth2AuthorizationServerConfig.java
- OAuth2ResourceServerConfig.java
- CORSFilter.java (reemplazado por bean en SecurityConfig)

### Configuraciones Modificadas

**SecurityConfig.java:**
- Eliminado: Herencia de WebSecurityConfigurerAdapter
- Agregado: Método bean SecurityFilterChain
- Agregado: Bean CorsConfigurationSource
- Agregado: Integración de filtro JWT
- Agregado: Configuración JwtAuthenticationEntryPoint

**JdbcConfig.java:**
- Eliminado: DriverManagerDataSource
- Eliminado: Bean TokenStore (OAuth2)
- Agregado: Configuración HikariDataSource
- Agregado: Anotación @MapperScan

**GempApplication.java:**
- Eliminado: Configuraciones de anotaciones complejas
- Simplificado: Única anotación @SpringBootApplication

## Migración de Estructura de Paquetes

**Anterior:** org.gteperu.erp.everest  
**Actual:** com.ptech.gemp

**Archivos Afectados:** 261 archivos Java
**Cambios de Imports:** Todos javax.* → jakarta.*

## Seguridad y Autorización

### Gestión de Usuarios
El sistema de autenticación y autorización se mantiene sin cambios:
- Tabla users con campo role preservado
- Relación con tabla perfiles mantenida
- Campo perfil_admin preservado
- UserService carga roles usando lógica original

### Encriptación de Contraseñas
- BCrypt strength 10 preservado
- Contraseñas de usuarios existentes siguen siendo válidas
- No se requiere re-hash de contraseñas
- Nuevos usuarios usan la misma configuración BCrypt

## Configuración de Base de Datos

### Pool de Conexiones
**Anterior:** DriverManagerDataSource (simple)  
**Actual:** HikariCP (production-grade)

**Propiedades de Configuración:**
- Tamaño máximo del pool: 10 conexiones
- Mínimo idle: 5 conexiones
- Timeout de conexión: 30000ms
- Timeout idle: 600000ms

### Configuración MyBatis
Mantenido sin migración a JPA:
- Mapper scan: com.ptech.gemp.mappers
- Type aliases package: com.ptech.gemp.domain
- Ubicaciones de XML mappers preservadas
- Todas las consultas SQL sin cambios

## Propiedades de Configuración

### Configuración JWT
```properties
jwt.secret=temporalSecretKeyForDevelopment2026MustChangeInProduction!@#$%
jwt.expiration=79200000
jwt.refresh.expiration=2592000000
```

**Requisitos de Producción:**
- Cambiar jwt.secret a valor aleatorio criptográficamente seguro
- Almacenar secretos en variables de entorno o vault seguro
- Usar secreto mínimo de 256 bits para algoritmo HS512

### Configuración CORS
Configuración actual permite todos los orígenes para desarrollo:
```java
configuration.setAllowedOrigins(Arrays.asList("*"));
configuration.setAllowedMethods(Arrays.asList("*"));
configuration.setAllowedHeaders(Arrays.asList("*"));
```

**Requisitos de Producción:**
- Restringir allowedOrigins a URLs específicas del frontend
- Limitar allowedMethods a métodos HTTP requeridos
- Especificar allowedHeaders exactos

### Conexión a Base de Datos
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/gemp_db
spring.datasource.username=gemp_user
spring.datasource.password=gemp$123
```

**Requisitos de Producción:**
- Externalizar credenciales usando variables de entorno
- Usar encriptación de conexión (SSL/TLS)
- Implementar política de rotación de credenciales

## Compatibilidad

### Componentes Compatibles
- Usuarios existentes en base de datos
- Hashes de contraseñas BCrypt
- Estructura de roles y perfiles
- Endpoints REST bajo /api/** (excepto autenticación)
- Mappers y queries MyBatis
- Plantillas JasperReports
- Configuración de servicio de email
- Funcionalidad de carga de archivos

### Cambios Incompatibles (Requieren Actualización Frontend)
- Endpoint de autenticación: /oauth/token → /api/auth/login
- Endpoint de verificación: /oauth/check_token → /api/auth/check
- Formato de respuesta: Estándar OAuth2 → Respuesta JWT personalizada
- Client credentials: Eliminado (ya no requerido)
- Formato de header de token: Sin cambios (Bearer token)

## Notas sobre Migración Apache POI

### Cambios Incompatibles en API
Debido a la actualización de Apache POI de 3.10 a 5.2.5, ciertos servicios decompilados de generación de Excel contienen errores de compilación:

**Archivos Afectados:**
- ExcelServiceImpl.java (200+ errores)
- ExcelStyleServiceImpl.java (194 errores)

**Estrategia de Resolución:**
- Código original respaldado en archivos .java.backup
- Implementaciones stub creadas retornando workbooks vacíos
- Requiere reimplementación completa usando API POI 5.2.5

**Cambios Principales en API POI:**
- CellType: constantes int → enum CellType
- FillPatternType: constantes short → enum FillPatternType
- HorizontalAlignment: constantes short → enum HorizontalAlignment
- IndexedColors: Algunas constantes renombradas o eliminadas

Consultar MIGRACION.md para guía detallada de migración POI.

## Compilación de Aplicación

### Estado de Build
- Total de archivos Java: 261
- Errores de compilación: 0
- Estado de build: SUCCESS
- Compilación de tests: Omitida durante migración
- Formato de paquete: JAR ejecutable

## Checklist de Despliegue en Producción

### Seguridad
- Reemplazar jwt.secret con valor aleatorio seguro
- Externalizar todas las credenciales a variables de entorno
- Configurar HTTPS/TLS para todos los endpoints
- Restringir CORS a orígenes específicos
- Habilitar protección CSRF para endpoints no-API
- Configurar rate limiting para endpoints de autenticación
- Implementar blacklist de tokens para funcionalidad de logout

### Base de Datos
- Configurar SSL para conexiones de base de datos
- Ajustar tamaño de pool HikariCP basado en pruebas de carga
- Habilitar logging de queries para período inicial
- Configurar query de validación de conexión
- Establecer estrategia de backup de base de datos

### Monitoreo
- Configurar logging de aplicación (Logback)
- Habilitar endpoints de Spring Boot Actuator selectivamente
- Configurar monitoreo de health check
- Configurar recolección de métricas
- Implementar sistema de alertas para errores

## Problemas Conocidos y Limitaciones

### Generación de Reportes Excel
Los endpoints de generación de reportes Excel retornan workbooks vacíos debido a implementaciones stub. Endpoints afectados:
- Flujo de caja mensual
- Flujo de caja semanal
- Estado de resultados
- Cuentas por pagar
- Cuentas por cobrar
- Distribución de ventas
- Reportes de centros de costo

Requiere reimplementación manual con API Apache POI 5.2.5.

### Testing
Tests unitarios y de integración no fueron actualizados durante la migración. Suite de tests requiere revisión y actualizaciones para:
- Flujos de autenticación JWT
- Nueva configuración de seguridad
- Dependencias actualizadas

## Estadísticas de Migración

- Archivos Java migrados: 261
- Correcciones de encoding: 254 archivos (UTF-8 sin BOM)
- Errores de compilación iniciales: ~400
- Errores de compilación finales: 0
- Métodos de servicio stubbed: 35 (9 + 26)
- Esfuerzo estimado de reimplementación: 40-60 horas

## Referencias

- Documentación Spring Boot 3.5.0: https://docs.spring.io/spring-boot/docs/3.5.0/reference/
- Referencia Spring Security 6: https://docs.spring.io/spring-security/reference/6.0/index.html
- Documentación Apache POI 5.2.5: https://poi.apache.org/
- Notas de Lanzamiento Java 21: https://openjdk.org/projects/jdk/21/
- JWT RFC 7519: https://tools.ietf.org/html/rfc7519

---

**Período de Migración:** Febrero 2026  
**Versión Origen:** Spring Boot 1.4.0, Java 8, OAuth2 Resource Server  
**Versión Destino:** Spring Boot 3.5.0, Java 21, JWT Authentication  
**Herramienta de Decompilación:** FernFlower  
**Proyecto:** GEMP Backend (com.ptech.gemp)
