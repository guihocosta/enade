package dao;

import exception.DadoInvalidoException;
import exception.EnadeException;
import exception.JaCadastradoException;
import exception.NaoEncontradoException;
import exception.PersistenciaException;
import model.Aluno;
import model.Area;
import model.Concluinte;
import model.Curso;
import model.Ingressante;
import model.Sistema;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/*
 * Leitura e escrita do arquivo de dados. Cada linha começa pelo tipo do registro:
 *   AREA;codigo;nome
 *   CURSO;codigo;nome;codigoArea
 *   INGRESSANTE;matricula;nome;questionario;semestre;codigoCurso
 *   CONCLUINTE;matricula;nome;questionario;presente;notaFG;notaCE;codigoCurso
 * Áreas são gravadas antes dos cursos, e cursos antes dos alunos, porque na leitura
 * cada linha precisa encontrar já cadastrado o objeto a que se refere.
 */
public class SistemaDAO {
    private static final String ARQUIVO = "dados.txt";

    // Reconstrói o sistema a partir do arquivo. Na primeira execução, devolve um sistema vazio.
    public Sistema carregar() throws PersistenciaException {
        Sistema sistema = new Sistema();
        int numeroLinha = 0;

        try (BufferedReader arq = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;
            while ((linha = arq.readLine()) != null) {
                numeroLinha++;
                if (!linha.isEmpty())
                    lerLinha(sistema, linha.split(";", -1));
            }
        } catch (FileNotFoundException e) {
            // Primeira execução: o arquivo ainda não existe.
            return sistema;
        } catch (IllegalArgumentException e) {
            throw new PersistenciaException("Linha " + numeroLinha + " do arquivo " + ARQUIVO + ": " + e.getMessage());
        } catch (EnadeException e) {
            throw new PersistenciaException("Linha " + numeroLinha + " do arquivo " + ARQUIVO + ": " + e.getMessage());
        } catch (IOException e) {
            throw new PersistenciaException("Não foi possível ler o arquivo " + ARQUIVO + ".");
        }

        return sistema;
    }

    // Grava o sistema inteiro, substituindo o conteúdo anterior do arquivo.
    public void salvar(Sistema sistema) throws PersistenciaException {
        try (BufferedWriter arq = new BufferedWriter(new FileWriter(ARQUIVO))) {
            for (Area a : sistema.getAreas()) {
                arq.write("AREA;" + a.getCodigo() + ";" + a.getNome());
                arq.newLine();
            }
            for (Curso c : sistema.getCursos()) {
                arq.write("CURSO;" + c.getCodigo() + ";" + c.getNome() + ";"
                        + sistema.getAreaDoCurso(c).getCodigo());
                arq.newLine();
            }
            for (Aluno a : sistema.getAlunos()) {
                arq.write(linhaDoAluno(a, sistema.getCursoDoAluno(a)));
                arq.newLine();
            }
        } catch (IOException e) {
            throw new PersistenciaException("Não foi possível gravar o arquivo " + ARQUIVO + ".");
        }
    }

    private void lerLinha(Sistema sistema, String[] dados)
            throws DadoInvalidoException, JaCadastradoException, NaoEncontradoException {
        String tipo = dados[0];

        if (tipo.equals("AREA")) {
            conferirCampos(dados, 3);
            sistema.cadastrarArea(new Area(dados[2], dados[1]));
        } else if (tipo.equals("CURSO")) {
            conferirCampos(dados, 4);
            sistema.cadastrarCurso(new Curso(dados[2], dados[1]), sistema.buscarArea(dados[3]));
        } else if (tipo.equals("INGRESSANTE")) {
            conferirCampos(dados, 6);
            Ingressante ingressante = new Ingressante(dados[2], dados[1], Integer.parseInt(dados[4]));
            if (lerBooleano(dados[3])) ingressante.cadastrarResposta();
            sistema.cadastrarAluno(ingressante, sistema.buscarCurso(dados[5]));
        } else if (tipo.equals("CONCLUINTE")) {
            conferirCampos(dados, 8);
            Concluinte concluinte = new Concluinte(dados[2], dados[1]);
            if (lerBooleano(dados[3])) concluinte.cadastrarResposta();
            if (lerBooleano(dados[4]))
                concluinte.cadastrarProva(Double.parseDouble(dados[5]), Double.parseDouble(dados[6]));
            sistema.cadastrarAluno(concluinte, sistema.buscarCurso(dados[7]));
        } else {
            throw new IllegalArgumentException("Tipo de registro desconhecido: " + tipo);
        }
    }

    private String linhaDoAluno(Aluno a, Curso curso) {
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

    private boolean lerBooleano(String campo) {
        if (campo.equals("true")) return true;
        if (campo.equals("false")) return false;
        throw new IllegalArgumentException("Esperado true ou false, veio \"" + campo + "\".");
    }

    private void conferirCampos(String[] dados, int quantidade) {
        if (dados.length != quantidade)
            throw new IllegalArgumentException("Quantidade inválida de campos.");
    }
}
