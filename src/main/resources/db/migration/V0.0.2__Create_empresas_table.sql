-- Create empresas table
CREATE TABLE gestao.empresas (
    id VARCHAR(36) PRIMARY KEY,
    cpf_cnpj VARCHAR(14) NOT NULL UNIQUE,
    email VARCHAR(1000) NOT NULL UNIQUE,
    senha VARCHAR(200) NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT true,
    data_criacao TIMESTAMP WITH TIME ZONE NOT NULL,
    data_atualizacao TIMESTAMP WITH TIME ZONE NOT NULL
);