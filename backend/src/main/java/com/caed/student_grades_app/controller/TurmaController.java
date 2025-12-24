package com.caed.student_grades_app.controller;

import com.caed.student_grades_app.dto.request.TurmaParams;
import com.caed.student_grades_app.dto.response.TurmaDTO;
import com.caed.student_grades_app.entity.Turma;
import com.caed.student_grades_app.service.TurmaService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api/turmas")
public class TurmaController {

    @Autowired
    TurmaService turmaService;

    @GetMapping
    public ResponseEntity<List<TurmaDTO>> list() {
        List<Turma> turmasList = turmaService.list();
        return ResponseEntity.status(HttpStatus.OK).body(TurmaDTO.ofEntities(turmasList));
    }

    @PostMapping
    public ResponseEntity<TurmaDTO> create(@RequestBody @Valid TurmaParams params) {
        Turma turma = turmaService.create(params);
        return ResponseEntity.status(HttpStatus.CREATED).body(TurmaDTO.ofEntity(turma));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TurmaDTO> update(@PathVariable(value = "id") Long id,
                                           @RequestBody @Valid TurmaParams params) {
        Turma turma = turmaService.update(id, params);
        return ResponseEntity.status(HttpStatus.OK).body(TurmaDTO.ofEntity(turma));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Object> delete(@PathVariable(value = "id") Long id) {
        turmaService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body("Turma deletado com succeso.");
    }

}
