package com.caed.student_grades_app.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AvaliacaoParams(@NotBlank String nome, @NotNull Integer peso, @NotNull Long disciplinaId) {
}
