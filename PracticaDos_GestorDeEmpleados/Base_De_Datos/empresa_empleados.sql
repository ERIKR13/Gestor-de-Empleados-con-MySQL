-- 1) Crear base de datos
CREATE DATABASE IF NOT EXISTS empresa_empleados
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_general_ci;

USE empresa_empleados;

-- 2) Tabla de departamentos (catálogo)
CREATE TABLE departamento (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(50) NOT NULL UNIQUE
);

-- 3) Tabla de empleados
CREATE TABLE empleado (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(50) NOT NULL,
  apellido_paterno VARCHAR(50) NOT NULL,
  apellido_materno VARCHAR(50),
  departamento_id INT NOT NULL,
  salario DECIMAL(10,2) NOT NULL,
  numero_cuenta VARCHAR(30) NOT NULL,
  FOREIGN KEY (departamento_id) REFERENCES departamento(id)
);

-- 4) Insertar los 3 departamentos requeridos
INSERT INTO departamento (nombre) VALUES
  ('Sistemas'),
  ('Calidad'),
  ('Recursos Humanos');

-- 5) Consultar para probar
SELECT * FROM departamento;
SELECT * FROM empleado;
DELETE FROM empleado WHERE numero_cuenta = 142536;