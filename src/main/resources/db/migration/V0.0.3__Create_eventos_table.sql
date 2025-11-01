-- Create aplicacao schema if not exists
CREATE SCHEMA IF NOT EXISTS aplicacao;

-- Create eventos table
CREATE TABLE aplicacao.eventos (
    id VARCHAR(36) PRIMARY KEY,
    categoria VARCHAR(255) NOT NULL,
    acao VARCHAR(255) NOT NULL,
    descricao TEXT NOT NULL,
    empresa_id VARCHAR(36) NOT NULL,
    data_criacao TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT fk_eventos_empresa FOREIGN KEY (empresa_id) REFERENCES gestao.empresas(id)
);

-- Note: Business entity uses existing gestao.empresas table created in V0.0.2__Create_empresas_table.sql