package com.caed.student_grades_app.config;

import com.caed.student_grades_app.entity.Aluno;
import com.caed.student_grades_app.entity.Avaliacao;
import com.caed.student_grades_app.entity.Disciplina;
import com.caed.student_grades_app.entity.Turma;
import com.caed.student_grades_app.repositories.AlunoRepository;
import com.caed.student_grades_app.repositories.AvaliacaoRepository;
import com.caed.student_grades_app.repositories.DisciplinaRepository;
import com.caed.student_grades_app.repositories.TurmaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeedConfig implements CommandLineRunner {

    private final TurmaRepository turmaRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final AlunoRepository alunoRepository;
    private final AvaliacaoRepository avaliacaoRepository;

    public DataSeedConfig(
            TurmaRepository turmaRepository,
            DisciplinaRepository disciplinaRepository,
            AlunoRepository alunoRepository,
            AvaliacaoRepository avaliacaoRepository) {
        this.turmaRepository = turmaRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.alunoRepository = alunoRepository;
        this.avaliacaoRepository = avaliacaoRepository;
    }

    @Override
    public void run(String... args) {

        if (turmaRepository.count() > 0) {
            return;
        }

        // ===== TURMAS =====
        Turma turma1 = turmaRepository.save(new Turma("1º Ano A"));
        Turma turma2 = turmaRepository.save(new Turma("2º Ano B"));

        // ===== DISCIPLINAS =====
        Disciplina matematica = disciplinaRepository.save(new Disciplina("Matemática"));
        Disciplina portugues = disciplinaRepository.save(new Disciplina("Português"));

        // ===== ALUNOS =====
        alunoRepository.save(new Aluno("João", turma1));
        alunoRepository.save(new Aluno("Maria", turma1));
        alunoRepository.save(new Aluno("Carlos", turma2));
        alunoRepository.save(new Aluno("Ana", turma2));

        // ===== AVALIAÇÕES =====
        avaliacaoRepository.save(new Avaliacao("Prova", 5, matematica));
        avaliacaoRepository.save(new Avaliacao("Trabalho", 2, matematica));
        avaliacaoRepository.save(new Avaliacao("Atividade", 1, matematica));

        avaliacaoRepository.save(new Avaliacao("Prova", 5, portugues));
        avaliacaoRepository.save(new Avaliacao("Redação", 3, portugues));
    }
}