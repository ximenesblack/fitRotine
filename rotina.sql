use rotina;
SELECT id_usuario, nome, email FROM usuario;
-- 1. Tabela de Usuário / Perfil
CREATE TABLE IF NOT EXISTS usuario (
    id_usuario INTEGER PRIMARY KEY AUTO_INCREMENT,
    nome TEXT NOT NULL,
    email TEXT UNIQUE NOT NULL,
    senha TEXT NOT NULL,
    peso REAL,
    altura REAL,
    idade INTEGER,
    sexo TEXT
);

-- 2. Tabela de Rotina de Sono
CREATE TABLE IF NOT EXISTS rotina_sono (
    id_sono INTEGER PRIMARY KEY AUTO_INCREMENT,
    id_usuario INTEGER NOT NULL,
    horario_dormir TEXT NOT NULL,
    horario_acordar TEXT NOT NULL,
    FOREIGN KEY(id_usuario) REFERENCES usuario(id_usuario) ON DELETE CASCADE
);

-- 3. Tabela de Exercícios e Cargas (CRUD de Treino)
CREATE TABLE IF NOT EXISTS exercicio_carga (
    id_exercicio INTEGER PRIMARY KEY AUTO_INCREMENT,
    id_usuario INTEGER NOT NULL,
    nome_exercicio TEXT NOT NULL,
    carga_kg REAL NOT NULL,
    repeticoes INTEGER,
    data_registro TEXT NOT NULL,
    FOREIGN KEY(id_usuario) REFERENCES usuario(id_usuario) ON DELETE CASCADE
);