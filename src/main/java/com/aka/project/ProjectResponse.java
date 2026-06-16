package com.aka.project;

import java.time.Instant;
import java.util.UUID;

public record ProjectResponse(
        UUID id,
        UUID userId,
        String title,
        String rawIntent,
        ProjectStatus status,
        Instant createdAt,
        Instant updatedAt
) {

    static ProjectResponse from(BookProject project) {
        return new ProjectResponse(
                project.getId(),
                project.getUserId(),
                project.getTitle(),
                project.getRawIntent(),
                project.getStatus(),
                project.getCreatedAt(),
                project.getUpdatedAt()
        );
    }
}
