package com.hibernateHW.dto;

import java.util.List;

public record StudentDTO(Long id, String name, AdmissionRecordDTO admissionRecord, List<String> professors, List<String> subjects) {
}
