package com.example.techpulse.dto;

import jakarta.validation.constraints.NotBlank;
import org.springframework.validation.annotation.Validated;

@Validated


public record VacancyRequest(@NotBlank String vacancyTitle,@NotBlank String vacancyDescription) {
}
