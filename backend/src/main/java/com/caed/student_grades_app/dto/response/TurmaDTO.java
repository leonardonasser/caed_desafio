package com.caed.student_grades_app.dto.response;

import com.caed.student_grades_app.entity.Turma;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Getter;

@Getter
public class TurmaDTO {

    private final Long id;
    private final String nome;

    private TurmaDTO(Turma turma) {
        this.id = turma.getId();
        this.nome = turma.getNome();
    }

    public static TurmaDTO ofEntity(Turma turma) {
        return new TurmaDTO(turma);
    }

    public static List<TurmaDTO> ofEntities(List<Turma> turmas) {
        return turmas.stream().map(TurmaDTO::new).collect(Collectors.toList());
    }

}