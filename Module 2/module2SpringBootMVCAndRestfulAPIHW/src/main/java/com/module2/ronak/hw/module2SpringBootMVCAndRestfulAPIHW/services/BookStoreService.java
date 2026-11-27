package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.services;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto.BookStoreDTO;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.entities.BookStoreEntity;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.exceptions.ResourceNotFoundException;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.repositories.BookStoreRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class BookStoreService {
    private final BookStoreRepository bookStoreRepository;
    private final ModelMapper modelMapper;

    public BookStoreService(BookStoreRepository bookStoreRepository, ModelMapper modelMapper) {
        this.bookStoreRepository = bookStoreRepository;
        this.modelMapper = modelMapper;
    }

    public BookStoreDTO getBookById(Long id) {
        return bookStoreRepository.findById(id)
                .map(bookStoreEntity -> modelMapper.map(bookStoreEntity, BookStoreDTO.class))
                .orElseThrow(() -> new ResourceNotFoundException("Book not found."));
    }

    public List<BookStoreDTO> getAllBook() {
        return bookStoreRepository.findAll()
                .stream()
                .map(bookStoreEntity -> modelMapper.map(bookStoreEntity, BookStoreDTO.class))
                .collect(Collectors.toList());
    }

    public BookStoreDTO createNewBook(BookStoreDTO inputNewBook) {
        BookStoreEntity toSaveBook = modelMapper.map(inputNewBook, BookStoreEntity.class);
        toSaveBook.setId(null);
        BookStoreEntity savedBook = bookStoreRepository.save(toSaveBook);
        return modelMapper.map(savedBook, BookStoreDTO.class);
    }

    public void deleteBookById(Long id) {
        boolean exists = bookStoreRepository.existsById(id);
        if (!exists) throw new ResourceNotFoundException("Book not found.");
        bookStoreRepository.deleteById(id);
    }

    public BookStoreDTO updateBookById(Long id, BookStoreDTO inputBook) {
        BookStoreEntity existingBookStore = bookStoreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found."));

        inputBook.setId(id);
        modelMapper.map(inputBook, existingBookStore);

        BookStoreEntity savedBook = bookStoreRepository.save(existingBookStore);
        return modelMapper.map(savedBook, BookStoreDTO.class);
    }

    public BookStoreDTO partialUpdateBook(Long id, Map<String, Object> update) {
        BookStoreEntity existingBook = bookStoreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found."));

        update.forEach((field, val) -> {
            switch (field) {
                case "bookName" -> existingBook.setBookName((String) val);
                default -> {}
            }
        });

        BookStoreEntity savedBook = bookStoreRepository.save(existingBook);
        return modelMapper.map(savedBook, BookStoreDTO.class);
    }
}
