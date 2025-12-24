import { Component, OnInit } from '@angular/core';
import { Aluno, Avaliacao, dashboardService, Disciplina, Turma } from './dashboard.service';

@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent implements OnInit {

  turmasList: Turma[] = [];
  disciplinasList: Disciplina[] = [];
  avaliacoesList: Avaliacao[] = [];
  alunosList: Aluno[] = [];

  turmaSelecionadaId: number | null = null;
  disciplinaSelecionadaId: number | null = null;

  notas: { [alunoId: number]: { [avaliacaoId: number]: number | null } } = {};
  medias: { [alunoId: number]: number | null } = {};

  constructor(private dashboardService: dashboardService) { }

  ngOnInit() {
    this.listTurma();
    this.listDisciplina();
  }

  initNotas() {
    this.alunosList.forEach(aluno => {
      this.notas[aluno.id] = {};
      this.avaliacoesList.forEach(avaliacao => {
        this.notas[aluno.id][avaliacao.id] = null;
      });
    });
  }

  carregarNotas() {
    const alunosIds = this.alunosList.map(a => a.id);
    const avaliacoesIds = this.avaliacoesList.map(a => a.id);

    if (alunosIds.length === 0 || avaliacoesIds.length === 0) {
      return;
    }

    this.dashboardService.buscarNotas(alunosIds, avaliacoesIds)
      .then(notas => {
        notas.forEach(nota => {
          this.notas[nota.aluno.id][nota.avaliacao.id] = nota.valor;
        });

        alunosIds.forEach(alunoId => {
          this.calcularMedia(alunoId);
        });
      })
      .catch(error => {
        console.log(error)
        alert(error.message);
      });
  }

  onNotaInput(event: Event, alunoId: number, avaliacaoId: number) {
    const input = event.target as HTMLInputElement;
    let valor = Number(input.value);

    if (isNaN(valor)) {
      input.value = '';
      this.notas[alunoId][avaliacaoId] = null;
      this.calcularMedia(alunoId);
      return;
    }

    if (valor > 10) valor = 10;
    if (valor < 0) valor = 0;

    input.value = valor.toString();

    this.notas[alunoId][avaliacaoId] = valor;

    this.calcularMedia(alunoId);
  }

  calcularMedia(alunoId: number) {
    let soma = 0;
    let somaPesos = 0;

    this.avaliacoesList.forEach(avaliacao => {
      const nota = this.notas[alunoId][avaliacao.id];

      const valorNota =
        nota !== null && nota >= 0 && nota <= 10 ? nota : 0;

      soma += valorNota * avaliacao.peso;
      somaPesos += avaliacao.peso;
    });

    this.medias[alunoId] = somaPesos ? +(soma / somaPesos).toFixed(1) : null;
  }

  listTurma() {
    this.dashboardService.listTurma()
      .then(data => {
        this.turmasList = data;
      })
      .catch(error => {
        console.log(error)
        alert(error.message);
      });
  }

  listDisciplina() {
    this.dashboardService.listDisciplinas()
      .then(data => {
        this.disciplinasList = data;
      })
      .catch(error => {
        console.log(error)
        alert(error.message);
      });
  }

  onTurmaChange() {
    if (this.turmaSelecionadaId) {
      this.dashboardService.listAlunosByTurma(this.turmaSelecionadaId)
        .then(data => {
          this.alunosList = data;
          this.medias = {};

          this.initNotas();
          this.carregarNotas();
        })
        .catch(error => {
          console.log(error)
          alert(error.message);
        });
    }
  }

  onDisciplinaChange() {
    if (this.disciplinaSelecionadaId) {
      this.dashboardService.listAvaliacoesByDisciplina(this.disciplinaSelecionadaId)
        .then(data => {
          this.avaliacoesList = data;
          this.medias = {};

          this.initNotas();
          this.carregarNotas();
        })
        .catch(error => {
          console.log(error)
          alert(error.message);
        });
    }
  }

  salvarNotas() {

    if (this.alunosList.length === 0 || this.avaliacoesList.length === 0) {
      alert('Nenhum aluno ou avaliação disponível para salvar notas.');
      return;
    }

    const payload: any[] = [];

    this.alunosList.forEach(aluno => {
      this.avaliacoesList.forEach(avaliacao => {

        const valor = this.notas[aluno.id][avaliacao.id] ?? 0;

        payload.push({
          alunoId: aluno.id,
          avaliacaoId: avaliacao.id,
          valor: valor
        });

      });
    });

    this.dashboardService.salvarNotas(payload)
      .then(data => {
        alert('Notas salvas com sucesso!');
      })
      .catch(error => {
        console.log(error)
        alert(error.message);
      });
  }

}
