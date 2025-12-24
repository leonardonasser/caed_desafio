package com.caed.student_grades_app.controller;

import com.caed.student_grades_app.dto.request.AlunoParams;
import com.caed.student_grades_app.dto.response.AlunoDTO;
import com.caed.student_grades_app.entity.Aluno;
import com.caed.student_grades_app.service.AlunoService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api/alunos")
public class AlunoController {

    @Autowired
    AlunoService alunoService;

    @GetMapping("/turma/{idTurma}")
    public ResponseEntity<List<AlunoDTO>> listByTurma(
            @PathVariable(value = "idTurma") Long turmaId
    ) {
        List<AlunoDTO> alunos = alunoService.listByTurma(turmaId);
        return ResponseEntity.ok(alunos);
    }

    @PostMapping
    public ResponseEntity<AlunoDTO> create(@RequestBody @Valid AlunoParams params) {
        Aluno aluno = alunoService.create(params);
        return ResponseEntity.status(HttpStatus.CREATED).body(AlunoDTO.ofEntity(aluno));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlunoDTO> update(@PathVariable(value = "id") Long id,
                                           @RequestBody @Valid AlunoParams params) {
        Aluno aluno = alunoService.update(id, params);
        return ResponseEntity.status(HttpStatus.OK).body(AlunoDTO.ofEntity(aluno));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Object> delete(@PathVariable(value = "id") Long id) {
        alunoService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body("Aluno deletado com succeso.");
    }

}
