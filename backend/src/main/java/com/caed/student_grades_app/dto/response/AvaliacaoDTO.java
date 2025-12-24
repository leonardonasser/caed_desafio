package com.caed.student_grades_app.dto.response;

import com.caed.student_grades_app.entity.Avaliacao;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Getter;

@Getter
public class AvaliacaoDTO {

    private final Long id;
    private final String nome;

    private final Integer peso;

    private final DisciplinaDTO disciplina;

    private AvaliacaoDTO(Avaliacao avaliacao) {
        this.id = avaliacao.getId();
        this.nome = avaliacao.getNome();
        this.peso = avaliacao.getPeso();
        this.disciplina = DisciplinaDTO.ofEntity(avaliacao.getDisciplina());
    }

    public static AvaliacaoDTO ofEntity(Avaliacao avaliacao) {
        return new AvaliacaoDTO(avaliacao);
    }

    public static List<AvaliacaoDTO> ofEntities(List<Avaliacao> avaliacoes) {
        return avaliacoes.stream().map(AvaliacaoDTO::new).collect(Collectors.toList());
    }

}