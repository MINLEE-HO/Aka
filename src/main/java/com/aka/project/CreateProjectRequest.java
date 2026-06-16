package com.aka.project;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.UUID;

public record CreateProjectRequest(
        @NotNull UUID userId,
        @NotBlank @Size(max = 160) String title,
        String rawIntent
) {
}
