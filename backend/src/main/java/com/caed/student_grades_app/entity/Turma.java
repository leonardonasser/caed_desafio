package com.caed.student_grades_app.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "turma")
@Getter
@Setter
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    public Turma() {
    }

    public Turma(String nome) {
        this.nome = nome;
    }

    public void update(String nome) {
        this.nome = nome;
    }
}
