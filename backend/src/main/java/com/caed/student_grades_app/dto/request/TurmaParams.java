package com.caed.student_grades_app.dto.request;

import jakarta.validation.constraints.NotBlank;

public record TurmaParams(@NotBlank String nome) {
}
