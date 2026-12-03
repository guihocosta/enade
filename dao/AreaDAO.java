package dao;

import exception.EnadeException;
import exception.JaCadastradoException;
import exception.PersistenciaException;
import model.Area;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class AreaDAO extends ArquivoDAO {
    private Map<String, Area> areas;

    public Map<String, Area> carregar() throws PersistenciaException {
        this.areas = new LinkedHashMap<>();
        carregarRegistros();
        return this.areas;
    }

    protected boolean reconhece(String tipo) {
        return tipo.equals(AREA);
    }

    protected void lerRegistro(String[] dados) throws EnadeException {
        conferirCampos(dados, 3);
        Area area = new Area(dados[2], dados[1]);

        if (areas.containsKey(area.getCodigo()))
            throw new JaCadastradoException("A área " + area.getCodigo() + " aparece mais de uma vez.");
        areas.put(area.getCodigo(), area);
    }

    void salvar(BufferedWriter arq, Collection<Area> todas) throws IOException {
        for (Area a : todas)
            escrever(arq, AREA + ";" + a.getCodigo() + ";" + a.getNome());
    }
}
