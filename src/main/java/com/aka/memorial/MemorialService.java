package com.aka.memorial;

import com.aka.common.ResourceNotFoundException;
import com.aka.job.AIJob;
import com.aka.job.AIJobRepository;
import com.aka.job.JobTargetType;
import com.aka.job.JobType;
import com.aka.project.BookProject;
import com.aka.project.BookProjectRepository;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MemorialService {

    private final BookProjectRepository projectRepository;
    private final MemorialRepository memorialRepository;
    private final AIJobRepository aiJobRepository;

    @Transactional
    public MemorialResponse create(UUID projectId, CreateMemorialRequest request) {
        BookProject project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found: " + projectId));
        if (!project.getUserId().equals(request.userId())) {
            throw new ResourceNotFoundException("Project not found: " + projectId);
        }
        Memorial memorial = new Memorial(
                request.userId(),
                project.getId(),
                request.originalText(),
                request.eventDate(),
                request.datePrecision()
        );
        Memorial savedMemorial = memorialRepository.save(memorial);
        AIJob job = aiJobRepository.save(new AIJob(
                request.userId(),
                JobTargetType.MEMORIAL,
                savedMemorial.getId(),
                JobType.FACT_EXTRACTION
        ));
        return MemorialResponse.from(savedMemorial, job.getId());
    }

    @Transactional(readOnly = true)
    public List<Memorial> listByProject(UUID projectId) {
        return memorialRepository.findByProjectIdOrderByCreatedAtAsc(projectId);
    }
}
