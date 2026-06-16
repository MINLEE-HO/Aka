package com.aka.book;

import com.aka.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "book_drafts")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BookDraft extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private UUID userId;

    @Column(nullable = false)
    private UUID projectId;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, columnDefinition = "text")
    private String content;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private BookDraftStatus status;

    @Column(columnDefinition = "text")
    private String qualityWarning;

    public BookDraft(UUID userId, UUID projectId, String title, String content, String qualityWarning) {
        this.userId = userId;
        this.projectId = projectId;
        this.title = title;
        this.content = content;
        this.status = BookDraftStatus.DRAFT;
        this.qualityWarning = qualityWarning;
    }
}
