package com.caed.student_grades_app.controller;

import com.caed.student_grades_app.dto.request.NotaParams;
import com.caed.student_grades_app.dto.response.NotaDTO;
import com.caed.student_grades_app.service.NotaService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api/notas")
public class NotaController {

    @Autowired
    NotaService notaService;

    @GetMapping("/lote/buscar")
    public List<NotaDTO> buscarNotas(
            @RequestParam List<Long> alunosIds,
            @RequestParam List<Long> avaliacoesIds) {
        return notaService.buscarNotas(alunosIds, avaliacoesIds);
    }

    @PostMapping("/lote/salvar")
    public ResponseEntity<Void> salvarEmLote(
            @RequestBody @Valid List<NotaParams> notas
    ) {
        notaService.salvarEmLote(notas);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Object> delete(@PathVariable(value = "id") Long id) {
        notaService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body("Nota deletado com succeso.");
    }

}
