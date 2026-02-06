-- Schema para tests con H2
-- Se ejecuta UNA SOLA VEZ cuando Spring carga el ApplicationContext
-- Todos los tests comparten el mismo contexto y BD en memoria
-- @Transactional en cada test hace rollback de cambios

-- Tabla de usuarios
CREATE TABLE IF NOT EXISTS usuarios (
    id_usuarios SERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(100),
    email VARCHAR(100),
    role VARCHAR(50) DEFAULT 'ROLE_USER',
    estado INTEGER DEFAULT 1,
    perfil_admin BOOLEAN DEFAULT FALSE,
    idperfiles INTEGER,
    id_empresa INTEGER,
    cod_empresa VARCHAR(20)
);

-- Tabla de perfiles
CREATE TABLE IF NOT EXISTS perfiles (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(255),
    estado INTEGER DEFAULT 1
);

-- Tabla de company
CREATE TABLE IF NOT EXISTS company (
    id SERIAL PRIMARY KEY,
    ruc VARCHAR(11),
    razonsocial VARCHAR(255),
    nombrecomercial VARCHAR(255),
    direccion VARCHAR(255),
    estado VARCHAR(1) DEFAULT 'A'
);

-- Limpiar datos previos antes de insertar (para evitar duplicados en re-ejecuciones)
DELETE FROM usuarios WHERE id_usuarios IN (1, 2, 3);
DELETE FROM perfiles WHERE id IN (1, 2);
DELETE FROM company WHERE id = 1;

-- Insertar datos de prueba
-- Password: 'test123' encriptado con BCrypt strength 10
-- Hash generado con BCryptPasswordEncoder(10).encode("test123")
INSERT INTO usuarios (id_usuarios, username, password, name, email, role, estado, perfil_admin)
VALUES 
    (1, 'testuser', '$2a$10$v3/Uah4PxRmt8EnFG3hnXeGodgcDH8m3dY1ChtDVrIRLGS2w.PZVq', 'Test User', 'test@test.com', 'ROLE_USER', 1, false),
    (2, 'testadmin', '$2a$10$0pQu7f2KWbqRhezCnFpqFOa7.MRLjdVqEPxaFvEnsOCUwE38q8qLC', 'Test Admin', 'admin@test.com', 'ROLE_ADMIN', 1, true),
    (3, 'disableduser', '$2a$10$lo.bvKLtCBnaWEhXpF8Qie1IsgbH1jXZll8KG.RE5ATG4x.Xejb2G', 'Disabled User', 'disabled@test.com', 'ROLE_USER', 0, false);

INSERT INTO perfiles (id, nombre, descripcion, estado)
VALUES 
    (1, 'Administrador', 'Perfil de administrador', 1),
    (2, 'Usuario', 'Perfil de usuario', 1);

INSERT INTO company (id, ruc, razonsocial, nombrecomercial, direccion, estado)
VALUES 
    (1, '20123456789', 'EMPRESA TEST SAC', 'Test Company', 'Av. Test 123', 'A');
