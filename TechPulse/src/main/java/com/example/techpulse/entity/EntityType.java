package com.example.techpulse.entity;

import lombok.Getter;

@Getter
public enum EntityType {
    COMPANY ("Компания"),
    USER ("ПОльзователь"),
    VACANCY("Вакансия");

    private final String displayName;

    EntityType(String displayName) {
        this.displayName = displayName;
    }



}
