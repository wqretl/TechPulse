package com.example.techpulse.dto;

import java.time.LocalDateTime;

public record ErrorDTO(

        String message,
        int HttpCode,
        LocalDateTime localDateTime

) {
}
