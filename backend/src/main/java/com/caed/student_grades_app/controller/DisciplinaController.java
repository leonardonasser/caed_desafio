package com.caed.student_grades_app.controller;

import com.caed.student_grades_app.dto.request.DisciplinaParams;
import com.caed.student_grades_app.dto.response.DisciplinaDTO;
import com.caed.student_grades_app.entity.Disciplina;
import com.caed.student_grades_app.service.DisciplinaService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api/disciplinas")
public class DisciplinaController {

    @Autowired
    DisciplinaService disciplinaService;

    @GetMapping
    public ResponseEntity<List<DisciplinaDTO>> list() {
        List<Disciplina> disciplinasList = disciplinaService.list();
        return ResponseEntity.status(HttpStatus.OK).body(DisciplinaDTO.ofEntities(disciplinasList));
    }

    @PostMapping
    public ResponseEntity<DisciplinaDTO> create(@RequestBody @Valid DisciplinaParams params) {
        Disciplina disciplina = disciplinaService.create(params);
        return ResponseEntity.status(HttpStatus.CREATED).body(DisciplinaDTO.ofEntity(disciplina));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DisciplinaDTO> update(@PathVariable(value = "id") Long id,
                                                @RequestBody @Valid DisciplinaParams params) {
        Disciplina disciplina = disciplinaService.update(id, params);
        return ResponseEntity.status(HttpStatus.OK).body(DisciplinaDTO.ofEntity(disciplina));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Object> delete(@PathVariable(value = "id") Long id) {
        disciplinaService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body("Disciplina deletado com succeso.");
    }

}
