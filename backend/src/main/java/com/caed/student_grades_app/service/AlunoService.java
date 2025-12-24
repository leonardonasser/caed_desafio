package com.caed.student_grades_app.service;

import com.caed.student_grades_app.dto.request.AlunoParams;
import com.caed.student_grades_app.dto.response.AlunoDTO;
import com.caed.student_grades_app.entity.Aluno;
import com.caed.student_grades_app.entity.Turma;
import com.caed.student_grades_app.repositories.AlunoRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private TurmaService turmaService;

    public Aluno findByIdOrThrow(Long id) {
        return alunoRepository.findById(id).orElseThrow(() -> new RuntimeException("Aluno não encontrada!"));
    }

    public List<AlunoDTO> listByTurma(Long turmaId) {
        List<Aluno> alunos = alunoRepository.findByTurmaId(turmaId);
        return AlunoDTO.ofEntities(alunos);
    }

    public Aluno create(AlunoParams params) {

        Turma turma = turmaService.findByIdOrThrow(params.turmaId());

        Aluno aluno = new Aluno(params.nome(), turma);

        return alunoRepository.save(aluno);
    }

    public Aluno update(Long id, AlunoParams params) {

        Turma turma = turmaService.findByIdOrThrow(params.turmaId());

        Aluno aluno = findByIdOrThrow(id);
        aluno.update(params.nome(), turma);

        return alunoRepository.save(aluno);
    }

    public void delete(Long id) {
        Aluno aluno = findByIdOrThrow(id);

        alunoRepository.delete(aluno);
    }

}
