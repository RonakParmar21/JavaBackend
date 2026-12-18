package com.libraryManagementSystem.service.impl;

import com.libraryManagementSystem.dto.request.AuthorRequestDTO;
import com.libraryManagementSystem.dto.response.AuthorResponseDTO;
import com.libraryManagementSystem.entity.AuthorEntity;
import com.libraryManagementSystem.exception.ConflictException;
import com.libraryManagementSystem.exception.ResourceNotFoundException;
import com.libraryManagementSystem.repository.AuthorRepository;
import com.libraryManagementSystem.service.AuthorService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepository authorRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public AuthorResponseDTO createAuthor(AuthorRequestDTO authorRequestDTO) {
        if (authorRepository.existsByEmailIgnoreCase(authorRequestDTO.getEmail().trim())) {
            throw new ConflictException("Author already exists with email: " + authorRequestDTO.getEmail());
        }

        AuthorEntity toSaveAuthor = modelMapper.map(authorRequestDTO, AuthorEntity.class);
        toSaveAuthor.setId(null);
        toSaveAuthor.setEmail(authorRequestDTO.getEmail().trim().toLowerCase());

        AuthorEntity savedAuthor = authorRepository.save(toSaveAuthor);
        return modelMapper.map(savedAuthor, AuthorResponseDTO.class);
    }

    @Override
    public List<AuthorResponseDTO> getAllAuthors() {
        return authorRepository.findAll()
                .stream()
                .map(authorEntity -> modelMapper.map(authorEntity, AuthorResponseDTO.class))
                .toList();
    }

    @Override
    public AuthorResponseDTO getAuthorById(Long id) {
        AuthorEntity authorEntity = authorRepository.findByIdWithBooks(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
        return modelMapper.map(authorEntity, AuthorResponseDTO.class)   ;
    }

    @Override
    @Transactional
    public AuthorResponseDTO updateAuthor(AuthorRequestDTO authorRequestDTO, Long id) {
        AuthorEntity existingAuthor = authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));

        if (!existingAuthor.getEmail().equalsIgnoreCase(authorRequestDTO.getEmail().trim().toLowerCase()) &&
                authorRepository.existsByEmailIgnoreCase(authorRequestDTO.getEmail().trim().toLowerCase())) {
            throw new ConflictException("Email already in use by another author: " + authorRequestDTO.getEmail().trim().toLowerCase());
        }

        modelMapper.map(authorRequestDTO, existingAuthor);
        existingAuthor.setEmail(authorRequestDTO.getEmail().trim().toLowerCase());

        return modelMapper.map(authorRepository.save(existingAuthor), AuthorResponseDTO.class);
    }

    @Override
    @Transactional
    public AuthorResponseDTO patchAuthor(Map<String, Object> updates, Long id) {
        AuthorEntity existingAuthor = authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));

        updates.forEach((field, value) -> {
            switch (field) {
                case "name" -> existingAuthor.setName((String) value);
                case "email" -> {
                    String newEmail = ((String) value).trim().toLowerCase();
                    if (!existingAuthor.getEmail().equalsIgnoreCase(newEmail)
                            && authorRepository.existsByEmailIgnoreCase(newEmail)) {
                        throw new ConflictException("Email already in use: " + newEmail);
                    }

                    existingAuthor.setEmail(newEmail);
                }
                case "nationality" -> existingAuthor.setNationality((String) value);
                case "dateOfBirth" -> existingAuthor.setDateOfBirth(value != null ? LocalDate.parse(value.toString()) : null);
                case "biography" -> existingAuthor.setBiography((String) value);
                default -> throw new IllegalArgumentException("Field " + field + " cannot be patched on Author.");
            }
        });

        return modelMapper.map(authorRepository.save(existingAuthor), AuthorResponseDTO.class);
    }

    @Override
    @Transactional
    public void deleteAuthor(Long id) {
        AuthorEntity existingAuthor = authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
        authorRepository.delete(existingAuthor);
    }

    @Override
    public List<AuthorResponseDTO> searchAuthorsByName(String name) {
        return authorRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(authorEntity -> modelMapper.map(authorEntity, AuthorResponseDTO.class))
                .toList();
    }
}
