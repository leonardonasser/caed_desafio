package com.caed.student_grades_app.service;

import com.caed.student_grades_app.dto.request.NotaParams;
import com.caed.student_grades_app.dto.response.NotaDTO;
import com.caed.student_grades_app.entity.Aluno;
import com.caed.student_grades_app.entity.Avaliacao;
import com.caed.student_grades_app.entity.Nota;
import com.caed.student_grades_app.repositories.NotaRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotaService {

    @Autowired
    private NotaRepository notaRepository;

    @Autowired
    private AlunoService alunoService;

    @Autowired
    private AvaliacaoService avaliacaoService;

    public Nota findByIdOrThrow(Long id) {
        return notaRepository.findById(id).orElseThrow(() -> new RuntimeException("Avaliação não encontrada!"));
    }

    public List<NotaDTO> buscarNotas(
            List<Long> alunosIds,
            List<Long> avaliacoesIds) {
        List<Nota> notas = notaRepository.buscarNotas(alunosIds, avaliacoesIds);
        return NotaDTO.ofEntities(notas);
    }

    @Transactional
    public void salvarEmLote(List<NotaParams> notaParams) {

        for (NotaParams notaParam : notaParams) {

            Nota nota = notaRepository
                    .findByAlunoIdAndAvaliacaoId(
                            notaParam.alunoId(),
                            notaParam.avaliacaoId()
                    )
                    .orElseGet(() -> criarNovaNota(notaParam));

            nota.setValor(notaParam.valor());

            notaRepository.save(nota);
        }
    }

    private Nota criarNovaNota(NotaParams request) {

        Aluno aluno = alunoService.findByIdOrThrow(request.alunoId());
        Avaliacao avaliacao = avaliacaoService.findByIdOrThrow(request.avaliacaoId());

        Nota nota = new Nota();
        nota.setAluno(aluno);
        nota.setAvaliacao(avaliacao);

        return nota;
    }

    public void delete(Long id) {
        Nota nota = findByIdOrThrow(id);

        notaRepository.delete(nota);
    }
}
