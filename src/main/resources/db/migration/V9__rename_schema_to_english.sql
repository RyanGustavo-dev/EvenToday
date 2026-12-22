ALTER TABLE local RENAME TO venues;
ALTER TABLE venues RENAME COLUMN nome TO name;
ALTER TABLE venues RENAME COLUMN logradouro TO street;
ALTER TABLE venues RENAME COLUMN bairro TO neighborhood;
ALTER TABLE venues RENAME COLUMN cidade TO city;
ALTER TABLE venues RENAME COLUMN estado TO state;
ALTER TABLE venues RENAME COLUMN numero TO number;
ALTER TABLE venues RENAME COLUMN cep TO zip_code;
ALTER TABLE venues RENAME CONSTRAINT local_pkey TO venues_pkey;

ALTER TABLE eventos RENAME TO events;
ALTER TABLE events RENAME COLUMN nome TO name;
ALTER TABLE events RENAME COLUMN descricao TO description;
ALTER TABLE events RENAME COLUMN capacidade TO capacity;
ALTER TABLE events RENAME COLUMN data_evento TO event_date;
ALTER TABLE events RENAME COLUMN status_evento TO status_event;
ALTER TABLE events RENAME COLUMN local_id TO venue_id;
ALTER TABLE events RENAME CONSTRAINT eventos_pkey TO events_pkey;
ALTER TABLE events RENAME CONSTRAINT fk_eventos_local TO fk_events_venue;
ALTER TABLE events RENAME CONSTRAINT capacidade_check TO capacity_check;

ALTER TABLE tipo_ingressos RENAME TO ticket_types;
ALTER TABLE ticket_types RENAME COLUMN valor TO price;
ALTER TABLE ticket_types RENAME COLUMN modalidade TO modality;
ALTER TABLE ticket_types RENAME COLUMN tipo_ingresso TO category;
ALTER TABLE ticket_types RENAME COLUMN evento_id TO event_id;
ALTER TABLE ticket_types RENAME CONSTRAINT ingressos_pkey TO ticket_types_pkey;
ALTER TABLE ticket_types RENAME CONSTRAINT fk_ingressos_evento TO fk_ticket_types_event;

UPDATE events
SET status_event = CASE status_event
    WHEN 'DISPONIVEL' THEN 'AVAILABLE'
    WHEN 'CANCELADO' THEN 'CANCELED'
    WHEN 'FINALIZADO' THEN 'FINISHED'
    WHEN 'RASCUNHO' THEN 'DRAFT'
    ELSE status_event
END;
