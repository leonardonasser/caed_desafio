package com.caed.student_grades_app.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(
        name = "nota",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"aluno_id", "avaliacao_id"})
        }
)
@Getter
@Setter
public class Nota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @DecimalMin("0.0")
    @DecimalMax("10.0")
    @Column(nullable = false)
    private BigDecimal valor;

    @ManyToOne(optional = false)
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    @ManyToOne(optional = false)
    @JoinColumn(name = "avaliacao_id")
    private Avaliacao avaliacao;

    public Nota() {
    }

    public Nota(BigDecimal valor, Aluno aluno, Avaliacao avaliacao) {
        this.valor = valor;
        this.aluno = aluno;
        this.avaliacao = avaliacao;
    }

    public void update(BigDecimal valor, Aluno aluno, Avaliacao avaliacao) {
        this.valor = valor;
        this.aluno = aluno;
        this.avaliacao = avaliacao;
    }

}
