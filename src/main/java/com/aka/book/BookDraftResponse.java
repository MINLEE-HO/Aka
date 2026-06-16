package com.aka.book;

import java.time.Instant;
import java.util.UUID;

public record BookDraftResponse(
        UUID id,
        UUID userId,
        UUID projectId,
        String title,
        String content,
        BookDraftStatus status,
        String qualityWarning,
        Instant createdAt,
        Instant updatedAt
) {

    static BookDraftResponse from(BookDraft draft) {
        return new BookDraftResponse(
                draft.getId(),
                draft.getUserId(),
                draft.getProjectId(),
                draft.getTitle(),
                draft.getContent(),
                draft.getStatus(),
                draft.getQualityWarning(),
                draft.getCreatedAt(),
                draft.getUpdatedAt()
        );
    }
}
