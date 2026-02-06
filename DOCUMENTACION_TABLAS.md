# Documentación de Tablas - GEMP Backend

## Introducción

Este documento describe las principales tablas del sistema GEMP Backend, su propósito y relaciones. El sistema es una aplicación ERP (Enterprise Resource Planning) para gestión empresarial que maneja contabilidad, facturación, centros de costo, productos, clientes y reportes financieros.

## Módulo de Seguridad y Usuarios

### users
Tabla principal de usuarios del sistema.

**Propósito**: Almacenar información de autenticación y datos básicos de usuarios.

**Campos principales**:
- id_usuarios: Identificador único del usuario
- username: Nombre de usuario para login
- password: Contraseña encriptada (BCrypt)
- email: Correo electrónico
- name: Nombre completo
- role: Rol del usuario en el sistema
- perfil_admin: Indicador de perfil administrativo
- id_empresa: Empresa asociada al usuario
- estado: Estado activo/inactivo

**Uso**: Autenticación, autorización y gestión de accesos al sistema.

### perfiles
Perfiles de usuario con permisos específicos.

**Propósito**: Definir conjuntos de permisos agrupados por perfil.

**Campos principales**:
- id_perfiles: Identificador único del perfil
- nombres: Nombre descriptivo del perfil
- estado: Estado activo/inactivo

**Uso**: Agrupación de permisos para asignación masiva a usuarios.

**Relaciones**:
- Un usuario puede tener uno o más perfiles (userperfiles)
- Cada perfil tiene múltiples páginas asignadas (perfilespaginas)

### pagina
Páginas o módulos del sistema.

**Propósito**: Catálogo de funcionalidades y pantallas del sistema.

**Uso**: Control de acceso granular a funcionalidades específicas.

**Relaciones**:
- Asociadas a perfiles mediante perfilespaginas
- Organizadas jerárquicamente por módulos

## Módulo de Empresas

### company
Empresas registradas en el sistema.

**Propósito**: Gestión de información de empresas clientes del sistema.

**Campos principales**:
- id_empresa: Identificador único de la empresa
- nro_documento_empresa: RUC u otro documento de identificación
- tipo_doc_empresa: Tipo de documento (RUC, DNI, etc.)
- razon_social_empresa: Razón social legal
- nombre_comercial_empresa: Nombre comercial
- direccion_empresa: Dirección fiscal
- codigo_ubigeo_empresa: Código de ubicación geográfica
- usuario_sol_empresa: Usuario SOL para SUNAT
- pass_sol_empresa: Contraseña SOL
- pass_firma_empresa: Contraseña de firma digital
- logo: Logo de la empresa
- tipo_empresa: Tipo de actividad empresarial
- empresaProd: Indicador de ambiente producción/pruebas
- habilitado: Estado de habilitación

**Uso**: Multiempresa, facturación electrónica SUNAT, personalización por empresa.

**Relaciones**:
- Usuarios asociados (users.id_empresa)
- Todos los registros transaccionales por empresa

## Módulo de Contabilidad

### cuenta
Plan de cuentas contables.

**Propósito**: Catálogo de cuentas contables según plan contable empresarial.

**Campos principales**:
- id_cuenta: Identificador único
- numero_cuenta: Número de cuenta contable
- descripcion_cuenta: Descripción de la cuenta
- cod_tipo_cuenta: Tipo de cuenta (INGRESO, EGRESO, CONSUMO, etc.)
- id_empresa: Empresa propietaria
- periodo_anno: Período fiscal

**Uso**: Clasificación contable de transacciones, reportes financieros.

**Relaciones**:
- Asociada a centros de costo (centro_costo_cuenta)
- Vinculada a datos adicionales mensuales (datos_adicionales)

### datos_adicionales
Datos contables complementarios mensuales.

**Propósito**: Almacenar información contable adicional por cuenta y período.

**Campos principales**:
- id_datos_adicionales: Identificador único
- id_cuenta: Cuenta contable asociada
- id_centro_costo: Centro de costo
- inventario_inicio: Inventario inicial del mes
- compra_mes: Compras del mes
- inventario_fin: Inventario final del mes
- depreciacion: Depreciación mensual
- mes: Mes del registro
- ano: Año del registro
- centro_costo_nivel: Nivel del centro de costo

**Uso**: Cálculo de costos, inventarios, reportes de estado de resultados.

**Relaciones**:
- Vinculada a cuenta
- Vinculada a centro de costo

## Módulo de Centros de Costo

### centro_costo
Centros de costo jerárquicos.

**Propósito**: Estructura organizacional para clasificación y análisis de gastos e ingresos.

**Campos principales**:
- id_centro_costo: Identificador único
- id_tipo_centro_costo: Tipo de centro de costo
- nombre: Nombre del centro de costo
- descripcion: Descripción detallada
- niveles: Nivel en jerarquía (1-4)
- id_centro_costo_2: Padre nivel 2
- id_centro_costo_3: Padre nivel 3
- id_centro_costo_4: Padre nivel 4
- id_empresa: Empresa propietaria
- ultimoNivel: Indicador de nivel más bajo
- codigo_tipo_cc: Código del tipo
- codigo_flujo: Código para flujo de caja

**Uso**: Análisis de rentabilidad por área, proyecto o producto. Permite hasta 4 niveles de jerarquía.

**Relaciones**:
- Auto-referencia jerárquica (padre-hijo)
- Asociado a cuentas (centro_costo_cuenta)
- Documentos asociados (documento_gemp)

### tipo_centro_costo
Tipos de centros de costo.

**Propósito**: Clasificación de centros de costo por naturaleza.

**Uso**: Categorización de centros de costo (departamentos, proyectos, productos, etc.).

### centro_costo_cuenta
Relación entre centros de costo y cuentas contables.

**Propósito**: Vincular cuentas específicas a centros de costo para seguimiento de ingresos/egresos.

**Uso**: Permite asignar múltiples cuentas de ingreso y egreso a cada centro de costo.

## Módulo de Clientes

### clientes
Clientes de la empresa.

**Propósito**: Registro de clientes para facturación y análisis de ventas.

**Campos principales**:
- id_cliente: Identificador único
- id_empresa: Empresa propietaria
- tipo_doc: Tipo de documento (RUC, DNI, CE)
- nro_doc: Número de documento
- razon_social: Razón social o nombre completo
- razon_comercial: Nombre comercial
- email: Correo electrónico
- direccion_fiscal: Dirección
- idubigeo: Ubicación geográfica
- movil: Teléfono móvil
- fijo: Teléfono fijo
- cuenta_detraccion: Cuenta bancaria para detracciones

**Uso**: Facturación, análisis de ventas por cliente, reportes de distribución.

**Relaciones**:
- Asociado a documentos (documento_gemp)
- Vinculado a ubigeo para dirección

## Módulo de Productos

### producto
Catálogo de productos y servicios.

**Propósito**: Registro de productos/servicios comercializados.

**Campos principales**:
- id_producto: Identificador único
- id_empresa: Empresa propietaria
- codigo_producto_interno: Código interno
- nombre_producto: Nombre del producto/servicio
- codigo_sunat: Código según catálogo SUNAT
- igv_afecto: Afecto o inafecto a IGV
- descripcion: Descripción detallada
- valor_precio_venta: Precio de venta
- valor_precio_compra: Precio de compra
- estado: Estado activo/inactivo

**Uso**: Facturación, control de inventarios, cálculo de márgenes.

## Módulo de Documentos

### documento_gemp
Documentos transaccionales (facturas, boletas, notas).

**Propósito**: Registro de todos los comprobantes de pago y documentos comerciales.

**Campos principales**:
- id_documento: Identificador único
- id_empresa: Empresa emisora
- tipo_operacion: Tipo de operación (INGRESO/EGRESO)
- cod_tipo_documento: Tipo de comprobante (01=Factura, 03=Boleta, etc.)
- serie_comprobante: Serie del comprobante
- nro_comprobante: Número correlativo
- fecha_documento: Fecha de emisión
- id_cliente: Cliente asociado
- cod_moneda: Moneda (PEN/USD)
- tipo_cambio: Tipo de cambio aplicado
- subtotal_soles: Subtotal en soles
- subtotal_dolares: Subtotal en dólares
- total_igv: Total IGV
- total_soles: Total en soles
- total_dolares: Total en dólares
- total_percepciones: Percepciones aplicadas
- total_detracciones: Detracciones aplicadas
- monto_detraccion: Monto de detracción
- monto_percepcion: Monto de percepción
- estado_pagado: Estado de pago
- id_ingreso: Referencia a ingreso
- id_egreso: Referencia a egreso
- id_centro_costo: Centro de costo asociado
- periodo_anno: Período anual
- periodo_mes: Período mensual

**Uso**: Facturación electrónica, control de ingresos/egresos, reportes financieros, flujo de caja.

**Relaciones**:
- Asociado a cliente
- Vinculado a ingreso o egreso
- Asociado a centro de costo
- Tiene múltiples pagos (pagos_documento)

### pagos_documento
Pagos asociados a documentos.

**Propósito**: Registro de pagos parciales o totales de documentos.

**Uso**: Control de cuentas por cobrar/pagar, flujo de caja real.

**Relaciones**:
- Asociado a documento_gemp

## Módulo de Ingresos y Egresos

### ingreso
Registro de ingresos programados y realizados.

**Propósito**: Control de cobros estimados y realizados.

**Campos principales**:
- id_ingreso: Identificador único
- id_empresa: Empresa
- cuenta_ingreso: Cuenta contable de ingreso
- tipo_cobro: Tipo de cobro (CONTADO/CREDITO)
- cuenta_numero: Número de cuenta bancaria
- fecha_estimada_cobro: Fecha programada de cobro
- fecha_real_cobro: Fecha efectiva de cobro
- descripcion: Descripción del ingreso
- id_centro_costo: Centro de costo
- dias_pendientes: Días pendientes de cobro

**Uso**: Proyección de flujo de caja, control de cuentas por cobrar.

**Relaciones**:
- Asociado a documento_gemp
- Tiene fechas de pago programadas (FechaPago)

### egreso
Registro de egresos programados y realizados.

**Propósito**: Control de pagos estimados y realizados.

**Campos principales**:
- id_egreso: Identificador único
- id_empresa: Empresa
- cuenta_egreso: Cuenta contable de egreso
- tipo_cobro: Tipo de pago (CONTADO/CREDITO)
- cuenta_numero: Número de cuenta bancaria
- fecha_estimada_cobro: Fecha programada de pago
- fecha_real_cobro: Fecha efectiva de pago
- descripcion: Descripción del egreso
- id_centro_costo: Centro de costo
- dias_pendientes: Días pendientes de pago

**Uso**: Proyección de flujo de caja, control de cuentas por pagar.

**Relaciones**:
- Asociado a documento_gemp
- Tiene fechas de pago programadas (FechaPago)

## Módulo de Comprobantes Electrónicos SUNAT

### cpe (Comprobante de Pago Electrónico)
Comprobantes electrónicos para SUNAT.

**Propósito**: Almacenar información para generación de XMLs y envío a SUNAT.

**Uso**: Facturación electrónica según normativa peruana.

### cpe_detalle
Detalle de líneas de comprobantes electrónicos.

**Propósito**: Items individuales de cada comprobante.

**Uso**: Generación de XML con detalle de productos/servicios facturados.

### cpe_baja
Comunicaciones de baja de comprobantes.

**Propósito**: Anulación de comprobantes ante SUNAT.

**Uso**: Cumplimiento de normativa SUNAT para anulación de documentos.

### cpe_resumen_boleta
Resumen diario de boletas.

**Propósito**: Resumen diario de boletas para envío a SUNAT.

**Uso**: Cumplimiento de normativa SUNAT (boletas se envían en resumen).

### cpe_retencion
Comprobantes de retención.

**Propósito**: Retenciones realizadas a proveedores.

**Uso**: Agentes de retención según normativa SUNAT.

### cpe_guia_remision
Guías de remisión electrónicas.

**Propósito**: Sustento de traslado de mercadería.

**Uso**: Facturación electrónica de guías según SUNAT.

## Tablas Auxiliares y Catálogos

### ubigeo
Catálogo de ubicaciones geográficas.

**Propósito**: Códigos de departamento, provincia y distrito según INEI.

**Uso**: Direcciones de empresas, clientes, validación de ubicaciones.

### tipodecambio
Tipos de cambio diarios.

**Propósito**: Registro histórico de tipos de cambio USD/PEN.

**Uso**: Conversión de monedas en documentos, reportes consolidados.

### sutipodocumento
Tipos de documentos SUNAT.

**Propósito**: Catálogo de tipos de comprobantes según SUNAT (01=Factura, 03=Boleta, etc.).

**Uso**: Validación y codificación de documentos electrónicos.

### sutipooperacion
Tipos de operaciones SUNAT.

**Propósito**: Catálogo de tipos de operación comercial.

**Uso**: Clasificación de transacciones según normativa.

### unidades_medida
Unidades de medida.

**Propósito**: Catálogo de unidades de medida (KG, UND, M2, etc.).

**Uso**: Especificación de cantidades en productos y documentos.

## Tablas de Configuración

### parametros
Parámetros de configuración del sistema.

**Propósito**: Almacenar configuraciones por empresa.

**Uso**: Personalización de comportamiento del sistema por empresa.

### valores_iniciales
Valores iniciales por empresa y período.

**Propósito**: Configuración de valores de inicio de ejercicio.

**Uso**: Inicialización de saldos, parámetros de apertura contable.

## Tablas de Auditoría

### auditoria
Registro de auditoría de operaciones.

**Propósito**: Trazabilidad de operaciones realizadas en el sistema.

**Uso**: Auditoría, seguimiento de cambios, seguridad.

### auditoria_sunat
Registro de transacciones con SUNAT.

**Propósito**: Log de envíos y respuestas de SUNAT.

**Uso**: Diagnóstico de problemas de facturación electrónica, auditoría.

## Relaciones Principales del Sistema

### Flujo de Facturación
1. Cliente (clientes)
2. Documento (documento_gemp)
3. Detalle CPE (cpe_detalle)
4. Ingreso/Egreso (ingreso/egreso)
5. Pagos (pagos_documento)
6. Centro de Costo (centro_costo)
7. Cuenta Contable (cuenta)

### Flujo de Contabilidad
1. Empresa (company)
2. Centro de Costo (centro_costo)
3. Cuenta (cuenta)
4. Documento (documento_gemp)
5. Datos Adicionales (datos_adicionales)
6. Reportes Financieros

### Flujo de Seguridad
1. Usuario (users)
2. Perfil (perfiles)
3. Páginas (pagina)
4. Permisos (perfilespaginas)
5. Empresa asignada (company)

## Consideraciones Importantes

### Multiempresa
El sistema es multiempresa. La mayoría de tablas incluyen el campo id_empresa para segmentación de datos.

### Períodos Contables
Muchas tablas manejan período anual (periodo_anno) y mensual (periodo_mes) para reportes históricos.

### Jerarquías
El sistema maneja jerarquías en:
- Centros de costo (hasta 4 niveles)
- Módulos y páginas (estructura padre-hijo)

### Integración SUNAT
El sistema está diseñado para cumplir normativa peruana de facturación electrónica, con tablas específicas para comprobantes electrónicos (CPE).

### Estado de Registros
La mayoría de tablas maestras incluyen campo estado (activo/inactivo) para soft delete.

---

**Nota**: Esta documentación describe la estructura de base de datos inferida de los modelos Java del sistema. Para detalles específicos de índices, restricciones y triggers, consultar el esquema de base de datos directamente (schema.sql).

**Versión**: 1.0.0  
**Fecha**: Febrero 2026  
**Sistema**: GEMP Backend
