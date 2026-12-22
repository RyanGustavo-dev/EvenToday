package com.dev.evenToday.catalog.domain.enums;

public enum StatusEvent {
    AVAILABLE,
    CANCELED,
    FINISHED,
    DRAFT;

    public boolean isTransition(StatusEvent event){
        return switch(this){
            case DRAFT -> event == AVAILABLE || event == CANCELED;
            case AVAILABLE -> event == FINISHED;
            case FINISHED, CANCELED -> false;
        };
    }

}
