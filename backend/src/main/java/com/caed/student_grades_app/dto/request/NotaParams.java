package com.caed.student_grades_app.dto.request;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record NotaParams(@NotNull BigDecimal valor, @NotNull Long alunoId, @NotNull Long avaliacaoId) {
}
