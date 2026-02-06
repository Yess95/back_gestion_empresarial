# Guía de Desarrollo - GEMP Backend

## Configuración del Entorno de Desarrollo

### Requisitos

- **Java JDK:** 21 LTS
- **Maven:** 3.6+
- **IDE:** IntelliJ IDEA (recomendado), Eclipse, VS Code
- **PostgreSQL:** 12+
- **Git:** Para control de versiones
- **Postman/Insomnia:** Para pruebas de API

### Configuración de IntelliJ IDEA

1. Abrir proyecto como Maven Project
2. Configurar JDK 21: File → Project Structure → Project SDK
3. Habilitar anotaciones: Settings → Build, Execution, Deployment → Compiler → Annotation Processors
4. Instalar plugins recomendados:
   - Lombok
   - MyBatis
   - Database Navigator

### Configuración de VS Code

1. Instalar extensiones:
   - Extension Pack for Java (Microsoft)
   - Spring Boot Extension Pack (VMware)
   - MyBatis
2. Configurar Java 21 en `settings.json`:
```json
{
  "java.configuration.runtimes": [
    {
      "name": "JavaSE-21",
      "path": "/ruta/a/jdk-21"
    }
  ]
}
```

### Importar Base de Datos

```bash
# Crear base de datos
psql -U postgres -c "CREATE DATABASE gemp_dev;"

# Importar schema
psql -U postgres -d gemp_dev -f src/main/resources/schema.sql
psql -U postgres -d gemp_dev -f src/main/resources/schema2.sql

# Verificar
psql -U postgres -d gemp_dev -c "\dt"
```

## Estructura del Código

### Convenciones de Nombres

| Tipo | Patrón | Ejemplo |
|------|--------|---------|
| Controller | `*RestController.java` | `_ClienteRestController.java` |
| Service | `*Service.java` | `ClienteService.java` |
| Mapper (Interface) | `*Mapper.java` | `_ClientesMapper.java` |
| Mapper (XML) | `*Mapper.xml` | `ClientesMapper.xml` |
| Domain | Prefijo `_` si viene de BD | `_Clientes.java` |
| DTO | Sufijo según tipo | `LoginRequest.java`, `JwtAuthResponse.java` |

**Nota:** El prefijo `_` en algunas clases es un artefacto de la descompilación con FernFlower.

### Paquetes

```
com.ptech.gemp/
├── config/           # Configuraciones (no tocar sin supervisión)
├── controller/       # Nuevos endpoints REST aquí
├── service/          # Lógica de negocio aquí
├── mappers/          # Interfaces de BD aquí
├── domain/           # Entidades (normalmente no se crean nuevas)
├── dto/              # DTOs para requests/responses
├── exception/        # Excepciones personalizadas
├── mail/             # Servicios de email
├── threads/          # Tareas asíncronas
└── utils/            # Clases de utilidad
```

## Cómo Agregar un Nuevo Endpoint

### 1. Crear Entidad de Dominio (si no existe)

```java
package com.ptech.gemp.domain;

public class Proveedor {
    private Long id;
    private String ruc;
    private String razonSocial;
    private String direccion;
    private Long idcompania;
    
    // Getters y setters
}
```

### 2. Crear Mapper Interface

```java
package com.ptech.gemp.mappers;

import com.ptech.gemp.domain.Proveedor;
import java.util.List;

public interface ProveedorMapper {
    List<Proveedor> findByCompania(Long idcompania);
    Proveedor findById(Long id);
    void insert(Proveedor proveedor);
    void update(Proveedor proveedor);
    void delete(Long id);
}
```

### 3. Crear Mapper XML

Crear `src/main/resources/mappers/ProveedorMapper.xml`:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE mapper PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN"
        "http://mybatis.org/dtd/mybatis-3-mapper.dtd">

<mapper namespace="com.ptech.gemp.mappers.ProveedorMapper">
    
    <resultMap id="ProveedorResultMap" type="Proveedor">
        <id property="id" column="id"/>
        <result property="ruc" column="ruc"/>
        <result property="razonSocial" column="razon_social"/>
        <result property="direccion" column="direccion"/>
        <result property="idcompania" column="idcompania"/>
    </resultMap>
    
    <select id="findByCompania" resultMap="ProveedorResultMap">
        SELECT id, ruc, razon_social, direccion, idcompania
        FROM proveedores
        WHERE idcompania = #{idcompania}
        ORDER BY razon_social
    </select>
    
    <select id="findById" resultMap="ProveedorResultMap">
        SELECT * FROM proveedores WHERE id = #{id}
    </select>
    
    <insert id="insert" parameterType="Proveedor" useGeneratedKeys="true" keyProperty="id">
        INSERT INTO proveedores (ruc, razon_social, direccion, idcompania)
        VALUES (#{ruc}, #{razonSocial}, #{direccion}, #{idcompania})
    </insert>
    
    <update id="update" parameterType="Proveedor">
        UPDATE proveedores
        SET ruc = #{ruc},
            razon_social = #{razonSocial},
            direccion = #{direccion}
        WHERE id = #{id}
    </update>
    
    <delete id="delete">
        DELETE FROM proveedores WHERE id = #{id}
    </delete>
    
</mapper>
```

### 4. Crear Service

```java
package com.ptech.gemp.service;

import com.ptech.gemp.domain.Proveedor;
import com.ptech.gemp.mappers.ProveedorMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProveedorService {
    
    @Autowired
    private ProveedorMapper proveedorMapper;
    
    public List<Proveedor> listarPorCompania(Long idcompania) {
        return proveedorMapper.findByCompania(idcompania);
    }
    
    public Proveedor obtenerPorId(Long id) {
        Proveedor proveedor = proveedorMapper.findById(id);
        if (proveedor == null) {
            throw new RuntimeException("Proveedor no encontrado");
        }
        return proveedor;
    }
    
    public Proveedor guardar(Proveedor proveedor) {
        if (proveedor.getId() == null) {
            proveedorMapper.insert(proveedor);
        } else {
            proveedorMapper.update(proveedor);
        }
        return proveedor;
    }
    
    public void eliminar(Long id) {
        proveedorMapper.delete(id);
    }
}
```

### 5. Crear Controller

```java
package com.ptech.gemp.controller;

import com.ptech.gemp.domain.Proveedor;
import com.ptech.gemp.service.ProveedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proveedor")
public class ProveedorRestController {
    
    @Autowired
    private ProveedorService proveedorService;
    
    @GetMapping("/list")
    public ResponseEntity<List<Proveedor>> listar(@RequestParam Long compania) {
        List<Proveedor> proveedores = proveedorService.listarPorCompania(compania);
        return ResponseEntity.ok(proveedores);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Proveedor> obtener(@PathVariable Long id) {
        Proveedor proveedor = proveedorService.obtenerPorId(id);
        return ResponseEntity.ok(proveedor);
    }
    
    @PostMapping("/save")
    public ResponseEntity<Proveedor> guardar(@RequestBody Proveedor proveedor) {
        Proveedor guardado = proveedorService.guardar(proveedor);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }
    
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        proveedorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
```

### 6. Probar el Endpoint

**Postman/Insomnia:**

1. Login para obtener token:
```
POST http://localhost:8081/api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

2. Usar token en requests:
```
GET http://localhost:8081/api/proveedor/list?compania=1
Authorization: Bearer {token}
```

## Trabajar con MyBatis

### Consultas Dinámicas

```xml
<select id="buscarProveedores" resultMap="ProveedorResultMap">
    SELECT * FROM proveedores
    WHERE idcompania = #{idcompania}
    <if test="ruc != null">
        AND ruc LIKE CONCAT('%', #{ruc}, '%')
    </if>
    <if test="razonSocial != null">
        AND razon_social LIKE CONCAT('%', #{razonSocial}, '%')
    </if>
</select>
```

### Joins

```xml
<select id="findProveedorConDocumentos" resultMap="ProveedorConDocumentosResultMap">
    SELECT p.*, d.id as doc_id, d.numero as doc_numero
    FROM proveedores p
    LEFT JOIN documentos d ON p.id = d.idproveedor
    WHERE p.id = #{id}
</select>

<resultMap id="ProveedorConDocumentosResultMap" type="Proveedor">
    <id property="id" column="id"/>
    <result property="ruc" column="ruc"/>
    <collection property="documentos" ofType="Documento">
        <id property="id" column="doc_id"/>
        <result property="numero" column="doc_numero"/>
    </collection>
</resultMap>
```

### Parámetros Múltiples

```java
// Mapper Interface
List<Proveedor> buscarPorFiltros(
    @Param("compania") Long idcompania,
    @Param("ruc") String ruc,
    @Param("razonSocial") String razonSocial
);
```

```xml
<!-- Mapper XML -->
<select id="buscarPorFiltros" resultMap="ProveedorResultMap">
    SELECT * FROM proveedores
    WHERE idcompania = #{compania}
    AND ruc = #{ruc}
    AND razon_social LIKE #{razonSocial}
</select>
```

## Debugging

### Habilitar Log de SQL

En `application.properties`:

```properties
# Log de MyBatis
logging.level.com.ptech.gemp.mappers=DEBUG

# Log detallado de SQL
mybatis.configuration.log-impl=org.apache.ibatis.logging.stdout.StdOutImpl
```

Salida:
```
==>  Preparing: SELECT * FROM proveedores WHERE idcompania = ?
==> Parameters: 1(Long)
<==      Total: 5
```

### Debug en IntelliJ

1. Colocar breakpoint en Controller o Service
2. Iniciar en modo Debug: Run → Debug 'Application'
3. Ejecutar request desde Postman
4. Inspeccionar variables, step into/over

### Logs Personalizados

```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ProveedorService {
    
    private static final Logger logger = LoggerFactory.getLogger(ProveedorService.class);
    
    public Proveedor guardar(Proveedor proveedor) {
        logger.info("Guardando proveedor: {}", proveedor.getRuc());
        
        try {
            proveedorMapper.insert(proveedor);
            logger.info("Proveedor guardado exitosamente con ID: {}", proveedor.getId());
        } catch (Exception e) {
            logger.error("Error al guardar proveedor", e);
            throw e;
        }
        
        return proveedor;
    }
}
```

## Manejo de Errores

### Excepciones Personalizadas

```java
package com.ptech.gemp.exception;

public class ProveedorNotFoundException extends RuntimeException {
    public ProveedorNotFoundException(Long id) {
        super("Proveedor no encontrado con ID: " + id);
    }
}
```

### GlobalExceptionHandler

```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(ProveedorNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleProveedorNotFound(ProveedorNotFoundException ex) {
        ErrorResponse error = new ErrorResponse(
            HttpStatus.NOT_FOUND.value(),
            ex.getMessage(),
            LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
```

## Testing

### Test Unitario de Service

```java
package com.ptech.gemp.service;

import com.ptech.gemp.domain.Proveedor;
import com.ptech.gemp.mappers.ProveedorMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProveedorServiceTest {
    
    @Mock
    private ProveedorMapper proveedorMapper;
    
    @InjectMocks
    private ProveedorService proveedorService;
    
    @Test
    void listarPorCompania_deberiaRetornarProveedores() {
        // Arrange
        Long idcompania = 1L;
        Proveedor p1 = new Proveedor();
        p1.setId(1L);
        p1.setRuc("20123456789");
        
        when(proveedorMapper.findByCompania(idcompania))
            .thenReturn(Arrays.asList(p1));
        
        // Act
        List<Proveedor> resultado = proveedorService.listarPorCompania(idcompania);
        
        // Assert
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("20123456789", resultado.get(0).getRuc());
        verify(proveedorMapper, times(1)).findByCompania(idcompania);
    }
}
```

### Test de Integración

```java
@SpringBootTest
@AutoConfigureMockMvc
class ProveedorRestControllerIntegrationTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @Test
    void listar_deberiaRetornar200() throws Exception {
        mockMvc.perform(get("/api/proveedor/list")
                .param("compania", "1")
                .header("Authorization", "Bearer " + obtenerToken()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }
}
```

## Código Descompilado - Advertencias

### Variables con Nombres No Descriptivos

Debido a la descompilación con FernFlower, encontrarás variables como:

```java
// Código descompilado
List lsTotalesSemana2 = new ArrayList();
List lsTotalesSemana3 = new ArrayList();
List lsTotalesSemana4 = new ArrayList();
```

**No refactorizar sin entender completamente el contexto.** Documentar si es posible:

```java
// Totales de la segunda semana del periodo
List lsTotalesSemana2 = new ArrayList();
```

### Nombres de Clases con Prefijo `_`

Clases como `_Clientes`, `_Producto`, `_Cuenta` tienen prefijo `_` por descompilación.

**No renombrar** sin actualizar:
- Mapper interfaces
- Mapper XMLs
- Todas las referencias en servicios y controladores

## Hot Reload (Spring Boot DevTools)

Agregar dependencia en `pom.xml`:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-devtools</artifactId>
    <scope>runtime</scope>
    <optional>true</optional>
</dependency>
```

Reinicio automático al cambiar archivos .java (no .properties).

## Perfiles de Desarrollo

### application-dev.properties

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/gemp_dev
logging.level.root=DEBUG
jwt.accessTokenExpirationMs=86400000
```

### application-prod.properties

```properties
spring.datasource.url=jdbc:postgresql://servidor:5432/gemp
logging.level.root=WARN
jwt.accessTokenExpirationMs=3600000
```

### Activar Perfil

```bash
# En desarrollo
mvn spring-boot:run -Dspring-boot.run.profiles=dev

# En producción
java -jar gemp-backend.jar --spring.profiles.active=prod
```

## Comandos Maven Útiles

```bash
# Compilar
mvn clean compile

# Compilar y ejecutar tests
mvn clean test

# Empaquetar (genera JAR)
mvn clean package

# Ejecutar aplicación
mvn spring-boot:run

# Saltar tests
mvn clean package -DskipTests

# Limpiar y reinstalar dependencias
mvn clean install -U
```

## Git Workflow

```bash
# Crear rama para feature
git checkout -b feature/agregar-proveedores

# Hacer cambios y commit
git add .
git commit -m "feat: agregar módulo de proveedores"

# Push a rama
git push origin feature/agregar-proveedores

# Merge a main (después de revisión)
git checkout main
git merge feature/agregar-proveedores
```

## Buenas Prácticas

1. **Transacciones:** Usar `@Transactional` en métodos de servicio que modifican datos
2. **Validaciones:** Validar datos de entrada antes de persistir
3. **Logs:** Loggear operaciones importantes y errores
4. **Null Safety:** Validar nulls antes de acceder a propiedades
5. **Mensajes Claros:** Excepciones con mensajes descriptivos
6. **DTOs:** Usar DTOs para separar capa de presentación del dominio
7. **No Hardcodear:** Usar `application.properties` para valores configurables
8. **Documentar:** Comentar lógica compleja o no obvia
9. **Code Review:** No mergear a main sin revisión
10. **Testing:** Escribir tests para nueva funcionalidad

## Recursos Adicionales

- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [MyBatis Documentation](https://mybatis.org/mybatis-3/)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
- [JWT.io](https://jwt.io/) - Decodificar y verificar JWTs
- [Postman Learning](https://learning.postman.com/)

## Contacto

Para dudas técnicas o asistencia, contactar al equipo de desarrollo.
