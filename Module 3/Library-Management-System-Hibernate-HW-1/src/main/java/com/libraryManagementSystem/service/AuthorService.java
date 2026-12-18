package com.libraryManagementSystem.service;

import com.libraryManagementSystem.dto.request.AuthorRequestDTO;
import com.libraryManagementSystem.dto.response.AuthorResponseDTO;

import java.util.List;
import java.util.Map;

public interface AuthorService {
    AuthorResponseDTO createAuthor(AuthorRequestDTO authorRequestDTO);
    List<AuthorResponseDTO> getAllAuthors();
    AuthorResponseDTO getAuthorById(Long id);
    AuthorResponseDTO updateAuthor(AuthorRequestDTO authorRequestDTO, Long id);
    AuthorResponseDTO patchAuthor(Map<String, Object> updates, Long id);
    void deleteAuthor(Long id);
    List<AuthorResponseDTO> searchAuthorsByName(String name);
}
