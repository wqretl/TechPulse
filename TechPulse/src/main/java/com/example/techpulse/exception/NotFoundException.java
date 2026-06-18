package com.example.techpulse.exception;

import com.example.techpulse.entity.EntityType;
import lombok.Getter;

@Getter
public class NotFoundException extends RuntimeException {

    private final EntityType entityType;
    private final Long id;

    public NotFoundException(EntityType entityType, Long id) {
            super(entityType + " c " + id + " не найдена");
            this.entityType = entityType;
            this.id = id;
    }


}

