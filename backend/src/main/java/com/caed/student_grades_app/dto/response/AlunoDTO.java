package com.caed.student_grades_app.dto.response;

import com.caed.student_grades_app.entity.Aluno;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Getter;

@Getter
public class AlunoDTO {

    private final Long id;
    private final String nome;
    private final TurmaDTO turma;

    private AlunoDTO(Aluno aluno) {
        this.id = aluno.getId();
        this.nome = aluno.getNome();
        this.turma = TurmaDTO.ofEntity(aluno.getTurma());
    }

    public static AlunoDTO ofEntity(Aluno aluno) {
        return new AlunoDTO(aluno);
    }

    public static List<AlunoDTO> ofEntities(List<Aluno> alunos) {
        return alunos.stream().map(AlunoDTO::new).collect(Collectors.toList());
    }

}