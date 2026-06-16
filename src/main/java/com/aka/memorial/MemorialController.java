package com.aka.memorial;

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
@RequestMapping("/api/projects/{projectId}/memorials")
@RequiredArgsConstructor
public class MemorialController {

    private final MemorialService memorialService;

    @PostMapping
    public ResponseEntity<MemorialResponse> create(
            @PathVariable UUID projectId,
            @Valid @RequestBody CreateMemorialRequest request
    ) {
        MemorialResponse response = memorialService.create(projectId, request);
        return ResponseEntity.created(URI.create("/api/memorials/" + response.id())).body(response);
    }
}
