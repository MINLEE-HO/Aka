package com.aka.memorygraph;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemoryFactRepository extends JpaRepository<MemoryFact, UUID> {

    List<MemoryFact> findByMemorialIdIn(List<UUID> memorialIds);
}
