package com.aka.memorygraph;

import com.aka.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "memory_facts")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MemoryFact extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private UUID memorialId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private FactType factType;

    @Column(nullable = false, columnDefinition = "text")
    private String factValue;

    @Column(columnDefinition = "text")
    private String evidenceText;

    @Column(nullable = false, precision = 4, scale = 3)
    private BigDecimal confidenceScore;

    @Column(nullable = false)
    private boolean userExplicit;
}
