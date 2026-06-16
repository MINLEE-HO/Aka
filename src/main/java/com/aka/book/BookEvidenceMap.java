package com.aka.book;

import com.aka.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "book_evidence_maps")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BookEvidenceMap extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private UUID bookDraftId;

    @Column(nullable = false)
    private UUID memorialId;

    private UUID memoryFactId;

    public BookEvidenceMap(UUID bookDraftId, UUID memorialId, UUID memoryFactId) {
        this.bookDraftId = bookDraftId;
        this.memorialId = memorialId;
        this.memoryFactId = memoryFactId;
    }
}
