# Arquitectura Técnica - GEMP Backend

## Visión General

Sistema ERP basado en arquitectura en capas (layered architecture) con Spring Boot 3.5 y Java 21, siguiendo principios de separación de responsabilidades y persistencia con MyBatis.

## Patrón Arquitectónico

### Arquitectura en Capas

```
┌─────────────────────────────────────┐
│   Capa de Presentación (REST API)   │
│         Controllers                  │
└─────────────────┬───────────────────┘
                  │
┌─────────────────▼───────────────────┐
│      Capa de Lógica de Negocio     │
│         Services                     │
└─────────────────┬───────────────────┘
                  │
┌─────────────────▼───────────────────┐
│      Capa de Acceso a Datos        │
│    Mappers (MyBatis Interfaces)     │
└─────────────────┬───────────────────┘
                  │
┌─────────────────▼───────────────────┐
│         Base de Datos               │
│         PostgreSQL                   │
└─────────────────────────────────────┘
```

## Estructura de Paquetes

```
com.ptech.gemp/
├── config/                    # Configuración del sistema
│   ├── security/             # Seguridad y JWT
│   │   ├── JwtTokenProvider.java
│   │   ├── JwtAuthenticationFilter.java
│   │   └── CustomUserDetailsService.java
│   ├── SecurityConfig.java   # Configuración Spring Security
│   └── JdbcConfig.java       # Configuración DataSource
│
├── controller/               # Capa de presentación (REST)
│   ├── AuthController.java
│   ├── _ClienteRestController.java
│   ├── _ProductoRestController.java
│   └── ... (56 controladores)
│
├── service/                  # Lógica de negocio
│   ├── ClienteService.java
│   ├── ProductoService.java
│   └── ...
│
├── mappers/                  # Interfaces MyBatis (DAO)
│   ├── _ClientesMapper.java
│   ├── _ProductoMapper.java
│   └── ...
│
├── domain/                   # Entidades de dominio
│   ├── Users.java
│   ├── _Clientes.java
│   ├── _Producto.java
│   └── ... (184 entidades)
│
├── dto/                      # Objetos de transferencia
│   ├── LoginRequest.java
│   ├── JwtAuthResponse.java
│   └── ...
│
├── exception/                # Manejo de excepciones
│   ├── GlobalExceptionHandler.java
│   └── ...
│
├── mail/                     # Servicios de correo
│   └── MailService.java
│
├── threads/                  # Procesamiento asíncrono
│   └── ...
│
└── utils/                    # Utilidades
    └── ...
```

## Flujo de Request/Response

### Flujo Normal

```
1. Cliente HTTP
   ↓
2. CORSFilter (filtro CORS)
   ↓
3. JwtAuthenticationFilter (validación token)
   ↓
4. Spring Security FilterChain
   ↓
5. Controller (endpoint REST)
   ↓
6. Service (lógica de negocio)
   ↓
7. Mapper (interface MyBatis)
   ↓
8. MyBatis XML Mapper
   ↓
9. PostgreSQL
   ↓
10. Response JSON
```

### Ejemplo Concreto: Listar Clientes

```java
// 1. Request HTTP
GET /api/cliente/list?compania=1

// 2. Controller
@RestController
@RequestMapping("/api/cliente")
public class _ClienteRestController {
    
    @Autowired
    private ClienteService clienteService;
    
    @GetMapping("/list")
    public ResponseEntity<List<_Clientes>> list(@RequestParam Long compania) {
        return ResponseEntity.ok(clienteService.listarPorCompania(compania));
    }
}

// 3. Service
@Service
public class ClienteService {
    
    @Autowired
    private _ClientesMapper clientesMapper;
    
    public List<_Clientes> listarPorCompania(Long compania) {
        return clientesMapper.findByCompania(compania);
    }
}

// 4. Mapper Interface
public interface _ClientesMapper {
    List<_Clientes> findByCompania(Long compania);
}

// 5. MyBatis XML (mappers/ClientesMapper.xml)
<select id="findByCompania" resultType="com.ptech.gemp.domain._Clientes">
    SELECT * FROM clientes WHERE idcompania = #{compania}
</select>

// 6. Response JSON
[
  {
    "id": 1,
    "ruc": "20523799623",
    "razonsocial": "EMPRESA SAC"
  }
]
```

## Seguridad - Flujo de Autenticación JWT

### Login

```
1. POST /api/auth/login
   Body: {username, password}
   ↓
2. AuthController.login()
   ↓
3. AuthenticationManager.authenticate()
   ↓
4. CustomUserDetailsService.loadUserByUsername()
   ↓
5. UsersMapper.findByUsername()
   ↓
6. PasswordEncoder.matches(password, hashedPassword)
   ↓
7. JwtTokenProvider.generateAccessToken(username)
   ↓
8. JwtTokenProvider.generateRefreshToken(username)
   ↓
9. Response: {accessToken, refreshToken, expiresIn}
```

### Request Autenticado

```
1. Request con Header: Authorization: Bearer {token}
   ↓
2. JwtAuthenticationFilter.doFilterInternal()
   ↓
3. JwtTokenProvider.validateToken(token)
   ↓
4. JwtTokenProvider.getUsernameFromToken(token)
   ↓
5. CustomUserDetailsService.loadUserByUsername()
   ↓
6. SecurityContextHolder.setAuthentication()
   ↓
7. Continúa a Controller
```

## Patrones de Diseño Utilizados

### 1. Dependency Injection (DI)

Spring gestiona todas las dependencias con `@Autowired`:

```java
@Service
public class ClienteService {
    @Autowired
    private _ClientesMapper clientesMapper;
}
```

### 2. Data Transfer Object (DTO)

Separación entre entidades de dominio y objetos de transferencia:

```java
// DTO para autenticación
public class LoginRequest {
    private String username;
    private String password;
}

// DTO para respuesta
public class JwtAuthResponse {
    private String accessToken;
    private String refreshToken;
    private String tokenType;
    private long expiresIn;
}
```

### 3. Repository Pattern (Mapper)

MyBatis implementa el patrón Repository:

```java
public interface _ClientesMapper {
    List<_Clientes> findAll();
    _Clientes findById(Long id);
    void insert(_Clientes cliente);
    void update(_Clientes cliente);
    void delete(Long id);
}
```

### 4. Filter Chain Pattern

Cadena de filtros para seguridad:

```
CORSFilter → JwtAuthenticationFilter → Spring Security Filters → Controller
```

### 5. Service Layer Pattern

Lógica de negocio encapsulada en servicios:

```java
@Service
@Transactional
public class DocumentoService {
    public _DocumentoGemp generarFactura(FacturaRequest request) {
        // Validaciones
        // Cálculos de impuestos
        // Generación de número correlativo
        // Persistencia
        return documento;
    }
}
```

## Tecnologías y Frameworks

### Core

| Tecnología | Versión | Uso |
|------------|---------|-----|
| Java | 21 LTS | Lenguaje base |
| Spring Boot | 3.5.0 | Framework principal |
| Spring Security | 6.x | Seguridad y autenticación |
| MyBatis | 3.0.3 | ORM y persistencia |
| PostgreSQL | 42.7.3 | Base de datos |

### Seguridad

| Tecnología | Versión | Uso |
|------------|---------|-----|
| jjwt-api | 0.12.5 | JWT tokens |
| jjwt-impl | 0.12.5 | Implementación JWT |
| jjwt-jackson | 0.12.5 | Serialización JSON |
| BCrypt | - | Hash de contraseñas |

### Reportes

| Tecnología | Versión | Uso |
|------------|---------|-----|
| JasperReports | 6.21.2 | Generación de reportes |
| Apache POI | 5.2.5 | Generación de Excel |
| OpenPDF | 1.3.34 | Generación de PDF |

### Utilidades

| Tecnología | Versión | Uso |
|------------|---------|-----|
| Lombok | - | Reducción boilerplate |
| Jackson | - | JSON serialización |
| Commons FileUpload | 1.5 | Carga de archivos |

## Configuración de Seguridad

### SecurityConfig.java

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {
        http
            .csrf(csrf -> csrf.disable())
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()
                .anyRequest().authenticated()
            )
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .addFilterBefore(jwtAuthenticationFilter(), 
                UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
}
```

### JwtTokenProvider

Responsabilidades:
- Generar access tokens
- Generar refresh tokens
- Validar tokens
- Extraer información de tokens (username, expiración)
- Manejar excepciones de tokens inválidos/expirados

## MyBatis - Mapeo Objeto-Relacional

### Configuración

```properties
mybatis.type-aliases-package=com.ptech.gemp.domain
mybatis.mapper-locations=classpath:mappers/*.xml
mybatis.configuration.map-underscore-to-camel-case=true
```

### Mapper XML Ejemplo

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE mapper PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN"
        "http://mybatis.org/dtd/mybatis-3-mapper.dtd">

<mapper namespace="com.ptech.gemp.mappers._ClientesMapper">
    
    <resultMap id="ClienteResultMap" type="_Clientes">
        <id property="id" column="id"/>
        <result property="ruc" column="ruc"/>
        <result property="razonsocial" column="razonsocial"/>
    </resultMap>
    
    <select id="findByCompania" resultMap="ClienteResultMap">
        SELECT * FROM clientes WHERE idcompania = #{compania}
    </select>
    
    <insert id="insert" parameterType="_Clientes" useGeneratedKeys="true" keyProperty="id">
        INSERT INTO clientes (ruc, razonsocial, idcompania)
        VALUES (#{ruc}, #{razonsocial}, #{idcompania})
    </insert>
</mapper>
```

## Manejo de Errores

### GlobalExceptionHandler

```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(EntityNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(new ErrorResponse(ex.getMessage()));
    }
    
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleBadCredentials(BadCredentialsException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
            .body(new ErrorResponse("Credenciales inválidas"));
    }
}
```

## Pool de Conexiones - HikariCP

```properties
spring.datasource.hikari.maximum-pool-size=10
spring.datasource.hikari.minimum-idle=5
spring.datasource.hikari.connection-timeout=30000
spring.datasource.hikari.idle-timeout=600000
spring.datasource.hikari.max-lifetime=1800000
```

Dimensionamiento recomendado:
- **Desarrollo:** max-pool-size=5
- **Pruebas:** max-pool-size=10
- **Producción baja carga:** max-pool-size=20
- **Producción alta carga:** max-pool-size=50+

Fórmula: `pool_size = (core_count * 2) + effective_spindle_count`

## Procesamiento Asíncrono

Para operaciones de larga duración (envío de emails, generación de reportes grandes):

```java
@Service
public class MailService {
    
    @Async
    public CompletableFuture<Void> enviarCorreoAsync(String destinatario, String mensaje) {
        // Envío de correo
        return CompletableFuture.completedFuture(null);
    }
}
```

## Consideraciones de Rendimiento

### Caché

Implementar caché para datos frecuentemente consultados:

```java
@Service
public class ParametroService {
    
    @Cacheable(value = "parametros", key = "#codigo")
    public Parametro obtenerPorCodigo(String codigo) {
        return parametroMapper.findByCodigo(codigo);
    }
}
```

### Paginación

Para consultas de grandes volúmenes:

```xml
<select id="findByCompaniaPaginado" resultMap="ClienteResultMap">
    SELECT * FROM clientes 
    WHERE idcompania = #{compania}
    ORDER BY razonsocial
    LIMIT #{limit} OFFSET #{offset}
</select>
```

### Índices de Base de Datos

Asegurar índices en columnas frecuentemente consultadas:

```sql
CREATE INDEX idx_clientes_compania ON clientes(idcompania);
CREATE INDEX idx_documento_fecha ON documento_gemp(fechaemision);
CREATE INDEX idx_producto_codigo ON producto(codigo);
```

## Monitoreo y Observabilidad

### Actuator Endpoints

- `/actuator/health` - Estado de salud
- `/actuator/metrics` - Métricas de rendimiento
- `/actuator/info` - Información de la aplicación

### Logging

Niveles configurados por paquete:

```properties
logging.level.com.ptech.gemp.controller=INFO
logging.level.com.ptech.gemp.service=DEBUG
logging.level.com.ptech.gemp.mappers=WARN
```

## Escalabilidad

El sistema es stateless (sin estado de sesión) gracias a JWT, lo que permite:

- **Escalamiento horizontal:** Múltiples instancias del backend
- **Load balancing:** Nginx, Apache, AWS ELB
- **Despliegue en contenedores:** Docker, Kubernetes

Ejemplo Docker Compose:

```yaml
services:
  gemp-backend-1:
    image: gemp-backend:1.0.0
    ports:
      - "8081:8081"
  
  gemp-backend-2:
    image: gemp-backend:1.0.0
    ports:
      - "8082:8081"
  
  nginx:
    image: nginx
    ports:
      - "80:80"
```

## Decisiones Arquitectónicas Clave

### 1. MyBatis vs JPA

**Decisión:** MyBatis

**Razones:**
- Control total sobre SQL
- Mejor rendimiento en consultas complejas
- Mapeo flexible para queries nativas
- Legacy code originalmente con MyBatis

### 2. JWT vs Sessions

**Decisión:** JWT

**Razones:**
- Stateless (escalabilidad)
- No requiere almacenamiento de sesiones
- Compatible con arquitecturas de microservicios
- Simplifica load balancing

### 3. Arquitectura en Capas vs Hexagonal

**Decisión:** Capas tradicionales

**Razones:**
- Simplicidad para equipo pequeño
- Patrón bien conocido
- Suficiente para escala actual
- Menor curva de aprendizaje

## Limitaciones Actuales

1. **Código Descompilado:** Algunos archivos provienen de descompilación (FernFlower), con nombres de variables no descriptivos
2. **Stubs POI:** ExcelServiceImpl y ExcelStyleServiceImpl son stubs debido a breaking changes de POI 3.x → 5.x
3. **No hay Tests:** El proyecto migrado no incluye tests unitarios o de integración
4. **Hardcoded Values:** Algunos valores están hardcoded que deberían estar en configuración
5. **Internacionalización:** Mensajes en español sin soporte i18n

## Roadmap Técnico Sugerido

1. Implementar tests unitarios (JUnit 5, Mockito)
2. Completar implementación de servicios Excel (POI 5.2.5)
3. Añadir caché con Redis
4. Implementar rate limiting
5. Añadir documentación OpenAPI/Swagger
6. Implementar auditoría de cambios
7. Añadir health checks avanzados
8. Implementar circuit breakers (Resilience4j)
