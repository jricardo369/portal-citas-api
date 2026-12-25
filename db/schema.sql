-- Script BD generado a partir de entidades JPA del proyecto (portal-citas-api / clinica-dental)
-- Motor: MySQL 8.x
-- Nota: longitudes/tipos se ajustaron a valores prácticos cuando las anotaciones eran inconsistentes.

CREATE DATABASE IF NOT EXISTS dental
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
USE dental;

-- =========================
-- Catálogos / base
-- =========================
CREATE TABLE IF NOT EXISTS sociedad (
  id_sociedad INT NOT NULL AUTO_INCREMENT,
  nombre VARCHAR(100) NOT NULL,
  fecha_creacion TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  estatus TINYINT(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (id_sociedad)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS membresia (
  id_membresia INT NOT NULL AUTO_INCREMENT,
  descripcion VARCHAR(100) NOT NULL,
  duracion INT NOT NULL DEFAULT 0,
  PRIMARY KEY (id_membresia)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS membresias_de_sociedad (
  id_membresia INT NOT NULL,
  id_sociedad INT NOT NULL,
  fecha_caducidad TIMESTAMP NULL,
  PRIMARY KEY (id_membresia, id_sociedad),
  CONSTRAINT fk_memb_soc_membresia FOREIGN KEY (id_membresia) REFERENCES membresia(id_membresia),
  CONSTRAINT fk_memb_soc_sociedad FOREIGN KEY (id_sociedad) REFERENCES sociedad(id_sociedad)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS usuario (
  id_usuario INT NOT NULL AUTO_INCREMENT,
  usuario VARCHAR(45) NOT NULL,
  contrasenia VARCHAR(255) NOT NULL,
  nombre VARCHAR(150) NULL,
  direccion VARCHAR(255) NULL,
  telefono VARCHAR(30) NULL,
  ciudad VARCHAR(100) NULL,
  correo_electronico VARCHAR(150) NULL,
  fecha_creacion TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  id_sociedad INT NOT NULL,
  rol VARCHAR(30) NULL,
  intentos INT NOT NULL DEFAULT 0,
  estatus VARCHAR(1) NOT NULL DEFAULT '1',
  paciente INT NOT NULL DEFAULT 0,
  edad INT NULL,
  sexo VARCHAR(10) NULL,
  PRIMARY KEY (id_usuario),
  UNIQUE KEY uk_usuario_usuario (usuario),
  CONSTRAINT fk_usuario_sociedad FOREIGN KEY (id_sociedad) REFERENCES sociedad(id_sociedad)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS permiso (
  id INT NOT NULL AUTO_INCREMENT,
  nombre VARCHAR(100) NOT NULL,
  PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS usuario_permiso (
  id_usuario INT NOT NULL,
  id_permiso INT NOT NULL,
  PRIMARY KEY (id_usuario, id_permiso),
  CONSTRAINT fk_up_usuario FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario) ON DELETE CASCADE,
  CONSTRAINT fk_up_permiso FOREIGN KEY (id_permiso) REFERENCES permiso(id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS paciente (
  id_paciente INT NOT NULL AUTO_INCREMENT,
  nombre VARCHAR(150) NOT NULL,
  direccion VARCHAR(255) NULL,
  telefono VARCHAR(30) NULL,
  ciudad VARCHAR(100) NULL,
  correo_electronico VARCHAR(150) NULL,
  ocupacion VARCHAR(100) NULL,
  fecha_creacion TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  id_sociedad INT NOT NULL,
  estatus INT NOT NULL DEFAULT 1,
  edad INT NULL,
  fecha_modificacion TIMESTAMP NULL,
  sexo VARCHAR(1) NULL,
  iniciales VARCHAR(10) NULL,
  con_historia_clinica TINYINT(1) NOT NULL DEFAULT 0,
  PRIMARY KEY (id_paciente),
  CONSTRAINT fk_paciente_sociedad FOREIGN KEY (id_sociedad) REFERENCES sociedad(id_sociedad)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS tipo_movimiento (
  id_tipo INT NOT NULL AUTO_INCREMENT,
  descripcion VARCHAR(100) NOT NULL,
  PRIMARY KEY (id_tipo)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS metodo_pago (
  id_metodo_pago INT NOT NULL AUTO_INCREMENT,
  descripcion VARCHAR(100) NOT NULL,
  codigo VARCHAR(50) NULL,
  PRIMARY KEY (id_metodo_pago)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS movimiento (
  id_movimiento INT NOT NULL AUTO_INCREMENT,
  fecha TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  monto DECIMAL(12,2) NOT NULL DEFAULT 0.00,
  descripcion VARCHAR(255) NULL,
  id_paciente INT NOT NULL,
  id_tipo_movimiento INT NOT NULL,
  id_metodo_pago INT NOT NULL,
  folio VARCHAR(100) NULL,
  PRIMARY KEY (id_movimiento),
  KEY idx_mov_paciente (id_paciente),
  KEY idx_mov_tipo (id_tipo_movimiento),
  KEY idx_mov_metodo (id_metodo_pago),
  CONSTRAINT fk_mov_paciente FOREIGN KEY (id_paciente) REFERENCES paciente(id_paciente),
  CONSTRAINT fk_mov_tipo FOREIGN KEY (id_tipo_movimiento) REFERENCES tipo_movimiento(id_tipo),
  CONSTRAINT fk_mov_metodo FOREIGN KEY (id_metodo_pago) REFERENCES metodo_pago(id_metodo_pago)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS tipo_historial (
  id_tipo_historial INT NOT NULL AUTO_INCREMENT,
  descripcion VARCHAR(100) NOT NULL,
  PRIMARY KEY (id_tipo_historial)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS historial (
  id INT NOT NULL AUTO_INCREMENT,
  descripcion VARCHAR(500) NULL,
  fecha TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  id_paciente INT NOT NULL,
  id_usuario INT NOT NULL,
  tipo INT NOT NULL,
  PRIMARY KEY (id),
  KEY idx_hist_paciente (id_paciente),
  KEY idx_hist_usuario (id_usuario),
  KEY idx_hist_tipo (tipo),
  CONSTRAINT fk_hist_paciente FOREIGN KEY (id_paciente) REFERENCES paciente(id_paciente),
  CONSTRAINT fk_hist_usuario FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario),
  CONSTRAINT fk_hist_tipo FOREIGN KEY (tipo) REFERENCES tipo_historial(id_tipo_historial)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS adjunto (
  id INT NOT NULL AUTO_INCREMENT,
  ruta VARCHAR(500) NOT NULL,
  id_historial INT NOT NULL,
  PRIMARY KEY (id),
  KEY idx_adj_historial (id_historial),
  CONSTRAINT fk_adj_historial FOREIGN KEY (id_historial) REFERENCES historial(id) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS cita (
  id INT NOT NULL AUTO_INCREMENT,
  comentario VARCHAR(500) NULL,
  fecha TIMESTAMP NULL,
  id_paciente INT NOT NULL,
  hora VARCHAR(10) NULL,
  tipo VARCHAR(20) NULL,
  id_usuario INT NOT NULL,
  PRIMARY KEY (id),
  KEY idx_cita_paciente (id_paciente),
  KEY idx_cita_usuario (id_usuario),
  CONSTRAINT fk_cita_paciente FOREIGN KEY (id_paciente) REFERENCES paciente(id_paciente),
  CONSTRAINT fk_cita_usuario FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS historia_clinica (
  id_historia_clinica INT NOT NULL AUTO_INCREMENT,
  id_paciente INT NOT NULL,
  ha_sido_hospitalizado TINYINT(1) NOT NULL DEFAULT 0,
  tratamiento_medico TINYINT(1) NOT NULL DEFAULT 0,
  tratamiento_medico_esp VARCHAR(255) NULL,
  tomando_medicamento TINYINT(1) NOT NULL DEFAULT 0,
  tomando_medicamento_esp VARCHAR(255) NULL,
  alergico TINYINT(1) NOT NULL DEFAULT 0,
  alergico_esp VARCHAR(255) NULL,
  hemorragias_trat_especial TINYINT(1) NOT NULL DEFAULT 0,
  compl_anestecia_local TINYINT(1) NOT NULL DEFAULT 0,
  sangra_excesivamente TINYINT(1) NOT NULL DEFAULT 0,
  prob_presion_arterial TINYINT(1) NOT NULL DEFAULT 0,
  prob_presion_arterial_esp VARCHAR(255) NULL,
  recibido_transfusion_sanguinea TINYINT(1) NOT NULL DEFAULT 0,
  embarazada TINYINT(1) NOT NULL DEFAULT 0,
  tomando_pastillas_anticonceptivas TINYINT(1) NOT NULL DEFAULT 0,
  padece_enfermedades VARCHAR(500) NULL,
  fecha_ultima_visita VARCHAR(30) NULL,
  dias_al_dia_cepillado VARCHAR(30) NULL,
  utiliza_hilo_dental TINYINT(1) NOT NULL DEFAULT 0,
  accesorio_extra_higiene TINYINT(1) NOT NULL DEFAULT 0,
  tratamiento_dental TINYINT(1) NOT NULL DEFAULT 0,
  limitacion_abrir_boca TINYINT(1) NOT NULL DEFAULT 0,
  fuma TINYINT(1) NOT NULL DEFAULT 0,
  muerde_unas TINYINT(1) NOT NULL DEFAULT 0,
  aprieta_dientes TINYINT(1) NOT NULL DEFAULT 0,
  respira_por_la_boca TINYINT(1) NOT NULL DEFAULT 0,
  sangra_encias TINYINT(1) NOT NULL DEFAULT 0,
  observaciones VARCHAR(500) NULL,
  PRIMARY KEY (id_historia_clinica),
  KEY idx_hc_paciente (id_paciente),
  CONSTRAINT fk_hc_paciente FOREIGN KEY (id_paciente) REFERENCES paciente(id_paciente)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS configuracion (
  id_configuracion INT NOT NULL AUTO_INCREMENT,
  correos VARCHAR(500) NULL,
  dias_permitidos VARCHAR(100) NULL,
  color_base VARCHAR(50) NULL,
  logo VARCHAR(500) NULL,
  id_sociedad INT NOT NULL,
  PRIMARY KEY (id_configuracion),
  CONSTRAINT fk_config_sociedad FOREIGN KEY (id_sociedad) REFERENCES sociedad(id_sociedad)
) ENGINE=InnoDB;

-- =========================
-- Datos iniciales mínimos (ajustar según necesidad)
-- =========================
INSERT INTO sociedad (nombre, estatus) VALUES ('Dental', 1);

INSERT INTO tipo_movimiento (descripcion) VALUES ('Cargo'), ('Abono');

INSERT INTO metodo_pago (descripcion, codigo) VALUES
  ('Efectivo', 'EFECTIVO'),
  ('Tarjeta', 'TARJETA'),
  ('Transferencia', 'TRANSFERENCIA');

INSERT INTO tipo_historial (descripcion) VALUES
  ('Consulta'),
  ('Tratamiento'),
  ('Nota');

INSERT INTO membresia (descripcion, duracion) VALUES ('Mensual', 30), ('Anual', 365);
