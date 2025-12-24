package com.caed.student_grades_app.service;

import com.caed.student_grades_app.dto.request.DisciplinaParams;
import com.caed.student_grades_app.entity.Disciplina;
import com.caed.student_grades_app.repositories.DisciplinaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DisciplinaService {

    @Autowired
    private DisciplinaRepository disciplinaRepository;

    public Disciplina findByIdOrThrow(Long id) {
        return disciplinaRepository.findById(id).orElseThrow(() -> new RuntimeException("Disciplina não encontrada!"));
    }

    public List<Disciplina> list() {
        return disciplinaRepository.findAll();
    }

    public Disciplina create(DisciplinaParams params) {

        Disciplina disciplina = new Disciplina(params.nome());

        return disciplinaRepository.save(disciplina);
    }

    public Disciplina update(Long id, DisciplinaParams params) {

        Disciplina disciplina = findByIdOrThrow(id);
        disciplina.update(params.nome());

        return disciplinaRepository.save(disciplina);
    }

    public void delete(Long id) {
        Disciplina disciplina = findByIdOrThrow(id);

        disciplinaRepository.delete(disciplina);
    }

}
