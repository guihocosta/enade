package dao;

import exception.EnadeException;
import exception.JaCadastradoException;
import exception.NaoEncontradoException;
import exception.PersistenciaException;
import model.Area;
import model.Curso;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

// As áreas precisam ser carregadas antes, para ligar cada curso à sua área
public class CursoDAO extends ArquivoDAO {
    private Map<String, Area> areas;
    private Map<String, Curso> cursos;

    public Map<String, Curso> carregar(Map<String, Area> areas) throws PersistenciaException {
        this.areas = areas;
        this.cursos = new LinkedHashMap<>();
        carregarRegistros();
        return this.cursos;
    }

    protected boolean reconhece(String tipo) {
        return tipo.equals(CURSO);
    }

    protected void lerRegistro(String[] dados) throws EnadeException {
        conferirCampos(dados, 4);
        Curso curso = new Curso(dados[2], dados[1]);
        Area area = buscarArea(dados[3]);

        if (cursos.containsKey(curso.getCodigo()))
            throw new JaCadastradoException("O curso " + curso.getCodigo() + " aparece mais de uma vez.");
        cursos.put(curso.getCodigo(), curso);
        area.adicionarCurso(curso);
    }

    private Area buscarArea(String codigo) throws NaoEncontradoException {
        Area area = areas.get(codigo);
        if (area == null)
            throw new NaoEncontradoException("Área " + codigo + " não encontrada.");
        return area;
    }

    // Grava na ordem de cadastro dos cursos, e não agrupado por área
    void salvar(BufferedWriter arq, Collection<Curso> todos, Collection<Area> areas) throws IOException {
        for (Curso c : todos)
            escrever(arq, CURSO + ";" + c.getCodigo() + ";" + c.getNome() + ";" + areaDoCurso(c, areas).getCodigo());
    }

    private Area areaDoCurso(Curso c, Collection<Area> areas) {
        for (Area a : areas)
            if (a.getCursos().contains(c))
                return a;
        throw new IllegalStateException("Curso " + c.getCodigo() + " sem área.");
    }
}
