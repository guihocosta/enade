package dao;

import exception.EnadeException;
import exception.PersistenciaException;
import model.Aluno;
import model.Area;
import model.Curso;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

// Arquivo único com todos os dados. Cada subclasse cuida de um tipo de linha:
//   AREA;codigo;nome
//   CURSO;codigo;nome;codigoArea
//   INGRESSANTE;matricula;nome;questionario;semestre;codigoCurso
//   CONCLUINTE;matricula;nome;questionario;presente;notaFG;notaCE;codigoCurso
public abstract class ArquivoDAO {
    private static final String ARQUIVO = "dados.txt";

    protected static final String AREA = "AREA";
    protected static final String CURSO = "CURSO";
    protected static final String INGRESSANTE = "INGRESSANTE";
    protected static final String CONCLUINTE = "CONCLUINTE";
    private static final List<String> TIPOS = List.of(AREA, CURSO, INGRESSANTE, CONCLUINTE);

    // Como o arquivo é um só, ele é regravado inteiro de uma vez
    public static void salvar(Collection<Area> areas, Collection<Curso> cursos, Collection<Aluno> alunos)
            throws PersistenciaException {
        try (BufferedWriter arq = new BufferedWriter(new FileWriter(ARQUIVO))) {
            new AreaDAO().salvar(arq, areas);
            new CursoDAO().salvar(arq, cursos, areas);
            new AlunoDAO().salvar(arq, alunos, cursos);
        } catch (IOException e) {
            throw new PersistenciaException("Não foi possível gravar o arquivo " + ARQUIVO + ".");
        }
    }

    protected abstract boolean reconhece(String tipo);

    protected abstract void lerRegistro(String[] dados) throws EnadeException;

    // Percorre o arquivo e entrega para lerRegistro as linhas do tipo que a subclasse reconhece
    protected void carregarRegistros() throws PersistenciaException {
        int numeroLinha = 0;

        // try-with-resources fecha o arquivo mesmo se ocorrer uma exceção
        try (BufferedReader arq = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;
            while ((linha = arq.readLine()) != null) {
                numeroLinha++;
                if (linha.isEmpty()) continue;

                String[] dados = linha.split(";", -1);
                if (!TIPOS.contains(dados[0]))
                    throw new IllegalArgumentException("Tipo de registro desconhecido: " + dados[0]);
                if (reconhece(dados[0]))
                    lerRegistro(dados);
            }
        } catch (FileNotFoundException e) {
            // primeira execução: ainda não há dados
        } catch (IllegalArgumentException e) {
            throw new PersistenciaException("Linha " + numeroLinha + " do arquivo " + ARQUIVO + ": " + e.getMessage());
        } catch (EnadeException e) {
            throw new PersistenciaException("Linha " + numeroLinha + " do arquivo " + ARQUIVO + ": " + e.getMessage());
        } catch (IOException e) {
            throw new PersistenciaException("Não foi possível ler o arquivo " + ARQUIVO + ".");
        }
    }

    protected void escrever(BufferedWriter arq, String linha) throws IOException {
        arq.write(linha);
        arq.newLine();
    }

    protected void conferirCampos(String[] dados, int quantidade) {
        if (dados.length != quantidade)
            throw new IllegalArgumentException("Quantidade inválida de campos.");
    }

    protected boolean lerBooleano(String campo) {
        if (campo.equals("true")) return true;
        if (campo.equals("false")) return false;
        throw new IllegalArgumentException("Esperado true ou false, veio \"" + campo + "\".");
    }
}
