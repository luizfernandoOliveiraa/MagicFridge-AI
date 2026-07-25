CREATE TABLE tb_food_item (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    categoria VARCHAR(255) NOT NULL CHECK (categoria IN ('VEGETAIS', 'CARNES', 'LATICINIOS', 'FRUTAS')),
    quantidade INT NOT NULL,
    validade TIMESTAMP NOT NULL
);