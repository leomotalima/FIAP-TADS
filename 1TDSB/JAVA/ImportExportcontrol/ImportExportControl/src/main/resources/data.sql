-- Drop das tabelas na ordem correta (evita erros de foreign key)
DROP TABLE IF EXISTS documento;
DROP TABLE IF EXISTS transporte;
DROP TABLE IF EXISTS importacao;
DROP TABLE IF EXISTS exportacao;
DROP TABLE IF EXISTS operacao_comercial;
DROP TABLE IF EXISTS empresa;

-- Criação da tabela empresa
CREATE TABLE empresa (
                         cnpj VARCHAR(20) PRIMARY KEY,
                         nome VARCHAR(100),
                         pais VARCHAR(50),
                         rua VARCHAR(100),
                         cidade VARCHAR(100),
                         estado VARCHAR(50),
                         cep VARCHAR(10)
);

-- Criação da tabela operacao_comercial
CREATE TABLE operacao_comercial (
                                    codigo_operacao VARCHAR(50),
                                    empresa_cnpj VARCHAR(20),
                                    data_registro DATE,
                                    valor_total DECIMAL(15, 2),
                                    PRIMARY KEY (codigo_operacao, empresa_cnpj),
                                    FOREIGN KEY (empresa_cnpj) REFERENCES empresa(cnpj)
);

-- Criação da tabela exportacao
CREATE TABLE exportacao (
                            codigo_operacao VARCHAR(50),
                            empresa_cnpj VARCHAR(20),
                            destino_final VARCHAR(100),
                            incoterm VARCHAR(50),
                            PRIMARY KEY (codigo_operacao, empresa_cnpj),
                            FOREIGN KEY (codigo_operacao, empresa_cnpj) REFERENCES operacao_comercial(codigo_operacao, empresa_cnpj)
);

-- Criação da tabela importacao
CREATE TABLE importacao (
                            codigo_operacao VARCHAR(50),
                            empresa_cnpj VARCHAR(20),
                            origem_carga VARCHAR(100),
                            pais_origem VARCHAR(50),
                            PRIMARY KEY (codigo_operacao, empresa_cnpj),
                            FOREIGN KEY (codigo_operacao, empresa_cnpj) REFERENCES operacao_comercial(codigo_operacao, empresa_cnpj)
);

-- Criação da tabela transporte
CREATE TABLE transporte (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            tipo VARCHAR(50),
                            data_embarque DATE,
                            origem VARCHAR(100),
                            destino VARCHAR(100),
                            codigo_operacao VARCHAR(50),
                            empresa_cnpj VARCHAR(20),
                            FOREIGN KEY (codigo_operacao, empresa_cnpj) REFERENCES operacao_comercial(codigo_operacao, empresa_cnpj)
);

-- Criação da tabela documento
CREATE TABLE documento (
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                           tipo VARCHAR(50),
                           nome VARCHAR(100),
                           data_emissao DATE,
                           codigo_operacao VARCHAR(50),
                           empresa_cnpj VARCHAR(20),
                           FOREIGN KEY (codigo_operacao, empresa_cnpj) REFERENCES operacao_comercial(codigo_operacao, empresa_cnpj)
);

-- Inserts na tabela empresa
INSERT INTO empresa (cnpj, nome, pais, rua, cidade, estado, cep) VALUES
                                                                     ('12345678000190', 'FIAP Inc.', 'Brasil', 'Avenida Paulista, 1000', 'São Paulo', 'SP', '01310100'),
                                                                     ('98765432000110', 'TechSolutions Ltda.', 'Brasil', 'Rua do Sol, 200', 'Campinas', 'SP', '13010200'),
                                                                     ('55443221000177', 'Global Movers', 'Chile', 'Calle Falsa, 123', 'Santiago', 'RM', '8320000');

-- Inserts na tabela operacao_comercial
INSERT INTO operacao_comercial (codigo_operacao, empresa_cnpj, data_registro, valor_total) VALUES
                                                                                               ('OP001', '12345678000190', DATE '2025-04-30', 10000.00),
                                                                                               ('OP002', '98765432000110', DATE '2025-04-25', 25000.00),
                                                                                               ('OP003', '55443221000177', DATE '2025-05-01', 15000.00);

-- Inserts na tabela exportacao
INSERT INTO exportacao (codigo_operacao, empresa_cnpj, destino_final, incoterm) VALUES
                                                                                    ('OP001', '12345678000190', 'Estados Unidos', 'FOB'),
                                                                                    ('OP002', '98765432000110', 'Alemanha', 'CIF'),
                                                                                    ('OP003', '55443221000177', 'Chile', 'EXW');

-- Inserts na tabela importacao
INSERT INTO importacao (codigo_operacao, empresa_cnpj, origem_carga, pais_origem) VALUES
                                                                                      ('OP001', '12345678000190', 'China', 'China'),
                                                                                      ('OP002', '98765432000110', 'Estados Unidos', 'EUA'),
                                                                                      ('OP003', '55443221000177', 'Alemanha', 'Alemanha');

-- Inserts na tabela transporte
INSERT INTO transporte (tipo, data_embarque, origem, destino, codigo_operacao, empresa_cnpj) VALUES
                                                                                                 ('Navio', DATE '2025-06-15', 'Porto de Santos', 'Hamburgo', 'OP001', '12345678000190'),
                                                                                                 ('Avião', DATE '2025-06-20', 'Aeroporto de Guarulhos', 'Miami', 'OP002', '98765432000110'),
                                                                                                 ('Rodoviário', DATE '2025-06-25', 'Fábrica de Campinas', 'São Paulo', 'OP003', '55443221000177');

-- Inserts na tabela documento
INSERT INTO documento (tipo, nome, data_emissao, codigo_operacao, empresa_cnpj) VALUES
                                                                                    ('Invoice', 'Invoice 001', DATE '2025-04-30', 'OP001', '12345678000190'),
                                                                                    ('Packing List', 'Packing List 002', DATE '2025-04-25', 'OP002', '98765432000110'),
                                                                                    ('Bill of Lading', 'BL 003', DATE '2025-05-01', 'OP003', '55443221000177');
