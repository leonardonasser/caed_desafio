package com.caed.student_grades_app.service;

import com.caed.student_grades_app.dto.request.AvaliacaoParams;
import com.caed.student_grades_app.dto.response.AvaliacaoDTO;
import com.caed.student_grades_app.entity.Avaliacao;
import com.caed.student_grades_app.entity.Disciplina;
import com.caed.student_grades_app.repositories.AvaliacaoRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AvaliacaoService {

    @Autowired
    private AvaliacaoRepository avaliacaoRepository;

    @Autowired
    private DisciplinaService disciplinaService;

    public Avaliacao findByIdOrThrow(Long id) {
        return avaliacaoRepository.findById(id).orElseThrow(() -> new RuntimeException("Avaliação não encontrada!"));
    }

    public List<AvaliacaoDTO> listByDisciplina(Long disciplinaId) {
        List<Avaliacao> avaliacoes = avaliacaoRepository.findByDisciplinaId(disciplinaId);
        return AvaliacaoDTO.ofEntities(avaliacoes);
    }


    public Avaliacao create(AvaliacaoParams params) {

        Disciplina disciplina = disciplinaService.findByIdOrThrow(params.disciplinaId());

        Avaliacao avaliacao = new Avaliacao(params.nome(), params.peso(), disciplina);

        return avaliacaoRepository.save(avaliacao);
    }

    public Avaliacao update(Long id, AvaliacaoParams params) {

        Disciplina disciplina = disciplinaService.findByIdOrThrow(params.disciplinaId());

        Avaliacao avaliacao = findByIdOrThrow(id);
        avaliacao.update(params.nome(), params.peso(), disciplina);

        return avaliacaoRepository.save(avaliacao);
    }

    public void delete(Long id) {
        Avaliacao avaliacao = findByIdOrThrow(id);

        avaliacaoRepository.delete(avaliacao);
    }

}
