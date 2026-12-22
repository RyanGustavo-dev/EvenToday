package com.dev.evenToday.catalog.domain.enums;

public enum StatusEvent {
    DISPONIVEL,
    CANCELADO,
    FINALIZADO,
    RASCUNHO;

    public boolean isTransition(StatusEvent evento){
        return switch(this){
            case RASCUNHO -> evento == DISPONIVEL || evento == CANCELADO;
            case DISPONIVEL -> evento == FINALIZADO;
            case FINALIZADO, CANCELADO -> false;
        };
    }

}
