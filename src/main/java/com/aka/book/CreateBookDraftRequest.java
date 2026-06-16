package com.aka.book;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record CreateBookDraftRequest(
        @NotNull UUID userId
) {
}
