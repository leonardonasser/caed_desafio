package com.caed.student_grades_app.dto.response;

import com.caed.student_grades_app.entity.Nota;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Getter;

@Getter
public class NotaDTO {

    private final Long id;
    private final BigDecimal valor;
    private final AlunoDTO aluno;
    private final AvaliacaoDTO avaliacao;

    private NotaDTO(Nota nota) {
        this.id = nota.getId();
        this.valor = nota.getValor();
        this.aluno = AlunoDTO.ofEntity(nota.getAluno());
        this.avaliacao = AvaliacaoDTO.ofEntity(nota.getAvaliacao());
    }

    public static NotaDTO ofEntity(Nota nota) {
        return new NotaDTO(nota);
    }

    public static List<NotaDTO> ofEntities(List<Nota> notas) {
        return notas.stream().map(NotaDTO::new).collect(Collectors.toList());
    }

}