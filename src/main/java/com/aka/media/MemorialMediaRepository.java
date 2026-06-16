package com.aka.media;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemorialMediaRepository extends JpaRepository<MemorialMedia, UUID> {
}
