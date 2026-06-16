package com.aka.ai;

import com.aka.memorial.Memorial;
import com.aka.memorygraph.MemoryFact;
import java.util.List;

public interface AiClient {

    List<MemoryFactExtractionResult> extractFacts(Memorial memorial);

    BookEditingResult editBook(String projectTitle, List<Memorial> memorials, List<MemoryFact> facts);
}
