package com.aka.book;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookDraftRepository extends JpaRepository<BookDraft, UUID> {

    List<BookDraft> findByProjectIdOrderByCreatedAtDesc(UUID projectId);
}
