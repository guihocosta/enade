package model;

import exception.DadoInvalidoException;

import java.util.ArrayList;
import java.util.List;

public class Area {
    private String nome;
    private String codigo;
    private List<Curso> cursos;

    public Area(String nome, String codigo) throws DadoInvalidoException {
        Validacao.validarTexto(nome, "O nome da área");
        Validacao.validarTexto(codigo, "O código da área");
        this.nome = nome;
        this.codigo = codigo;
        this.cursos = new ArrayList<>();
    }

    public String toString() {
        return this.nome + " (" + this.codigo + ")";
    }

    public void adicionarCurso(Curso c){
        this.cursos.add(c);
    }

    public String getNome() {
        return nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public List<Curso> getCursos() {
        return cursos;
    }

}
