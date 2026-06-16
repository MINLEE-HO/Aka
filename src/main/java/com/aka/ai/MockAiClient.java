package com.aka.ai;

import com.aka.memorial.Memorial;
import com.aka.memorygraph.MemoryFact;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class MockAiClient implements AiClient {

    @Override
    public List<MemoryFactExtractionResult> extractFacts(Memorial memorial) {
        return List.of();
    }

    @Override
    public BookEditingResult editBook(String projectTitle, List<Memorial> memorials, List<MemoryFact> facts) {
        String title = projectTitle == null || projectTitle.isBlank() ? "Untitled Aka Draft" : projectTitle;
        String qualityWarning = memorials.size() < 3
                ? "입력된 기록이 적어 책의 분량과 밀도가 낮을 수 있습니다."
                : null;

        StringBuilder content = new StringBuilder();
        content.append("# ").append(title).append(System.lineSeparator()).append(System.lineSeparator());
        if (memorials.isEmpty()) {
            content.append("아직 기록된 기억이 없습니다.");
        } else {
            for (int i = 0; i < memorials.size(); i++) {
                Memorial memorial = memorials.get(i);
                content.append("## 기록 ").append(i + 1).append(System.lineSeparator());
                if (memorial.getEventDate() != null) {
                    content.append("_").append(memorial.getEventDate()).append("_")
                            .append(System.lineSeparator()).append(System.lineSeparator());
                }
                content.append(memorial.getOriginalText()).append(System.lineSeparator()).append(System.lineSeparator());
            }
        }

        return new BookEditingResult(title, content.toString().trim(), qualityWarning);
    }
}
