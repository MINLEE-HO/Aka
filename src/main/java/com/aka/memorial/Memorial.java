package com.aka.memorial;

import com.aka.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "memorials")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Memorial extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private UUID userId;

    @Column(nullable = false)
    private UUID projectId;

    @Column(nullable = false, columnDefinition = "text", updatable = false)
    private String originalText;

    private LocalDate eventDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private DatePrecision datePrecision;

    public Memorial(UUID userId, UUID projectId, String originalText, LocalDate eventDate, DatePrecision datePrecision) {
        this.userId = userId;
        this.projectId = projectId;
        this.originalText = originalText;
        this.eventDate = eventDate;
        this.datePrecision = datePrecision == null ? DatePrecision.UNKNOWN : datePrecision;
    }
}
