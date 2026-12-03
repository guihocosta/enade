package dao;

import app.Sistema;
import exception.DadoInvalidoException;
import exception.JaCadastradoException;
import exception.NaoEncontradoException;
import model.Curso;

import java.io.BufferedWriter;
import java.io.IOException;

public class CursoDAO {

    public static void carregar(Sistema sistema, String[] dados)
            throws DadoInvalidoException, JaCadastradoException, NaoEncontradoException {
        SistemaDAO.conferirCampos(dados, 4);
        sistema.cadastrarCurso(new Curso(dados[2], dados[1]), sistema.buscarArea(dados[3]));
    }

    public static void salvar(BufferedWriter arq, Sistema sistema) throws IOException {
        for (Curso c : sistema.getCursos()) {
            arq.write("CURSO;" + c.getCodigo() + ";" + c.getNome() + ";"
                    + sistema.getAreaDoCurso(c).getCodigo());
            arq.newLine();
        }
    }
}
