package com.aka.memorial;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemorialRepository extends JpaRepository<Memorial, UUID> {

    List<Memorial> findByProjectIdOrderByCreatedAtAsc(UUID projectId);
}
