package com.aka.ai;

public record BookEditingResult(
        String title,
        String content,
        String qualityWarning
) {
}
