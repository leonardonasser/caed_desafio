package com.caed.student_grades_app.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "avaliacao")
@Getter
@Setter
public class Avaliacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Min(1)
    @Max(5)
    @Column(nullable = false)
    private Integer peso;

    @ManyToOne(optional = false)
    @JoinColumn(name = "disciplina_id")
    private Disciplina disciplina;

    public Avaliacao() {
    }

    public Avaliacao(String nome, Integer peso, Disciplina disciplina) {
        this.nome = nome;
        this.peso = peso;
        this.disciplina = disciplina;
    }

    public void update(String nome, Integer peso, Disciplina disciplina) {
        this.nome = nome;
        this.peso = peso;
        this.disciplina = disciplina;
    }
}
