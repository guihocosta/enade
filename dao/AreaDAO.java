package dao;

import app.Sistema;
import exception.DadoInvalidoException;
import exception.JaCadastradoException;
import model.Area;

import java.io.BufferedWriter;
import java.io.IOException;

public class AreaDAO {

    public static void carregar(Sistema sistema, String[] dados)
            throws DadoInvalidoException, JaCadastradoException {
        SistemaDAO.conferirCampos(dados, 3);
        sistema.cadastrarArea(new Area(dados[2], dados[1]));
    }

    public static void salvar(BufferedWriter arq, Sistema sistema) throws IOException {
        for (Area a : sistema.getAreas()) {
            arq.write("AREA;" + a.getCodigo() + ";" + a.getNome());
            arq.newLine();
        }
    }
}
