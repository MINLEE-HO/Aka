package com.aka.book;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/projects/{projectId}/book-drafts")
@RequiredArgsConstructor
public class BookDraftController {

    private final BookDraftService bookDraftService;

    @PostMapping
    public ResponseEntity<BookDraftResponse> create(
            @PathVariable UUID projectId,
            @Valid @RequestBody CreateBookDraftRequest request
    ) {
        BookDraftResponse response = bookDraftService.create(projectId, request);
        return ResponseEntity.created(URI.create("/api/book-drafts/" + response.id())).body(response);
    }
}
