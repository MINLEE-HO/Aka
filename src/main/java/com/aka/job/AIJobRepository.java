package com.aka.job;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AIJobRepository extends JpaRepository<AIJob, UUID> {
}
