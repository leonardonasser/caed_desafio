package com.caed.student_grades_app.dto.response;

import com.caed.student_grades_app.entity.Disciplina;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Getter;

@Getter
public class DisciplinaDTO {

    private final Long id;
    private final String nome;

    private DisciplinaDTO(Disciplina disciplina) {
        this.id = disciplina.getId();
        this.nome = disciplina.getNome();
    }

    public static DisciplinaDTO ofEntity(Disciplina disciplina) {
        return new DisciplinaDTO(disciplina);
    }

    public static List<DisciplinaDTO> ofEntities(List<Disciplina> disciplinas) {
        return disciplinas.stream().map(DisciplinaDTO::new).collect(Collectors.toList());
    }

}