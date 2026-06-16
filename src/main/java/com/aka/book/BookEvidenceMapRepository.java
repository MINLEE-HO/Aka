package com.aka.book;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookEvidenceMapRepository extends JpaRepository<BookEvidenceMap, UUID> {
}
