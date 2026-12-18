package com.libraryManagementSystem.controller;

import com.libraryManagementSystem.dto.request.BookRequestDTO;
import com.libraryManagementSystem.dto.response.BookResponseDTO;
import com.libraryManagementSystem.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/api/v1/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @PostMapping
    public ResponseEntity<BookResponseDTO> createBook(@Valid @RequestBody BookResponseDTO bookResponseDTO) {
        return new ResponseEntity<>(bookService.createBook(bookResponseDTO), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<BookResponseDTO>> getAllBooks(
            @PageableDefault(size = 10, sort = "title")Pageable pageable
            ) {
        return ResponseEntity.ok(bookService.getAllBooks(pageable));
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<BookResponseDTO> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<BookResponseDTO> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookRequestDTO bookRequestDTO
            ) {
        return ResponseEntity.ok(bookService.updateBook(id, bookRequestDTO));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<BookResponseDTO> patchBook(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates
            ) {
        return ResponseEntity.ok(bookService.patchBook(id, updates));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/title")
    public ResponseEntity<List<BookResponseDTO>> searchBookByTitle(@RequestParam String title) {
        return ResponseEntity.ok(bookService.searchBooksByTitle(title));
    }

    @GetMapping("/search/published-after")
    public ResponseEntity<List<BookResponseDTO>> findBooksPublishedAfter(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return ResponseEntity.ok(bookService.findBookPublishedAfter(date));
    }

    @GetMapping("/author/{authorId}")
    public ResponseEntity<List<BookResponseDTO>> findBookByAuthorId(@PathVariable(name = "authorId") Long id) {
        return ResponseEntity.ok(bookService.findBookByAuthorId(id));
    }
}
