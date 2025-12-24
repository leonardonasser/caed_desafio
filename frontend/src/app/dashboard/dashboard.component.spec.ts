import { ComponentFixture, TestBed, fakeAsync, tick } from '@angular/core/testing';
import { DashboardComponent } from './dashboard.component';
import { dashboardService } from './dashboard.service';

describe('DashboardComponent', () => {
  let component: DashboardComponent;
  let fixture: ComponentFixture<DashboardComponent>;
  let serviceSpy: jasmine.SpyObj<any>;

  beforeEach(async () => {
    serviceSpy = jasmine.createSpyObj('dashboardService', [
      'listTurma',
      'listDisciplinas',
      'listAlunosByTurma',
      'listAvaliacoesByDisciplina',
      'buscarNotas',
      'salvarNotas'
    ]);

    serviceSpy.listTurma.and.returnValue(Promise.resolve([]));
    serviceSpy.listDisciplinas.and.returnValue(Promise.resolve([]));

    await TestBed.configureTestingModule({
      declarations: [DashboardComponent],
      providers: [
        { provide: dashboardService, useValue: serviceSpy }
      ]
    }).compileComponents();

    fixture = TestBed.createComponent(DashboardComponent);
    component = fixture.componentInstance;
  });

  it('should initNotas create null entries for each aluno x avaliacao', () => {
    component.alunosList = [{ id: 1 } as any, { id: 2 } as any];
    component.avaliacoesList = [{ id: 10, peso: 1 } as any, { id: 20, peso: 2 } as any];

    component.initNotas();

    expect(component.notas[1][10]).toBeNull();
    expect(component.notas[1][20]).toBeNull();
    expect(component.notas[2][10]).toBeNull();
    expect(component.notas[2][20]).toBeNull();
  });

  it('calcularMedia computes weighted average with one decimal', () => {
    component.avaliacoesList = [{ id: 10, peso: 1 } as any, { id: 20, peso: 2 } as any];
    component.notas = { 1: { 10: 5, 20: 7 } } as any;

    component.calcularMedia(1);

    expect(component.medias[1]).toBe(6.3);
  });

  it('onNotaInput handles NaN by clearing and calling calcularMedia', () => {
    component.notas = { 1: { 10: null } } as any;
    spyOn(component, 'calcularMedia');

    const input = document.createElement('input');
    input.value = 'abc';
    const ev = { target: input } as unknown as Event;

    component.onNotaInput(ev, 1, 10);

    expect(input.value).toBe('');
    expect(component.notas[1][10]).toBeNull();
    expect(component.calcularMedia).toHaveBeenCalledWith(1);
  });

  it('onNotaInput clamps values to 0-10 and sets nota', () => {
    component.notas = { 1: { 10: null } } as any;
    spyOn(component, 'calcularMedia');

    const input = document.createElement('input');
    input.value = '12';
    const ev = { target: input } as unknown as Event;

    component.onNotaInput(ev, 1, 10);

    expect(input.value).toBe('10');
    expect(component.notas[1][10]).toBe(10);
    expect(component.calcularMedia).toHaveBeenCalledWith(1);
  });

  it('carregarNotas calls buscarNotas and fills notas then calcula medias', fakeAsync(() => {
    component.alunosList = [{ id: 1 } as any];
    component.avaliacoesList = [{ id: 10, peso: 1 } as any];
    component.initNotas();

    serviceSpy.buscarNotas.and.returnValue(Promise.resolve([
      { aluno: { id: 1 }, avaliacao: { id: 10 }, valor: 8 }
    ]));

    spyOn(component, 'calcularMedia');

    component.carregarNotas();
    tick();

    expect(component.notas[1][10]).toBe(8);
    expect(component.calcularMedia).toHaveBeenCalledWith(1);
  }));

  it('listTurma sets turmasList from service', fakeAsync(() => {
    serviceSpy.listTurma.and.returnValue(Promise.resolve([{ id: 5 } as any]));

    component.listTurma();
    tick();

    expect(component.turmasList.length).toBe(1);
    expect(component.turmasList[0].id).toBe(5);
  }));

  it('onTurmaChange loads alunos, resets medias and calls initNotas/carregarNotas', fakeAsync(() => {
    component.turmaSelecionadaId = 2;
    serviceSpy.listAlunosByTurma.and.returnValue(Promise.resolve([{ id: 7 } as any]));

    spyOn(component, 'initNotas');
    spyOn(component, 'carregarNotas');

    component.onTurmaChange();
    tick();

    expect(component.alunosList.length).toBe(1);
    expect(component.medias).toEqual({});
    expect(component.initNotas).toHaveBeenCalled();
    expect(component.carregarNotas).toHaveBeenCalled();
  }));

  it('salvarNotas early returns when lists empty and does not call service', () => {
    component.alunosList = [];
    component.avaliacoesList = [];

    component.salvarNotas();

    expect(serviceSpy.salvarNotas).not.toHaveBeenCalled();
  });

  it('salvarNotas builds payload and calls service', fakeAsync(() => {
    component.alunosList = [{ id: 1 } as any];
    component.avaliacoesList = [{ id: 10, peso: 1 } as any];
    component.notas = { 1: { 10: 9 } } as any;

    serviceSpy.salvarNotas.and.returnValue(Promise.resolve({ success: true }));

    component.salvarNotas();
    tick();

    expect(serviceSpy.salvarNotas).toHaveBeenCalled();
    const payload = serviceSpy.salvarNotas.calls.mostRecent().args[0] as any[];
    expect(payload.length).toBe(1);
    expect(payload[0]).toEqual({ alunoId: 1, avaliacaoId: 10, valor: 9 });
  }));

});
