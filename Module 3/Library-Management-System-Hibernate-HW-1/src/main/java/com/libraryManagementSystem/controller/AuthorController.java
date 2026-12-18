package com.libraryManagementSystem.controller;

import com.libraryManagementSystem.dto.request.AuthorRequestDTO;
import com.libraryManagementSystem.dto.response.AuthorResponseDTO;
import com.libraryManagementSystem.service.AuthorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/authors")
@RequiredArgsConstructor
public class AuthorController {
    private final AuthorService authorService;

    @PostMapping
    public ResponseEntity<AuthorResponseDTO> createAuthor(@Valid @RequestBody AuthorRequestDTO authorRequestDTO) {
        return new ResponseEntity<>(authorService.createAuthor(authorRequestDTO), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<AuthorResponseDTO>> getAllAuthor() {
        return ResponseEntity.ok(authorService.getAllAuthors());
    }

    @GetMapping(path = "/{authorId}")
    public ResponseEntity<AuthorResponseDTO> getAuthorById(@PathVariable(name = "authorId") Long id) {
        return ResponseEntity.ok(authorService.getAuthorById(id));
    }

    @PutMapping(path = "/{authorId}")
    public ResponseEntity<AuthorResponseDTO> updateAuthorById(@PathVariable(name = "authorId") Long id, @Valid @RequestBody AuthorRequestDTO authorRequestDTO) {
        return ResponseEntity.ok(authorService.updateAuthor(authorRequestDTO, id));
    }

    @PatchMapping(path = "/{authorId}")
    public ResponseEntity<AuthorResponseDTO> patchAuthorById(
            @PathVariable(name = "authorId") Long id,
            @RequestBody Map<String, Object> updates
            ) {
        return ResponseEntity.ok(authorService.patchAuthor(updates, id));
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Long id) {
        authorService.deleteAuthor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(path = "/search")
    public ResponseEntity<List<AuthorResponseDTO>> searchAuthorByName(@RequestParam String name) {
        return ResponseEntity.ok(authorService.searchAuthorsByName(name));
    }
}
