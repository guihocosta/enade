package dao;

import app.Sistema;
import exception.DadoInvalidoException;
import exception.EnadeException;
import exception.JaCadastradoException;
import exception.NaoEncontradoException;
import exception.PersistenciaException;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

// Formato do arquivo:
//   AREA;codigo;nome
//   CURSO;codigo;nome;codigoArea
//   INGRESSANTE;matricula;nome;questionario;semestre;codigoCurso
//   CONCLUINTE;matricula;nome;questionario;presente;notaFG;notaCE;codigoCurso
public class SistemaDAO {
    private String arquivo;

    public SistemaDAO() {
        this.arquivo = "dados.txt";
    }

    public Sistema carregar() throws PersistenciaException {
        Sistema sistema = new Sistema();
        int numeroLinha = 0;

        // try-with-resources fecha o arquivo mesmo se ocorrer uma exceção
        try (BufferedReader arq = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = arq.readLine()) != null) {
                numeroLinha++;
                if (!linha.isEmpty())
                    lerLinha(sistema, linha.split(";", -1));
            }
        } catch (FileNotFoundException e) {
            // primeira execução
            return sistema;
        } catch (IllegalArgumentException e) {
            throw new PersistenciaException("Linha " + numeroLinha + " do arquivo " + arquivo + ": " + e.getMessage());
        } catch (EnadeException e) {
            throw new PersistenciaException("Linha " + numeroLinha + " do arquivo " + arquivo + ": " + e.getMessage());
        } catch (IOException e) {
            throw new PersistenciaException("Não foi possível ler o arquivo " + arquivo + ".");
        }

        return sistema;
    }

    public void salvar(Sistema sistema) throws PersistenciaException {
        try (BufferedWriter arq = new BufferedWriter(new FileWriter(arquivo))) {
            AreaDAO.salvar(arq, sistema);
            CursoDAO.salvar(arq, sistema);
            AlunoDAO.salvar(arq, sistema);
        } catch (IOException e) {
            throw new PersistenciaException("Não foi possível gravar o arquivo " + arquivo + ".");
        }
    }

    private void lerLinha(Sistema sistema, String[] dados)
            throws DadoInvalidoException, JaCadastradoException, NaoEncontradoException {
        String tipo = dados[0];

        if (tipo.equals("AREA"))
            AreaDAO.carregar(sistema, dados);
        else if (tipo.equals("CURSO"))
            CursoDAO.carregar(sistema, dados);
        else if (tipo.equals("INGRESSANTE") || tipo.equals("CONCLUINTE"))
            AlunoDAO.carregar(sistema, dados);
        else
            throw new IllegalArgumentException("Tipo de registro desconhecido: " + tipo);
    }

    static boolean lerBooleano(String campo) {
        if (campo.equals("true")) return true;
        if (campo.equals("false")) return false;
        throw new IllegalArgumentException("Esperado true ou false, veio \"" + campo + "\".");
    }

    static void conferirCampos(String[] dados, int quantidade) {
        if (dados.length != quantidade)
            throw new IllegalArgumentException("Quantidade inválida de campos.");
    }
}
