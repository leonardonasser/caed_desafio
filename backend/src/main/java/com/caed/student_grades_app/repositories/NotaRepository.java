package com.caed.student_grades_app.repositories;

import com.caed.student_grades_app.entity.Nota;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface NotaRepository extends JpaRepository<Nota, Long> {

    Optional<Nota> findByAlunoIdAndAvaliacaoId(Long alunoId, Long avaliacaoId);

    @Query("""
                SELECT n
                FROM Nota n
                WHERE n.aluno.id IN :alunosIds
                  AND n.avaliacao.id IN :avaliacoesIds
            """)
    List<Nota> buscarNotas(
            @Param("alunosIds") List<Long> alunosIds,
            @Param("avaliacoesIds") List<Long> avaliacoesIds
    );

}
