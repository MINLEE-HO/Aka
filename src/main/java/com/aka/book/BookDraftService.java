package com.aka.book;

import com.aka.ai.AiClient;
import com.aka.ai.BookEditingResult;
import com.aka.common.ResourceNotFoundException;
import com.aka.memorial.Memorial;
import com.aka.memorial.MemorialRepository;
import com.aka.memorygraph.MemoryFact;
import com.aka.memorygraph.MemoryFactRepository;
import com.aka.project.BookProject;
import com.aka.project.BookProjectRepository;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BookDraftService {

    private final BookProjectRepository projectRepository;
    private final MemorialRepository memorialRepository;
    private final MemoryFactRepository memoryFactRepository;
    private final BookDraftRepository bookDraftRepository;
    private final BookEvidenceMapRepository evidenceMapRepository;
    private final AiClient aiClient;

    @Transactional
    public BookDraftResponse create(UUID projectId, CreateBookDraftRequest request) {
        BookProject project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found: " + projectId));
        if (!project.getUserId().equals(request.userId())) {
            throw new ResourceNotFoundException("Project not found: " + projectId);
        }

        List<Memorial> memorials = memorialRepository.findByProjectIdOrderByCreatedAtAsc(projectId);
        List<UUID> memorialIds = memorials.stream().map(Memorial::getId).toList();
        List<MemoryFact> facts = memorialIds.isEmpty()
                ? List.of()
                : memoryFactRepository.findByMemorialIdIn(memorialIds);

        BookEditingResult editingResult = aiClient.editBook(project.getTitle(), memorials, facts);
        BookDraft draft = bookDraftRepository.save(new BookDraft(
                request.userId(),
                projectId,
                editingResult.title(),
                editingResult.content(),
                editingResult.qualityWarning()
        ));

        List<BookEvidenceMap> evidenceMaps = memorials.stream()
                .map(memorial -> new BookEvidenceMap(draft.getId(), memorial.getId(), null))
                .toList();
        evidenceMapRepository.saveAll(evidenceMaps);

        return BookDraftResponse.from(draft);
    }
}
