CREATE TABLE receita (
    id               BIGSERIAL       NOT NULL,
    nome             VARCHAR(255)    NOT NULL,
    tempo_preparo    INT             NOT NULL,
    custo_aproximado DECIMAL(10, 2)  NOT NULL,
    PRIMARY KEY (id)
);

CREATE TABLE ingrediente (
    id      BIGSERIAL       NOT NULL,
    nome    VARCHAR(255)    NOT NULL,
    PRIMARY KEY (id)
);

CREATE TABLE receita_ingrediente (
    receita_id      BIGINT NOT NULL,
    ingrediente_id  BIGINT NOT NULL,
    PRIMARY KEY (receita_id, ingrediente_id),
    CONSTRAINT fk_receita
    FOREIGN KEY (receita_id)    REFERENCES receita (id)     ON DELETE CASCADE,
    CONSTRAINT fk_ingrediente
    FOREIGN KEY (ingrediente_id) REFERENCES ingrediente (id) ON DELETE CASCADE
);
