package com.caed.student_grades_app.repositories;

import com.caed.student_grades_app.entity.Avaliacao;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AvaliacaoRepository extends JpaRepository<Avaliacao, Long> {

    List<Avaliacao> findByDisciplinaId(Long disciplinaId);

}
