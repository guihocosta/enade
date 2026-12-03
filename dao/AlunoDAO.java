package dao;

import exception.EnadeException;
import exception.JaCadastradoException;
import exception.NaoEncontradoException;
import exception.PersistenciaException;
import model.Aluno;
import model.Concluinte;
import model.Curso;
import model.Ingressante;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

// Os cursos precisam ser carregados antes, para ligar cada aluno ao seu curso
public class AlunoDAO extends ArquivoDAO {
    private Map<String, Curso> cursos;
    private Map<String, Aluno> alunos;

    public Map<String, Aluno> carregar(Map<String, Curso> cursos) throws PersistenciaException {
        this.cursos = cursos;
        this.alunos = new LinkedHashMap<>();
        carregarRegistros();
        return this.alunos;
    }

    protected boolean reconhece(String tipo) {
        return tipo.equals(INGRESSANTE) || tipo.equals(CONCLUINTE);
    }

    protected void lerRegistro(String[] dados) throws EnadeException {
        Aluno aluno;
        if (dados[0].equals(INGRESSANTE))
            aluno = lerIngressante(dados);
        else
            aluno = lerConcluinte(dados);

        // o código do curso é sempre o último campo
        Curso curso = buscarCurso(dados[dados.length - 1]);

        if (alunos.containsKey(aluno.getMatricula()))
            throw new JaCadastradoException("O aluno " + aluno.getMatricula() + " aparece mais de uma vez.");
        alunos.put(aluno.getMatricula(), aluno);
        curso.adicionarAluno(aluno);
    }

    private Ingressante lerIngressante(String[] dados) throws EnadeException {
        conferirCampos(dados, 6);
        Ingressante ingressante = new Ingressante(dados[2], dados[1], Integer.parseInt(dados[4]));
        if (lerBooleano(dados[3])) ingressante.cadastrarResposta();
        return ingressante;
    }

    private Concluinte lerConcluinte(String[] dados) throws EnadeException {
        conferirCampos(dados, 8);
        Concluinte concluinte = new Concluinte(dados[2], dados[1]);
        if (lerBooleano(dados[3])) concluinte.cadastrarResposta();
        if (lerBooleano(dados[4]))
            concluinte.cadastrarProva(Double.parseDouble(dados[5]), Double.parseDouble(dados[6]));
        return concluinte;
    }

    private Curso buscarCurso(String codigo) throws NaoEncontradoException {
        Curso curso = cursos.get(codigo);
        if (curso == null)
            throw new NaoEncontradoException("Curso " + codigo + " não encontrado.");
        return curso;
    }

    void salvar(BufferedWriter arq, Collection<Aluno> todos, Collection<Curso> cursos) throws IOException {
        for (Aluno a : todos)
            escrever(arq, linhaDoAluno(a, cursoDoAluno(a, cursos)));
    }

    private String linhaDoAluno(Aluno a, Curso curso) {
        String dados = a.getMatricula() + ";" + a.getNome() + ";" + a.isQuestionarioRespondido() + ";";
        String fim = ";" + curso.getCodigo();

        if (a instanceof Concluinte c)
            return CONCLUINTE + ";" + dados + c.isPresente() + ";" + c.getNotaFormacaoGeral() + ";"
                    + c.getNotaComponenteEspecifico() + fim;

        if (a instanceof Ingressante i)
            return INGRESSANTE + ";" + dados + i.getSemIngresso() + fim;

        throw new IllegalArgumentException("Tipo de aluno desconhecido: " + a.getTipo());
    }

    private Curso cursoDoAluno(Aluno a, Collection<Curso> cursos) {
        for (Curso c : cursos)
            if (c.getAlunos().contains(a))
                return c;
        throw new IllegalStateException("Aluno " + a.getMatricula() + " sem curso.");
    }
}
