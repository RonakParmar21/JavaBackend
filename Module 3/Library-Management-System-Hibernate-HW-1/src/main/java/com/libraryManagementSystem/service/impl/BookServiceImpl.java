package com.libraryManagementSystem.service.impl;

import com.libraryManagementSystem.dto.request.BookRequestDTO;
import com.libraryManagementSystem.dto.response.BookResponseDTO;
import com.libraryManagementSystem.entity.AuthorEntity;
import com.libraryManagementSystem.entity.BookEntity;
import com.libraryManagementSystem.entity.CategoryEntity;
import com.libraryManagementSystem.exception.ConflictException;
import com.libraryManagementSystem.exception.ResourceNotFoundException;
import com.libraryManagementSystem.repository.AuthorRepository;
import com.libraryManagementSystem.repository.BookRepository;
import com.libraryManagementSystem.repository.CategoryRepository;
import com.libraryManagementSystem.service.BookService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;
    private final AuthorRepository authorRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public BookResponseDTO createBook(BookResponseDTO bookResponseDTO) {

        if (bookRepository.existsByIsbn(bookResponseDTO.getIsbn().replace("-", "").trim())) {
            throw new ConflictException("Book already exists with isbn: " + bookResponseDTO.getIsbn());
        }

        AuthorEntity authorEntity = authorRepository.findById(bookResponseDTO.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with author id: " + bookResponseDTO.getAuthorName()));

        CategoryEntity categoryEntity = categoryRepository.findById(bookResponseDTO.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Book category not found with category id: " + bookResponseDTO.getCategoryId()));

        BookEntity toSaveBook = modelMapper.map(bookResponseDTO, BookEntity.class);
        toSaveBook.setId(null);
        toSaveBook.setIsbn(bookResponseDTO.getIsbn().replace("-", "").trim());
        toSaveBook.setAuthor(authorEntity);
        toSaveBook.setCategory(categoryEntity);

        return modelMapper.map(bookRepository.save(toSaveBook), BookResponseDTO.class);
    }

    @Override
    public Page<BookResponseDTO> getAllBooks(Pageable pageable) {
        return bookRepository.findAllWithDetails(pageable)
                .map(bookEntity -> modelMapper.map(bookEntity, BookResponseDTO.class));
    }

    @Override
    public BookResponseDTO getBookById(Long id) {
        BookEntity existingBook = bookRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        return modelMapper.map(bookRepository, BookResponseDTO.class);
    }

    @Override
    @Transactional
    public BookResponseDTO updateBook(Long id, BookRequestDTO bookRequestDTO) {
        BookEntity existingBook = bookRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));

        String cleanIsbn = bookRequestDTO.getIsbn().replace("-", "").trim();
        if (!existingBook.getIsbn().equals(cleanIsbn)
                && bookRepository.existsByIsbn(cleanIsbn)) {
            throw new ConflictException("ISBN already assigned to another book ISBN: " + cleanIsbn);
        }

        AuthorEntity authorEntity = authorRepository.findById(bookRequestDTO.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));

        CategoryEntity categoryEntity = categoryRepository.findById(bookRequestDTO.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));

        modelMapper.map(bookRequestDTO, existingBook);
        existingBook.setId(id);
        existingBook.setIsbn(cleanIsbn);
        existingBook.setAuthor(authorEntity);
        existingBook.setCategory(categoryEntity);

        return modelMapper.map(bookRepository.save(existingBook), BookResponseDTO.class);
    }

    @Override
    public BookResponseDTO patchBook(Long id, Map<String, Object> updates) {
        BookEntity existingBook = bookRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));

        updates.forEach((field, value) -> {
            switch (field) {
                case "title" -> existingBook.setTitle((String) value);
                case "publisher" -> existingBook.setPublisher((String) value);
                case "publishDate" -> existingBook.setPublishDate(LocalDate.parse(value.toString()));
                case "edition" -> existingBook.setEdition((String) value);
                case "language" -> existingBook.setLanguage((String) value);
                case "price" -> existingBook.setPrice(new BigDecimal(value.toString()));
                case "totalCopies" -> existingBook.setTotalCopies(((Number) value).intValue());
                case "availableCopies" -> existingBook.setAvailableCopies(((Number) value).intValue());
                default -> throw new IllegalArgumentException("Field " + field + " cannot be patched on book.");
            }
        });

        if (existingBook.getAvailableCopies() > existingBook.getTotalCopies())
            throw new IllegalArgumentException("Available copies cannot exceed total copies.");
        return modelMapper.map(bookRepository.save(existingBook), BookResponseDTO.class);
    }

    @Override
    @Transactional
    public void deleteBook(Long id) {
        BookEntity existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));

        bookRepository.delete(existingBook);
    }

    @Override
    public List<BookResponseDTO> searchBooksByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(bookEntity -> modelMapper.map(bookEntity, BookResponseDTO.class))
                .toList();
    }

    @Override
    public List<BookResponseDTO> findBookPublishedAfter(LocalDate date) {
        return bookRepository.findByPublishDateAfter(date)
                .stream()
                .map(bookEntity -> modelMapper.map(bookEntity, BookResponseDTO.class))
                .toList();
    }

    @Override
    public List<BookResponseDTO> findBookByAuthorId(Long authorId) {
        if (!authorRepository.existsById(authorId)) {
            throw new ResourceNotFoundException("Author not found with id: " + authorId);
        }

        return bookRepository.findAllByAuthorId(authorId)
                .stream()
                .map(bookEntity -> modelMapper.map(bookEntity, BookResponseDTO.class))
                .toList();
    }
}
