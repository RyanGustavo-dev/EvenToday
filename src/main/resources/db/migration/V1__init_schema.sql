CREATE TABLE local (
    id UUID primary key,
    logradouro VARCHAR(255),
    bairro VARCHAR(255),
    cidade VARCHAR(255),
    estado VARCHAR(255)
);

CREATE TABLE eventos (
    id UUID primary key,
    descricao VARCHAR(255),
    capacidade INTEGER,
    local_id UUID,

    CONSTRAINT fk_eventos_local
        FOREIGN KEY (local_id)
        REFERENCES local(id)
);

CREATE TABLE ingressos (
    id UUID PRIMARY KEY,
    valor DOUBLE PRECISION,
    modalidade VARCHAR(255),
    evento_id UUID,
    tipo_ingresso VARCHAR(50),

    CONSTRAINT fk_ingressos_evento
        FOREIGN KEY (evento_id)
        REFERENCES eventos(id)
)
