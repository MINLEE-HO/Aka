package com.aka.project;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookProjectRepository extends JpaRepository<BookProject, UUID> {

    List<BookProject> findByUserIdOrderByCreatedAtDesc(UUID userId);
}
