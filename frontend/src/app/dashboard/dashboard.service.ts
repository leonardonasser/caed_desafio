import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from 'src/environments/environment';
import axios from 'axios';

export interface Turma {
  id: number;
  nome: string;
}

export interface Disciplina {
  id: number;
  nome: string;
}

export interface Avaliacao {
  id: number;
  nome: string;
  peso: number;
  disciplina: Disciplina;
}

export interface Aluno {
  id: number;
  nome: string;
  turma: Turma;
}

export interface Nota {
  id: number;
  valor: number;
  aluno: Aluno;
  avaliacao: Avaliacao;
}

@Injectable({
  providedIn: 'root'
})
export class dashboardService {

  constructor() { }

  public get(personId: number) {
    return axios.get(environment.apiUrl + `persons/${personId}`)
      .then(response => {
        return response.data;
      })
      .catch(error => {
        console.error('Erro ao obter dados do backend:', error);
        throw error;
      });
  }

  public listTurma() {
    return axios.get(environment.apiUrl + 'turmas')
      .then(response => {
        return response.data;
      })
      .catch(error => {
        console.error('Erro ao obter turmas', error);
        throw error;
      });
  }

  public listDisciplinas() {
    return axios.get(environment.apiUrl + 'disciplinas')
      .then(response => {
        return response.data;
      })
      .catch(error => {
        console.error('Erro ao obter disciplinas', error);
        throw error;
      });
  }

  public listAlunosByTurma(turmaId: number) {
    return axios.get(environment.apiUrl + `alunos/turma/${turmaId}`)
      .then(response => {
        return response.data;
      })
      .catch(error => {
        console.error('Erro ao obter turmas', error);
        throw error;
      });
  }

  public listAvaliacoesByDisciplina(disciplinaId: number) {
    return axios.get(environment.apiUrl + `avaliacoes/disciplina/${disciplinaId}`)
      .then(response => {
        return response.data;
      })
      .catch(error => {
        console.error('Erro ao obter avaliações', error);
        throw error;
      });
  }

  public buscarNotas(alunosIds: number[], avaliacoesIds: number[]): Promise<Nota[]> {
    return axios.get(environment.apiUrl + 'notas/lote/buscar', {
      params: {
        alunosIds,
        avaliacoesIds
      }
    }).then(response => {
      return response.data;
    }).catch(error => {
      console.error('Erro ao buscar notas', error);
      throw error;
    });
  }

  public salvarNotas(payload: any[]) {
    return axios.post(environment.apiUrl + 'notas/lote/salvar', payload)
      .then(response => {
        return response.data;
      }).catch(error => {
        console.error('Erro ao salvar notas', error);
        throw error;
      });
  }

}
