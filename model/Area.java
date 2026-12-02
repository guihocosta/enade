package model;

import exception.DadoInvalidoException;

import java.util.ArrayList;
import java.util.List;

public class Area {
    private String nome;
    private String codigo;
    private List<Curso> cursos;

    public Area(String nome, String codigo) throws DadoInvalidoException {
        validarTexto(nome, "O nome da área");
        validarTexto(codigo, "O código da área");
        this.nome = nome;
        this.codigo = codigo;
        this.cursos = new ArrayList<>();
    }

    // Texto vazio ou com ";" não pode ser aceito, pois o ";" separa os campos no arquivo de dados.
    private static void validarTexto(String texto, String campo) throws DadoInvalidoException {
        if (texto.isEmpty())
            throw new DadoInvalidoException(campo + " não pode ficar vazio.");
        if (texto.split(";", -1).length > 1)
            throw new DadoInvalidoException(campo + " não pode conter \";\".");
    }

    public String toString() {
        return this.nome + " - " + this.codigo;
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
