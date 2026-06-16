package com.aka.memorial;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;

public record CreateMemorialRequest(
        @NotNull UUID userId,
        @NotBlank String originalText,
        LocalDate eventDate,
        DatePrecision datePrecision
) {
}
