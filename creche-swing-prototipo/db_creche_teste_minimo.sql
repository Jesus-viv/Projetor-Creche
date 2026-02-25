-- Banco mínimo para o protótipo Swing
DROP DATABASE IF EXISTS db_creche_teste;
CREATE DATABASE db_creche_teste
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
USE db_creche_teste;

CREATE TABLE tb_professor (
    id_professor      INT AUTO_INCREMENT PRIMARY KEY,
    nome              VARCHAR(100) NOT NULL,
    cargo             ENUM('Professor','Coordenador','Auxiliar') NOT NULL DEFAULT 'Professor',
    data_contratacao  DATE NOT NULL,
    ativo             TINYINT(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB;

CREATE TABLE usuario_sistema (
    id_usuario    INT AUTO_INCREMENT PRIMARY KEY,
    tipo_usuario  ENUM('Professor','Diretoria','Secretaria','Colaborador','Outro') NOT NULL,
    id_origem     INT NOT NULL,
    nome_usuario  VARCHAR(100) NOT NULL,
    ativo         TINYINT(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB;

CREATE TABLE tb_acesso (
    id_acesso    INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario   INT NOT NULL,
    senha        VARCHAR(255) NOT NULL,
    nivel_acesso ENUM('Comum','Administrador','Master') NOT NULL DEFAULT 'Comum',
    ativo        TINYINT(1) NOT NULL DEFAULT 1,
    CONSTRAINT fk_acesso_usuario
        FOREIGN KEY (id_usuario)
        REFERENCES usuario_sistema(id_usuario)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE=InnoDB;

INSERT INTO tb_professor (nome, cargo, data_contratacao, ativo)
VALUES
  ('João Silva', 'Professor', '2022-02-01', 1),
  ('Maria Santos', 'Professor', '2022-05-15', 1);

INSERT INTO usuario_sistema (tipo_usuario, id_origem, nome_usuario, ativo)
VALUES
  ('Professor', 1, 'joao.prof', 1),
  ('Professor', 2, 'maria.prof', 1);

INSERT INTO tb_acesso (id_usuario, senha, nivel_acesso, ativo)
VALUES
  (1, '123', 'Comum', 1),
  (2, '123', 'Comum', 1);