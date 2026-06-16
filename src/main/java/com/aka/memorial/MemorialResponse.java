package com.aka.memorial;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record MemorialResponse(
        UUID id,
        UUID userId,
        UUID projectId,
        String originalText,
        LocalDate eventDate,
        DatePrecision datePrecision,
        UUID aiJobId,
        Instant createdAt,
        Instant updatedAt
) {

    static MemorialResponse from(Memorial memorial, UUID aiJobId) {
        return new MemorialResponse(
                memorial.getId(),
                memorial.getUserId(),
                memorial.getProjectId(),
                memorial.getOriginalText(),
                memorial.getEventDate(),
                memorial.getDatePrecision(),
                aiJobId,
                memorial.getCreatedAt(),
                memorial.getUpdatedAt()
        );
    }
}
