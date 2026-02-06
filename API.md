# Documentación API - GEMP Backend

## Información General

- **Base URL:** `http://localhost:8081`
- **Formato:** JSON
- **Autenticación:** JWT Bearer Token
- **Encoding:** UTF-8

## Autenticación

Todos los endpoints (excepto `/api/auth/login` y `/api/auth/refresh`) requieren un token JWT en el header:

```
Authorization: Bearer {access_token}
```

### POST /api/auth/login

Autenticación de usuario.

**Request:**
```json
{
  "username": "admin",
  "password": "contraseña"
}
```

**Response (200 OK):**
```json
{
  "accessToken": "eyJhbGciOiJIUzI1NiIs...",
  "refreshToken": "eyJhbGciOiJIUzI1NiIs...",
  "tokenType": "Bearer",
  "expiresIn": 79200
}
```

### POST /api/auth/refresh

Renovar token de acceso.

**Request:**
```json
{
  "refreshToken": "eyJhbGciOiJIUzI1NiIs..."
}
```

**Response (200 OK):**
```json
{
  "accessToken": "eyJhbGciOiJIUzI1NiIs...",
  "refreshToken": "eyJhbGciOiJIUzI1NiIs...",
  "tokenType": "Bearer",
  "expiresIn": 79200
}
```

### POST /api/auth/check-token

Verificar validez de token.

**Request:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIs..."
}
```

**Response (200 OK):**
```json
{
  "valid": true,
  "username": "admin",
  "expiresAt": "2026-01-15T10:30:00"
}
```

## Módulo de Clientes

Base: `/api/cliente`

### GET /api/cliente/list

Listar todos los clientes.

**Parameters:**
- `compania` (query, required): ID de la compañía

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "ruc": "20523799623",
    "razonsocial": "EMPRESA DEMO SAC",
    "direccion": "Av. Principal 123",
    "telefono": "987654321",
    "email": "contacto@empresa.com",
    "estado": "A"
  }
]
```

### POST /api/cliente/save

Crear o actualizar cliente.

**Request:**
```json
{
  "ruc": "20523799623",
  "razonsocial": "EMPRESA DEMO SAC",
  "direccion": "Av. Principal 123",
  "telefono": "987654321",
  "email": "contacto@empresa.com",
  "idcompania": 1
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "ruc": "20523799623",
  "razonsocial": "EMPRESA DEMO SAC",
  "mensaje": "Cliente guardado exitosamente"
}
```

### GET /api/cliente/search

Buscar clientes por RUC o razón social.

**Parameters:**
- `compania` (query, required): ID de la compañía
- `query` (query, required): Texto de búsqueda

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "ruc": "20523799623",
    "razonsocial": "EMPRESA DEMO SAC"
  }
]
```

### DELETE /api/cliente/delete/{id}

Eliminar cliente.

**Response (200 OK):**
```json
{
  "mensaje": "Cliente eliminado exitosamente"
}
```

## Módulo de Productos

Base: `/api/producto`

### GET /api/producto/list

Listar productos.

**Parameters:**
- `compania` (query, required): ID de la compañía

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "codigo": "PROD001",
    "descripcion": "Producto Demo",
    "unidadmedida": "UND",
    "preciounitario": 100.00,
    "stock": 50,
    "estado": "A"
  }
]
```

### POST /api/producto/save

Crear o actualizar producto.

**Request:**
```json
{
  "codigo": "PROD001",
  "descripcion": "Producto Demo",
  "unidadmedida": "UND",
  "preciounitario": 100.00,
  "idcompania": 1
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "codigo": "PROD001",
  "mensaje": "Producto guardado exitosamente"
}
```

## Módulo de Documentos

Base: `/api/documento`

### GET /api/documento/list

Listar documentos.

**Parameters:**
- `compania` (query, required): ID de la compañía
- `periodo` (query, required): Año-Mes (ej: 2026-01)
- `tipo` (query, optional): Tipo de documento (01=Factura, 03=Boleta)

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "serie": "F001",
    "numero": "00000123",
    "tipodocumento": "01",
    "fechaemision": "2026-01-15",
    "cliente": "EMPRESA CLIENTE SAC",
    "ruccliente": "20123456789",
    "total": 1180.00,
    "estado": "Emitido"
  }
]
```

### POST /api/documento/save

Crear documento (factura/boleta).

**Request:**
```json
{
  "serie": "F001",
  "tipodocumento": "01",
  "idcliente": 1,
  "fechaemision": "2026-01-15",
  "moneda": "PEN",
  "detalles": [
    {
      "idproducto": 1,
      "cantidad": 2,
      "preciounitario": 100.00,
      "valorventa": 200.00
    }
  ],
  "idcompania": 1
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "serie": "F001",
  "numero": "00000123",
  "mensaje": "Documento generado exitosamente"
}
```

### GET /api/documento/pdf/{id}

Descargar PDF del documento.

**Response (200 OK):**
```
Content-Type: application/pdf
Content-Disposition: attachment; filename=F001-00000123.pdf
```

### POST /api/documento/enviar-sunat/{id}

Enviar documento a SUNAT (facturación electrónica).

**Response (200 OK):**
```json
{
  "exito": true,
  "mensaje": "Documento enviado a SUNAT exitosamente",
  "codigorespuesta": "0",
  "ticket": "123456789"
}
```

## Módulo de Ingresos

Base: `/api/ingreso`

### GET /api/ingreso/list

Listar ingresos.

**Parameters:**
- `compania` (query, required): ID de la compañía
- `periodo` (query, required): Año-Mes

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "fecha": "2026-01-15",
    "concepto": "Venta de productos",
    "monto": 1000.00,
    "cuenta": "Ingresos por ventas",
    "centrocosto": "Ventas Lima"
  }
]
```

### POST /api/ingreso/save

Registrar ingreso.

**Request:**
```json
{
  "fecha": "2026-01-15",
  "concepto": "Venta de productos",
  "monto": 1000.00,
  "idcuenta": 1,
  "idcentrocosto": 1,
  "idcompania": 1
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "mensaje": "Ingreso registrado exitosamente"
}
```

## Módulo de Egresos

Base: `/api/egreso`

### GET /api/egreso/list

Listar egresos.

**Parameters:**
- `compania` (query, required): ID de la compañía
- `periodo` (query, required): Año-Mes

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "fecha": "2026-01-15",
    "concepto": "Pago de servicios",
    "monto": 500.00,
    "cuenta": "Gastos administrativos",
    "centrocosto": "Administración"
  }
]
```

### POST /api/egreso/save

Registrar egreso.

**Request:**
```json
{
  "fecha": "2026-01-15",
  "concepto": "Pago de servicios",
  "monto": 500.00,
  "idcuenta": 2,
  "idcentrocosto": 2,
  "idcompania": 1
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "mensaje": "Egreso registrado exitosamente"
}
```

## Módulo de Cuentas Contables

Base: `/api/cuenta`

### GET /api/cuenta/list

Listar plan de cuentas.

**Parameters:**
- `compania` (query, required): ID de la compañía

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "codigo": "10",
    "nombre": "EFECTIVO Y EQUIVALENTES DE EFECTIVO",
    "tipo": "A",
    "nivel": 1,
    "padre": null
  },
  {
    "id": 2,
    "codigo": "101",
    "nombre": "Caja",
    "tipo": "A",
    "nivel": 2,
    "padre": 1
  }
]
```

### POST /api/cuenta/save

Crear o actualizar cuenta.

**Request:**
```json
{
  "codigo": "101",
  "nombre": "Caja",
  "tipo": "A",
  "nivel": 2,
  "idpadre": 1,
  "idcompania": 1
}
```

**Response (200 OK):**
```json
{
  "id": 2,
  "mensaje": "Cuenta guardada exitosamente"
}
```

## Módulo de Centros de Costo

Base: `/api/centrocosto`

### GET /api/centrocosto/list

Listar centros de costo.

**Parameters:**
- `compania` (query, required): ID de la compañía

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "codigo": "CC001",
    "nombre": "Ventas Lima",
    "descripcion": "Centro de costos de ventas en Lima",
    "estado": "A"
  }
]
```

### POST /api/centrocosto/save

Crear o actualizar centro de costo.

**Request:**
```json
{
  "codigo": "CC001",
  "nombre": "Ventas Lima",
  "descripcion": "Centro de costos de ventas en Lima",
  "idcompania": 1
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "mensaje": "Centro de costo guardado exitosamente"
}
```

## Módulo de Reportes

Base: `/api/reporte`

### GET /api/reporte/ventas

Reporte de ventas.

**Parameters:**
- `compania` (query, required): ID de la compañía
- `fechainicio` (query, required): Fecha inicio (YYYY-MM-DD)
- `fechafin` (query, required): Fecha fin (YYYY-MM-DD)
- `formato` (query, optional): pdf|excel (default: pdf)

**Response (200 OK):**
```
Content-Type: application/pdf o application/vnd.ms-excel
Content-Disposition: attachment; filename=reporte_ventas.pdf
```

### GET /api/reporte/compras

Reporte de compras.

**Parameters:** Igual que reporte de ventas

### GET /api/reporte/financiero

Reporte financiero (ingresos vs egresos).

**Parameters:**
- `compania` (query, required): ID de la compañía
- `periodo` (query, required): Año-Mes (YYYY-MM)
- `formato` (query, optional): pdf|excel

## Módulo de Compañías

Base: `/api/company`

### GET /api/company/list

Listar compañías del usuario.

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "ruc": "20523799623",
    "razonsocial": "MI EMPRESA SAC",
    "nombrecomercial": "Mi Empresa",
    "direccion": "Av. Principal 123",
    "estado": "A"
  }
]
```

### POST /api/company/save

Crear o actualizar compañía.

**Request:**
```json
{
  "ruc": "20523799623",
  "razonsocial": "MI EMPRESA SAC",
  "nombrecomercial": "Mi Empresa",
  "direccion": "Av. Principal 123",
  "telefono": "987654321",
  "email": "contacto@miempresa.com"
}
```

## Códigos de Estado HTTP

- **200 OK:** Operación exitosa
- **201 Created:** Recurso creado exitosamente
- **400 Bad Request:** Datos de entrada inválidos
- **401 Unauthorized:** Token no válido o ausente
- **403 Forbidden:** Sin permisos para la operación
- **404 Not Found:** Recurso no encontrado
- **500 Internal Server Error:** Error del servidor

## Formato de Errores

```json
{
  "timestamp": "2026-01-15T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "El RUC debe tener 11 dígitos",
  "path": "/api/cliente/save"
}
```

## Notas Adicionales

1. Todos los montos son en formato decimal con 2 decimales
2. Las fechas siguen el formato ISO 8601: YYYY-MM-DD
3. Los timestamps incluyen hora: YYYY-MM-DDTHH:mm:ss
4. El estado "A" indica activo, "I" indica inactivo
5. Los PDFs se generan con JasperReports
6. Los Excel se generan con Apache POI
7. La integración SUNAT requiere certificado digital configurado
