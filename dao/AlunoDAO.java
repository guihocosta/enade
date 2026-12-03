package dao;

import app.Sistema;
import exception.DadoInvalidoException;
import exception.JaCadastradoException;
import exception.NaoEncontradoException;
import model.Aluno;
import model.Concluinte;
import model.Curso;
import model.Ingressante;

import java.io.BufferedWriter;
import java.io.IOException;

public class AlunoDAO {

    public static void carregar(Sistema sistema, String[] dados)
            throws DadoInvalidoException, JaCadastradoException, NaoEncontradoException {
        Aluno aluno;
        Curso curso;

        if (dados[0].equals("INGRESSANTE")) {
            SistemaDAO.conferirCampos(dados, 6);
            aluno = new Ingressante(dados[2], dados[1], Integer.parseInt(dados[4]));
            curso = sistema.buscarCurso(dados[5]);
        } else {
            SistemaDAO.conferirCampos(dados, 8);
            Concluinte concluinte = new Concluinte(dados[2], dados[1]);
            if (SistemaDAO.lerBooleano(dados[4]))
                concluinte.cadastrarProva(Double.parseDouble(dados[5]), Double.parseDouble(dados[6]));
            aluno = concluinte;
            curso = sistema.buscarCurso(dados[7]);
        }

        if (SistemaDAO.lerBooleano(dados[3])) aluno.cadastrarResposta();
        sistema.cadastrarAluno(aluno, curso);
    }

    public static void salvar(BufferedWriter arq, Sistema sistema) throws IOException {
        for (Aluno a : sistema.getAlunos()) {
            arq.write(linhaDoAluno(a, sistema.getCursoDoAluno(a)));
            arq.newLine();
        }
    }

    private static String linhaDoAluno(Aluno a, Curso curso) {
        String inicio = a.getTipo() + ";" + a.getMatricula() + ";" + a.getNome() + ";"
                + a.isQuestionarioRespondido() + ";";
        String fim = ";" + curso.getCodigo();

        if (a instanceof Concluinte c)
            return inicio + c.isPresente() + ";" + c.getNotaFormacaoGeral() + ";"
                    + c.getNotaComponenteEspecifico() + fim;

        if (a instanceof Ingressante i)
            return inicio + i.getSemIngresso() + fim;

        throw new IllegalArgumentException("Tipo de aluno desconhecido: " + a.getTipo());
    }
}
