package com.caed.student_grades_app.controller;

import com.caed.student_grades_app.dto.request.AvaliacaoParams;
import com.caed.student_grades_app.dto.response.AvaliacaoDTO;
import com.caed.student_grades_app.entity.Avaliacao;
import com.caed.student_grades_app.service.AvaliacaoService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api/avaliacoes")
public class AvaliacaoController {

    @Autowired
    AvaliacaoService avaliacaoService;

    @GetMapping("/disciplina/{idDisciplina}")
    public ResponseEntity<List<AvaliacaoDTO>> listByDisciplina(@PathVariable(value = "idDisciplina") Long disciplinaId) {
        List<AvaliacaoDTO> avaliacoes = avaliacaoService.listByDisciplina(disciplinaId);
        return ResponseEntity.ok(avaliacoes);
    }

    @PostMapping
    public ResponseEntity<AvaliacaoDTO> create(@RequestBody @Valid AvaliacaoParams params) {
        Avaliacao avaliacao = avaliacaoService.create(params);
        return ResponseEntity.status(HttpStatus.CREATED).body(AvaliacaoDTO.ofEntity(avaliacao));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AvaliacaoDTO> update(@PathVariable(value = "id") Long id,
                                               @RequestBody @Valid AvaliacaoParams params) {
        Avaliacao avaliacao = avaliacaoService.update(id, params);
        return ResponseEntity.status(HttpStatus.OK).body(AvaliacaoDTO.ofEntity(avaliacao));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Object> delete(@PathVariable(value = "id") Long id) {
        avaliacaoService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body("Avaliação deletado com succeso.");
    }

}
