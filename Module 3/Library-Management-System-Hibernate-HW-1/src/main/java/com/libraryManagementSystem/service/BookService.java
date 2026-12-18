package com.libraryManagementSystem.service;

import com.libraryManagementSystem.dto.request.BookRequestDTO;
import com.libraryManagementSystem.dto.response.BookResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface BookService {
    BookResponseDTO createBook(BookResponseDTO bookResponseDTO);
    Page<BookResponseDTO> getAllBooks(Pageable pageable);
    BookResponseDTO getBookById(Long id);
    BookResponseDTO updateBook(Long id, BookRequestDTO bookRequestDTO);
    BookResponseDTO patchBook(Long id, Map<String, Object> updates);
    void deleteBook(Long id);
    List<BookResponseDTO> searchBooksByTitle(String title);
    List<BookResponseDTO> findBookPublishedAfter(LocalDate date);
    List<BookResponseDTO> findBookByAuthorId(Long authorId);
}
