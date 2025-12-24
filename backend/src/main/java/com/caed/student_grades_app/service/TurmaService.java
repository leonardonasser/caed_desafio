package com.caed.student_grades_app.service;

import com.caed.student_grades_app.dto.request.TurmaParams;
import com.caed.student_grades_app.entity.Turma;
import com.caed.student_grades_app.repositories.TurmaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TurmaService {

    @Autowired
    private TurmaRepository turmaRepository;

    public Turma findByIdOrThrow(Long id) {
        return turmaRepository.findById(id).orElseThrow(() -> new RuntimeException("Turma não encontrada!"));
    }

    public List<Turma> list() {
        return turmaRepository.findAll();
    }

    public Turma create(TurmaParams params) {

        Turma turma = new Turma(params.nome());

        return turmaRepository.save(turma);
    }

    public Turma update(Long id, TurmaParams params) {

        Turma turma = findByIdOrThrow(id);
        turma.update(params.nome());

        return turmaRepository.save(turma);
    }

    public void delete(Long id) {
        Turma turma = findByIdOrThrow(id);

        turmaRepository.delete(turma);
    }
}
