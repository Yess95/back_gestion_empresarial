# Documentación de Tests - GEMP Backend

## Visión General

Suite de tests automatizados para el sistema de autenticación JWT del backend GEMP, utilizando JUnit 5, Spring Boot Test y H2 como base de datos en memoria.

## Estructura de Tests

```
src/test/
├── java/com/ptech/gemp/
│   ├── GempApplicationTest.java                           # Test de contexto
│   ├── config/security/
│   │   ├── JwtTokenProviderTest.java                      # Tests unitarios JWT
│   │   └── CustomUserDetailsServiceTest.java              # Tests de UserDetailsService
│   └── controller/
│       └── AuthControllerIntegrationTest.java             # Tests de integración API
└── resources/
    ├── application-test.properties                        # Configuración de tests
    └── schema.sql                                         # Schema H2 y datos de prueba
```

## Configuración de Tests

### Base de Datos en Memoria (H2)

Los tests utilizan H2 en modo PostgreSQL para máxima compatibilidad:

```properties
spring.datasource.url=jdbc:h2:mem:testdb;MODE=PostgreSQL
spring.datasource.driver-class-name=org.h2.Driver
```

### Datos de Prueba

Se crean automáticamente 3 usuarios de prueba:

| Username | Password | Role | Estado | Propósito |
|----------|----------|------|--------|-----------|
| testuser | test123 | ROLE_USER | Activo | Usuario normal |
| testadmin | test123 | ROLE_ADMIN | Activo | Administrador |
| disableduser | test123 | ROLE_USER | Inactivo | Usuario deshabilitado |

**Nota:** El password `test123` está encriptado con BCrypt strength 10.

## Ejecutar Tests

### Todos los Tests

```bash
mvn test
```

### Tests Específicos

```bash
# Solo tests de JwtTokenProvider
mvn test -Dtest=JwtTokenProviderTest

# Solo tests de AuthController
mvn test -Dtest=AuthControllerIntegrationTest

# Solo tests de CustomUserDetailsService
mvn test -Dtest=CustomUserDetailsServiceTest
```

### Con Reporte de Cobertura

```bash
mvn clean test jacoco:report
```

El reporte estará en `target/site/jacoco/index.html`

## Tests Implementados

### 1. JwtTokenProviderTest (Tests Unitarios)

Tests para la generación y validación de tokens JWT.

**Casos cubiertos:**

- ✅ Generación de access token válido
- ✅ Generación de refresh token válido
- ✅ Validación de token válido
- ✅ Rechazo de token inválido
- ✅ Rechazo de token modificado
- ✅ Extracción de username del token
- ✅ Extracción de userId del token
- ✅ Extracción de role del token
- ✅ Verificación de expiración de token
- ✅ Identificación de tipo de token (access vs refresh)
- ✅ Validación específica de refresh token
- ✅ Rechazo de access token como refresh token
- ✅ Unicidad de tokens generados
- ✅ Extracción de todas las claims
- ✅ Manejo de token null o vacío

**Ejemplo de ejecución:**

```bash
mvn test -Dtest=JwtTokenProviderTest
```

**Salida esperada:**

```
[INFO] Running com.ptech.gemp.config.security.JwtTokenProviderTest
[INFO] Tests run: 18, Failures: 0, Errors: 0, Skipped: 0
```

### 2. AuthControllerIntegrationTest (Tests de Integración)

Tests end-to-end del flujo de autenticación.

**Casos cubiertos:**

**Login (/api/auth/login):**
- ✅ Login exitoso con credenciales válidas
- ✅ Login fallido con contraseña incorrecta
- ✅ Login fallido con usuario inexistente
- ✅ Login fallido con usuario deshabilitado
- ✅ Login fallido sin username
- ✅ Login fallido sin password
- ✅ Login de administrador retorna role correcto

**Refresh Token (/api/auth/refresh):**
- ✅ Refresh exitoso con token válido
- ✅ Refresh fallido con token inválido
- ✅ Refresh fallido con access token en lugar de refresh token

**Check Token (/api/auth/check-token):**
- ✅ Verificación exitosa de token válido
- ✅ Verificación fallida de token inválido

**Flujo completo:**
- ✅ Login → Check → Refresh → Check (flujo completo)

**Ejemplo de ejecución:**

```bash
mvn test -Dtest=AuthControllerIntegrationTest
```

**Salida esperada:**

```
[INFO] Running com.ptech.gemp.controller.AuthControllerIntegrationTest
[INFO] Tests run: 13, Failures: 0, Errors: 0, Skipped: 0
```

### 3. CustomUserDetailsServiceTest (Tests de Servicio)

Tests del servicio de carga de usuarios.

**Casos cubiertos:**

- ✅ Carga exitosa de usuario existente
- ✅ Excepción con usuario inexistente
- ✅ Verificación de role ROLE_ADMIN
- ✅ Verificación de password encriptado con BCrypt
- ✅ Manejo de usuario deshabilitado

**Ejemplo de ejecución:**

```bash
mvn test -Dtest=CustomUserDetailsServiceTest
```

### 4. GempApplicationTest (Test de Contexto)

Verifica que el contexto de Spring Boot se carga correctamente con la configuración de test.

## Resultados Esperados

### Ejecución Exitosa Completa

```
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running com.ptech.gemp.GempApplicationTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
[INFO] Running com.ptech.gemp.config.security.CustomUserDetailsServiceTest
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
[INFO] Running com.ptech.gemp.config.security.JwtTokenProviderTest
[INFO] Tests run: 18, Failures: 0, Errors: 0, Skipped: 0
[INFO] Running com.ptech.gemp.controller.AuthControllerIntegrationTest
[INFO] Tests run: 13, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 37, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
```

## Debugging de Tests

### Ver Logs Detallados

En `src/test/resources/application-test.properties`:

```properties
logging.level.com.ptech.gemp=DEBUG
logging.level.org.springframework.security=DEBUG
```

### Habilitar Consola H2 (para debugging)

```properties
spring.h2.console.enabled=true
```

Acceder a: `http://localhost:8081/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- User: `sa`
- Password: (vacío)

### Ejecutar Test Individual con Logs

```bash
mvn test -Dtest=AuthControllerIntegrationTest#login_conCredencialesValidas_deberiaRetornar200YToken -X
```

## Agregar Nuevos Tests

### Ejemplo: Test para Nuevo Endpoint

```java
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Sql(scripts = "/schema.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class NuevoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    private String obtenerTokenValido() {
        return jwtTokenProvider.generateAccessToken("testuser", 1, "ROLE_USER");
    }

    @Test
    void nuevoEndpoint_conTokenValido_deberiaRetornar200() throws Exception {
        String token = obtenerTokenValido();

        mockMvc.perform(get("/api/nuevo-endpoint")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }
}
```

## Cobertura de Código

### Instalar Plugin JaCoCo (ya incluido en Spring Boot)

Los reportes de cobertura se generan automáticamente con:

```bash
mvn clean test
```

### Ver Reporte

```bash
# Windows
start target/site/jacoco/index.html

# Linux/Mac
open target/site/jacoco/index.html
```

## Mejores Prácticas

1. **Aislamiento:** Cada test debe ser independiente
2. **Nombres Descriptivos:** `metodo_condicion_resultadoEsperado`
3. **Arrange-Act-Assert:** Estructura clara en 3 secciones
4. **Datos de Prueba:** Usar el schema.sql para consistencia
5. **Limpieza:** `@Sql` recarga el schema antes de cada test
6. **Assertions Múltiples:** Verificar todos los aspectos relevantes
7. **Mensajes Claros:** Incluir mensajes descriptivos en assertions

## Troubleshooting

### Error: "Table not found"

**Solución:** Verificar que `@Sql(scripts = "/schema.sql")` esté presente.

### Error: "JWT signature does not match"

**Solución:** Verificar que `jwt.secret` en `application-test.properties` sea consistente.

### Error: "Authentication failed"

**Solución:** Verificar que el password en el test coincida con el hash en schema.sql:
- Password: `test123`
- Hash BCrypt: `$2a$10$YTnC8Fp8yGPqzlVqh.9hY.K8X8X0KZE3fqVW3d3K7CqqJXZvZqH7O`

### Tests Lentos

**Solución:** Los tests de integración pueden tardar. Para tests rápidos:

```bash
mvn test -Dtest=JwtTokenProviderTest  # Solo tests unitarios
```

## CI/CD Integration

### GitHub Actions

```yaml
name: Tests

on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - name: Set up JDK 21
        uses: actions/setup-java@v2
        with:
          java-version: '21'
      - name: Run tests
        run: mvn clean test
      - name: Generate coverage report
        run: mvn jacoco:report
```

### Jenkins

```groovy
pipeline {
    agent any
    stages {
        stage('Test') {
            steps {
                sh 'mvn clean test'
            }
        }
    }
    post {
        always {
            junit 'target/surefire-reports/*.xml'
            jacoco()
        }
    }
}
```

## Métricas de Calidad

Objetivos de cobertura:
- **Clases de Autenticación:** > 90%
- **Controllers:** > 80%
- **Services:** > 85%
- **Global:** > 75%

## Recursos Adicionales

- [JUnit 5 Documentation](https://junit.org/junit5/docs/current/user-guide/)
- [Spring Boot Testing](https://docs.spring.io/spring-boot/docs/current/reference/html/features.html#features.testing)
- [MockMvc Documentation](https://docs.spring.io/spring-framework/docs/current/reference/html/testing.html#spring-mvc-test-framework)
- [H2 Database](https://www.h2database.com/html/main.html)
