package com.hibernateHW.dto;

import java.util.List;

public record ProfessorDTO(Long id, String title, List<String> subjectTitles) {
}
