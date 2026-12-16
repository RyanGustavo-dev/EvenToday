ALTER TABLE eventos
ADD CONSTRAINT capacidade_check CHECK (capacidade >= 0);