package com.aka.ai;

import com.aka.memorygraph.FactType;
import java.math.BigDecimal;

public record MemoryFactExtractionResult(
        FactType factType,
        String factValue,
        String evidenceText,
        BigDecimal confidenceScore,
        boolean userExplicit
) {
}
