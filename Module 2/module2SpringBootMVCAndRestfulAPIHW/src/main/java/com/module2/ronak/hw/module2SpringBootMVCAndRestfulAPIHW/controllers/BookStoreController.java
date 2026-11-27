package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.controllers;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto.BookStoreDTO;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.services.BookStoreService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/bookstore")
public class BookStoreController {

    private final BookStoreService bookStoreService;

    public BookStoreController(BookStoreService bookStoreService) {
        this.bookStoreService = bookStoreService;
    }

    @GetMapping(path = "/{bookStoreId}")
    public ResponseEntity<BookStoreDTO> getBookById(@PathVariable(name = "bookStoreId") Long id) {
        return ResponseEntity.ok(bookStoreService.getBookById(id));
    }

    @GetMapping
    public ResponseEntity<List<BookStoreDTO>> getAllBook() {
        return ResponseEntity.ok(bookStoreService.getAllBook());
    }

    @PostMapping
    public ResponseEntity<BookStoreDTO> createNewBook(@RequestBody @Valid BookStoreDTO inputBook) {
        return ResponseEntity.ok(bookStoreService.createNewBook(inputBook));
    }

    @DeleteMapping(path = "/{bookStoreId}")
    public ResponseEntity<Void> deleteBookById(@PathVariable(name = "bookStoreId") Long id) {
        bookStoreService.deleteBookById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(path = "/{bookStoreId}")
    public ResponseEntity<BookStoreDTO> updateExistingBook(@RequestBody @Valid BookStoreDTO input, @PathVariable(name = "bookStoreId") Long id) {
        return ResponseEntity.ok(bookStoreService.updateBookById(id, input));
    }

    @PatchMapping(path = "/{bookStoreId}")
    public ResponseEntity<BookStoreDTO> partialUpdateBook(@RequestBody Map<String, Object> updates, @PathVariable(name = "bookStoreId") Long id) {
        return ResponseEntity.ok(bookStoreService.partialUpdateBook(id, updates));
    }
}
