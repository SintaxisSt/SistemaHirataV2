-- ============================================================================
-- SISTEMA DE GESTIÓN DE FLOTA HIRATA 2.0
-- Base de Datos Completa y Funcional
-- VERSIÓN CORREGIDA: 2026-05-07
-- ============================================================================

-- Crear base de datos
DROP DATABASE IF EXISTS flota;
CREATE DATABASE IF NOT EXISTS flota CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE flota;

-- ============================================================================
-- TABLA: USUARIOS
-- ============================================================================
CREATE TABLE usuarios (
    id INT PRIMARY KEY AUTO_INCREMENT,
    usuario VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    rol ENUM('admin', 'informatico') NOT NULL,
    nombre_completo VARCHAR(150),
    email VARCHAR(100),
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ultima_sesion TIMESTAMP NULL,
    INDEX idx_usuario (usuario),
    INDEX idx_rol (rol)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TABLA: CAMIONES
-- ============================================================================
CREATE TABLE camiones (
    id INT PRIMARY KEY AUTO_INCREMENT,
    patente VARCHAR(20) UNIQUE NOT NULL,
    marca VARCHAR(100) NOT NULL,
    modelo VARCHAR(100) NOT NULL,
    anio INT,
    kilometraje INT DEFAULT 0,
    estado ENUM('activo', 'mantenimiento', 'inactivo', 'vendido') DEFAULT 'activo',
    capacidad_carga INT,
    tipo_combustible ENUM('Gasolina', 'Diésel', 'Gas', 'Eléctrico') DEFAULT 'Diésel',
    numero_chasis VARCHAR(50),
    numero_motor VARCHAR(50),
    color VARCHAR(50),
    propietario VARCHAR(150),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    notas TEXT,
    INDEX idx_patente (patente),
    INDEX idx_estado (estado),
    INDEX idx_marca (marca)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TABLA: KILOMETRAJE (Historial de incrementos)
-- ============================================================================
CREATE TABLE kilometraje (
    id INT PRIMARY KEY AUTO_INCREMENT,
    camion_id INT NOT NULL,
    km_agregados INT NOT NULL,
    km_total INT NOT NULL,
    conductor VARCHAR(150),
    ubicacion_inicio VARCHAR(200),
    ubicacion_fin VARCHAR(200),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (camion_id) REFERENCES camiones(id) ON DELETE CASCADE,
    INDEX idx_camion (camion_id),
    INDEX idx_fecha (fecha_registro)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TABLA: MANTENIMIENTO (Camiones) - VERSIÓN ACTUALIZADA
-- ============================================================================
CREATE TABLE mantenimiento (
    id INT PRIMARY KEY AUTO_INCREMENT,
    camion_id INT NOT NULL,
    tipo ENUM('Preventivo', 'Correctivo', 'Urgente') NOT NULL,
    descripcion TEXT NOT NULL,
    costo DECIMAL(10, 2) DEFAULT 0,
    prioridad ENUM('Baja', 'Media', 'Alta', 'Crítica') DEFAULT 'Media',
    taller VARCHAR(150),
    responsable VARCHAR(150),
    fecha DATE NOT NULL,
    fecha_inicio TIMESTAMP NULL,
    fecha_finalizacion TIMESTAMP NULL,
    estado ENUM('Pendiente', 'En Proceso', 'Completado', 'Cancelado') DEFAULT 'Pendiente',
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (camion_id) REFERENCES camiones(id) ON DELETE CASCADE,
    INDEX idx_camion (camion_id),
    INDEX idx_fecha (fecha),
    INDEX idx_estado (estado),
    INDEX idx_prioridad (prioridad)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TABLA: EQUIPOS (IT - Informática)
-- ============================================================================
CREATE TABLE equipos (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    tipo ENUM('PC', 'Laptop', 'Impresora', 'Router', 'Switch', 'Servidor', 'Proyector', 'Monitor', 'Otro') NOT NULL,
    marca VARCHAR(100),
    modelo VARCHAR(100),
    numero_serie VARCHAR(100) UNIQUE,
    estado ENUM('activo', 'inactivo', 'mantenimiento', 'donado', 'vendido') DEFAULT 'activo',
    ubicacion VARCHAR(150),
    costo DECIMAL(10, 2),
    fecha_compra DATE,
    garantia_hasta DATE,
    especificaciones TEXT,
    responsable VARCHAR(150),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_tipo (tipo),
    INDEX idx_estado (estado),
    INDEX idx_nombre (nombre)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TABLA: SOFTWARE
-- ============================================================================
CREATE TABLE software (
    id INT PRIMARY KEY AUTO_INCREMENT,
    equipo_id INT NOT NULL,
    nombre VARCHAR(150) NOT NULL,
    version VARCHAR(50),
    estado ENUM('Licenciado', 'Trial', 'Libre', 'Vencido') DEFAULT 'Licenciado',
    costo DECIMAL(10, 2),
    fecha_instalacion DATE NOT NULL,
    fecha_vencimiento DATE,
    numero_licencia VARCHAR(200),
    proveedor VARCHAR(150),
    soporte_hasta DATE,
    url_descarga VARCHAR(255),
    notas TEXT,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (equipo_id) REFERENCES equipos(id) ON DELETE CASCADE,
    INDEX idx_equipo (equipo_id),
    INDEX idx_nombre (nombre),
    INDEX idx_estado (estado)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TABLA: PIEZAS (Inventario)
-- ============================================================================
CREATE TABLE piezas (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(150) NOT NULL,
    categoria VARCHAR(100),
    cantidad INT NOT NULL DEFAULT 0,
    cantidad_minima INT DEFAULT 5,
    ubicacion VARCHAR(150),
    precio_unitario DECIMAL(10, 2),
    proveedor VARCHAR(150),
    numero_referencia VARCHAR(100),
    fecha_ultima_compra DATE,
    especificaciones TEXT,
    compatible_con VARCHAR(255),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_nombre (nombre),
    INDEX idx_categoria (categoria),
    INDEX idx_cantidad (cantidad)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TABLA: MANTENIMIENTO EQUIPOS (IT)
-- ============================================================================
CREATE TABLE mantenimiento_equipos (
    id INT PRIMARY KEY AUTO_INCREMENT,
    equipo_id INT NOT NULL,
    tipo ENUM('Preventivo', 'Correctivo', 'Urgente', 'Actualización') NOT NULL,
    descripcion TEXT NOT NULL,
    costo DECIMAL(10, 2) DEFAULT 0,
    prioridad ENUM('Baja', 'Media', 'Alta', 'Crítica') DEFAULT 'Media',
    responsable VARCHAR(150),
    proveedor VARCHAR(150),
    fecha DATE NOT NULL,
    fecha_inicio TIMESTAMP NULL,
    fecha_finalizacion TIMESTAMP NULL,
    estado ENUM('Pendiente', 'En Proceso', 'Completado', 'Cancelado') DEFAULT 'Pendiente',
    resultado TEXT,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (equipo_id) REFERENCES equipos(id) ON DELETE CASCADE,
    INDEX idx_equipo (equipo_id),
    INDEX idx_fecha (fecha),
    INDEX idx_estado (estado),
    INDEX idx_prioridad (prioridad)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TABLA: CONSUMO DE PIEZAS
-- ============================================================================
CREATE TABLE consumo_piezas (
    id INT PRIMARY KEY AUTO_INCREMENT,
    pieza_id INT NOT NULL,
    cantidad INT NOT NULL,
    motivo VARCHAR(200),
    responsable VARCHAR(150),
    fecha_consumo TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (pieza_id) REFERENCES piezas(id) ON DELETE CASCADE,
    INDEX idx_pieza (pieza_id),
    INDEX idx_fecha (fecha_consumo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TABLA: AUDITORÍA
-- ============================================================================
CREATE TABLE auditoria (
    id INT PRIMARY KEY AUTO_INCREMENT,
    usuario_id INT,
    accion VARCHAR(100) NOT NULL,
    tabla_afectada VARCHAR(50),
    registro_id INT,
    valores_antiguos JSON,
    valores_nuevos JSON,
    fecha_accion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ip_address VARCHAR(45),
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE SET NULL,
    INDEX idx_usuario (usuario_id),
    INDEX idx_tabla (tabla_afectada),
    INDEX idx_fecha (fecha_accion)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TABLA: ALERTAS
-- ============================================================================
CREATE TABLE alertas (
    id INT PRIMARY KEY AUTO_INCREMENT,
    tipo ENUM('Mantenimiento', 'Inventario', 'Licencia', 'Garantía', 'Sistema') NOT NULL,
    titulo VARCHAR(200) NOT NULL,
    descripcion TEXT,
    nivel ENUM('Bajo', 'Medio', 'Alto', 'Crítico') DEFAULT 'Medio',
    relacionado_con VARCHAR(50),
    relacionado_id INT,
    leida BOOLEAN DEFAULT FALSE,
    fecha_alerta TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_vencimiento DATE,
    INDEX idx_tipo (tipo),
    INDEX idx_nivel (nivel),
    INDEX idx_leida (leida)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TABLA: CONFIGURACIÓN DEL SISTEMA
-- ============================================================================
CREATE TABLE configuracion (
    id INT PRIMARY KEY AUTO_INCREMENT,
    clave VARCHAR(100) UNIQUE NOT NULL,
    valor VARCHAR(500),
    descripcion TEXT,
    tipo ENUM('String', 'Integer', 'Boolean', 'Decimal') DEFAULT 'String',
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_clave (clave)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TABLA: REPORTES
-- ============================================================================
CREATE TABLE reportes (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(150) NOT NULL,
    tipo ENUM('Camiones', 'Equipos', 'Mantenimiento', 'Inventario', 'Financiero') NOT NULL,
    descripcion TEXT,
    usuario_id INT,
    datos_reporte JSON,
    fecha_generacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE SET NULL,
    INDEX idx_tipo (tipo),
    INDEX idx_fecha (fecha_generacion)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- VISTAS ÚTILES PARA REPORTES
-- ============================================================================

-- Vista 1: Camiones con próximo mantenimiento
DROP VIEW IF EXISTS vw_camiones_proximo_mantenimiento;
CREATE VIEW vw_camiones_proximo_mantenimiento AS
SELECT 
    c.id,
    c.patente,
    c.marca,
    c.modelo,
    c.kilometraje,
    c.estado,
    m.id as mantenimiento_id,
    m.tipo,
    m.descripcion,
    m.fecha,
    m.estado as estado_mant,
    m.prioridad,
    DATEDIFF(m.fecha, CURDATE()) as dias_para_mantenimiento
FROM camiones c
LEFT JOIN mantenimiento m ON c.id = m.camion_id 
    AND m.estado IN ('Pendiente', 'En Proceso')
    AND m.fecha >= CURDATE()
ORDER BY m.fecha ASC;

-- Vista 2: Equipos y Software instalado
DROP VIEW IF EXISTS vw_equipos_software;
CREATE VIEW vw_equipos_software AS
SELECT 
    e.id as equipo_id,
    e.nombre as equipo,
    e.tipo,
    e.estado,
    COUNT(s.id) as cantidad_software,
    GROUP_CONCAT(CONCAT(s.nombre, ' v', s.version) SEPARATOR ', ') as software_instalado
FROM equipos e
LEFT JOIN software s ON e.id = s.equipo_id
GROUP BY e.id, e.nombre, e.tipo, e.estado;

-- Vista 3: Inventario bajo stock
DROP VIEW IF EXISTS vw_inventario_bajo_stock;
CREATE VIEW vw_inventario_bajo_stock AS
SELECT 
    id,
    nombre,
    categoria,
    cantidad,
    cantidad_minima,
    ubicacion,
    precio_unitario,
    (cantidad_minima - cantidad) as cantidad_requerida,
    (cantidad_minima - cantidad) * precio_unitario as valor_faltante
FROM piezas
WHERE cantidad <= cantidad_minima
ORDER BY valor_faltante DESC;

-- Vista 4: Resumen de costos de mantenimiento
DROP VIEW IF EXISTS vw_costos_mantenimiento;
CREATE VIEW vw_costos_mantenimiento AS
SELECT 
    DATE_FORMAT(fecha, '%Y-%m') as mes,
    SUM(costo) as costo_total,
    COUNT(*) as cantidad_mantenimientos,
    AVG(costo) as costo_promedio
FROM mantenimiento
WHERE estado = 'Completado'
GROUP BY DATE_FORMAT(fecha, '%Y-%m')
ORDER BY mes DESC;

-- Vista 5: Estado general de la flota
DROP VIEW IF EXISTS vw_estado_flota;
CREATE VIEW vw_estado_flota AS
SELECT 
    estado,
    COUNT(*) as cantidad,
    AVG(kilometraje) as km_promedio,
    MAX(kilometraje) as km_maximo,
    MIN(kilometraje) as km_minimo
FROM camiones
GROUP BY estado;

-- Vista 6: Software próximo a vencer
DROP VIEW IF EXISTS vw_software_por_vencer;
CREATE VIEW vw_software_por_vencer AS
SELECT 
    s.id,
    s.nombre,
    s.version,
    s.estado,
    s.fecha_vencimiento,
    e.nombre as equipo,
    DATEDIFF(s.fecha_vencimiento, CURDATE()) as dias_restantes
FROM software s
JOIN equipos e ON s.equipo_id = e.id
WHERE s.fecha_vencimiento IS NOT NULL 
    AND s.fecha_vencimiento <= DATE_ADD(CURDATE(), INTERVAL 30 DAY)
    AND s.estado != 'Vencido'
ORDER BY s.fecha_vencimiento ASC;

-- Vista 7: Mantenimientos Pendientes (VERSIÓN CORREGIDA)
DROP VIEW IF EXISTS vista_mantenimientos_pendientes;
CREATE VIEW vista_mantenimientos_pendientes AS
SELECT 
    c.id as camion_id,
    c.patente,
    m.id as mantenimiento_id,
    m.tipo,
    m.descripcion,
    m.fecha,
    m.prioridad,
    m.estado,
    DATEDIFF(CURDATE(), m.fecha) as dias_retraso
FROM mantenimiento m
JOIN camiones c ON m.camion_id = c.id
WHERE m.estado IN ('Pendiente', 'En Proceso')
ORDER BY m.prioridad DESC, m.fecha ASC;

-- Vista 8: Mantenimientos de Equipos Pendientes
DROP VIEW IF EXISTS vista_mantenimientos_equipos_pendientes;
CREATE VIEW vista_mantenimientos_equipos_pendientes AS
SELECT 
    e.id as equipo_id,
    e.nombre as equipo,
    me.id as mantenimiento_id,
    me.tipo,
    me.descripcion,
    me.fecha,
    me.prioridad,
    me.estado,
    DATEDIFF(CURDATE(), me.fecha) as dias_retraso
FROM mantenimiento_equipos me
JOIN equipos e ON me.equipo_id = e.id
WHERE me.estado IN ('Pendiente', 'En Proceso')
ORDER BY me.prioridad DESC, me.fecha ASC;

-- ============================================================================
-- INSERTAR DATOS DE EJEMPLO
-- ============================================================================

-- Usuarios
INSERT INTO usuarios (usuario, password, rol, nombre_completo, email, activo) VALUES
('admin', 'admin123', 'admin', 'Administrador General', 'admin@hirata.com', TRUE),
('informatico', 'info123', 'informatico', 'Técnico Informático', 'informatico@hirata.com', TRUE),
('admin2', 'admin456', 'admin', 'Jefe de Operaciones', 'jefe@hirata.com', TRUE);

-- Camiones
INSERT INTO camiones (patente, marca, modelo, anio, kilometraje, estado, capacidad_carga, tipo_combustible, numero_chasis, color, propietario) VALUES
('ABC1234', 'Toyota', 'Hiace', 2020, 15000, 'activo', 2000, 'Diésel', 'JTDZR05V802123456', 'Blanco', 'Hirata SA'),
('XYZ9876', 'Hyundai', 'H350', 2021, 22000, 'activo', 3500, 'Diésel', 'KMHEC4A46DU123456', 'Azul', 'Hirata SA'),
('DEF5678', 'Mercedes', 'Sprinter', 2019, 45000, 'activo', 4500, 'Diésel', 'WDAPF7CC9DL123456', 'Blanco', 'Hirata SA'),
('GHI2023', 'Isuzu', 'NPR', 2022, 8000, 'activo', 2500, 'Diésel', 'JHAC5C10102123456', 'Rojo', 'Hirata SA');

-- Kilometraje
INSERT INTO kilometraje (camion_id, km_agregados, km_total, conductor, ubicacion_inicio, ubicacion_fin) VALUES
(1, 1500, 15000, 'Juan Pérez', 'Almacén Central', 'Sucursal Sur'),
(1, 500, 15500, 'Juan Pérez', 'Sucursal Sur', 'Almacén Central'),
(2, 2000, 22000, 'Carlos López', 'Almacén Central', 'Sucursal Este'),
(3, 1200, 45000, 'Miguel García', 'Almacén Central', 'Sucursal Oeste');

-- Mantenimiento de camiones (CON COLUMNA prioridad)
INSERT INTO mantenimiento (camion_id, tipo, descripcion, costo, prioridad, taller, responsable, fecha, estado) VALUES
(1, 'Preventivo', 'Cambio de aceite y filtros', 250.00, 'Media', 'Taller García', 'Luis García', '2026-05-15', 'Completado'),
(2, 'Correctivo', 'Reparación de frenos', 800.00, 'Alta', 'Taller García', 'Luis García', '2026-05-20', 'En Proceso'),
(1, 'Preventivo', 'Revisión general', 500.00, 'Media', 'Taller García', 'Luis García', '2026-06-01', 'Pendiente'),
(3, 'Urgente', 'Reparación de motor', 2000.00, 'Crítica', 'Taller Mayor', 'Roberto Díaz', '2026-06-10', 'Pendiente');

-- Equipos
INSERT INTO equipos (nombre, tipo, marca, modelo, numero_serie, estado, ubicacion, costo, fecha_compra, responsable) VALUES
('PC-ADMIN-01', 'PC', 'Dell', 'OptiPlex 7090', 'J3K4L5M6N7', 'activo', 'Oficina Admin', 1200.00, '2023-06-15', 'Juan Pérez'),
('PC-ADMIN-02', 'PC', 'HP', 'EliteDesk 800', 'H8I9J0K1L2', 'activo', 'Oficina Admin', 1100.00, '2023-07-20', 'Juan Pérez'),
('Laptop-IT-01', 'Laptop', 'Dell', 'XPS 13', 'D1E2F3G4H5', 'activo', 'Área IT', 1500.00, '2024-01-10', 'Carlos López'),
('Impresora-01', 'Impresora', 'HP', 'LaserJet Pro', 'P9Q8R7S6T5', 'activo', 'Oficina Admin', 400.00, '2023-09-01', 'Juan Pérez'),
('Router-01', 'Router', 'Cisco', 'C1900', 'R1A2B3C4D5', 'activo', 'Cuarto de Red', 600.00, '2023-05-15', 'Carlos López'),
('Servidor-01', 'Servidor', 'Dell', 'PowerEdge R650', 'SV1E2R3V4R5', 'activo', 'Cuarto de Servidores', 4500.00, '2024-02-01', 'Carlos López');

-- Software
INSERT INTO software (equipo_id, nombre, version, estado, costo, fecha_instalacion, fecha_vencimiento, numero_licencia, proveedor) VALUES
(1, 'Windows 10 Pro', '10.0', 'Licenciado', 200.00, '2023-06-15', '2026-06-15', 'LIC-001-ABC-123', 'Microsoft'),
(1, 'Microsoft Office 2021', '2021', 'Licenciado', 150.00, '2023-06-15', '2026-06-15', 'LIC-002-OFF-123', 'Microsoft'),
(2, 'Windows 11 Pro', '11.0', 'Licenciado', 220.00, '2024-01-01', '2027-01-01', 'LIC-003-WIN-123', 'Microsoft'),
(2, 'Microsoft Office 365', '2024', 'Licenciado', 99.99, '2024-01-01', '2025-01-01', 'LIC-004-OFF-365', 'Microsoft'),
(3, 'Windows 11 Pro', '11.0', 'Licenciado', 220.00, '2024-01-10', '2027-01-10', 'LIC-005-WIN-123', 'Microsoft'),
(4, 'HP Smart', '1.5', 'Libre', 0.00, '2023-09-01', NULL, 'FREE-001', 'HP'),
(6, 'Windows Server 2022', '2022', 'Licenciado', 3000.00, '2024-02-01', '2026-02-01', 'LIC-006-SRV-123', 'Microsoft');

-- Piezas
INSERT INTO piezas (nombre, categoria, cantidad, cantidad_minima, ubicacion, precio_unitario, proveedor, numero_referencia) VALUES
('RAM 8GB DDR4', 'Memoria', 12, 5, 'Almacén A', 45.00, 'Tech Supplies', 'RAM-8GB-001'),
('RAM 16GB DDR4', 'Memoria', 8, 3, 'Almacén A', 85.00, 'Tech Supplies', 'RAM-16GB-001'),
('SSD 500GB NVMe', 'Almacenamiento', 15, 5, 'Almacén B', 55.00, 'Storage Plus', 'SSD-500-001'),
('HDD 1TB 7200RPM', 'Almacenamiento', 5, 3, 'Almacén B', 45.00, 'Storage Plus', 'HDD-1TB-001'),
('Teclados Mecánicos', 'Periféricos', 20, 10, 'Almacén C', 75.00, 'Gaming Gear', 'KEY-MEX-001'),
('Ratones Ópticos', 'Periféricos', 30, 15, 'Almacén C', 25.00, 'Gaming Gear', 'MOUSE-OPT-001'),
('Cables HDMI 2.0', 'Cables', 50, 20, 'Almacén D', 8.00, 'Cable World', 'HDMI-2.0-001'),
('Fuentes de Poder 500W', 'Fuentes', 6, 3, 'Almacén A', 120.00, 'Power Pro', 'PSU-500-001');

-- Mantenimiento de equipos (CON COLUMNA prioridad)
INSERT INTO mantenimiento_equipos (equipo_id, tipo, descripcion, costo, prioridad, responsable, proveedor, fecha, estado) VALUES
(1, 'Preventivo', 'Limpieza y optimización de sistema', 50.00, 'Media', 'Carlos López', 'Tech Services', '2026-04-15', 'Completado'),
(2, 'Correctivo', 'Cambio de disco duro defectuoso', 120.00, 'Alta', 'Carlos López', 'Tech Services', '2026-05-01', 'En Proceso'),
(4, 'Preventivo', 'Revisión general de impresora', 40.00, 'Baja', 'Carlos López', 'HP Support', '2026-05-02', 'Completado'),
(5, 'Preventivo', 'Actualización de firmware', 80.00, 'Media', 'Carlos López', 'Cisco Support', '2026-05-05', 'Pendiente');

-- Configuración del sistema
INSERT INTO configuracion (clave, valor, descripcion, tipo) VALUES
('sistema_nombre', 'Sistema Gestión Flota Hirata 2.0', 'Nombre del sistema', 'String'),
('sistema_version', '2.0', 'Versión del sistema', 'String'),
('empresa_nombre', 'Empresa Hirata SA', 'Nombre de la empresa', 'String'),
('empresa_email', 'info@hirata.com', 'Email de la empresa', 'String'),
('mantenimiento_preventivo_cada_km', '10000', 'Cada cuántos km hacer mantenimiento preventivo', 'Integer'),
('alerta_inventario_dias', '7', 'Días de anticipación para alertas de inventario', 'Integer'),
('alerta_licencia_dias', '30', 'Días de anticipación para alertas de licencias', 'Integer'),
('moneda', 'USD', 'Moneda del sistema', 'String');

-- ============================================================================
-- ÍNDICES ADICIONALES PARA OPTIMIZACIÓN
-- ============================================================================

CREATE INDEX idx_usuarios_activo ON usuarios(activo);
CREATE INDEX idx_camiones_kilometraje ON camiones(kilometraje);
CREATE INDEX idx_mantenimiento_tipo ON mantenimiento(tipo);
CREATE INDEX idx_equipos_tipo ON equipos(tipo);
CREATE INDEX idx_software_estado ON software(estado);
CREATE INDEX idx_piezas_categoria ON piezas(categoria);
CREATE INDEX idx_consumo_fecha ON consumo_piezas(fecha_consumo);

-- ============================================================================
-- MENSAJE DE ÉXITO
-- ============================================================================

SELECT '✅ BASE DE DATOS CREADA EXITOSAMENTE' as mensaje;
SELECT '📊 ESTADÍSTICAS:' as seccion;
SELECT (SELECT COUNT(*) FROM usuarios) as total_usuarios,
       (SELECT COUNT(*) FROM camiones) as total_camiones,
       (SELECT COUNT(*) FROM equipos) as total_equipos,
       (SELECT COUNT(*) FROM software) as total_software,
       (SELECT COUNT(*) FROM piezas) as total_piezas;