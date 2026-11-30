package model;

import exception.DadoInvalidoException;

public class Ingressante extends Aluno {
    private int semIngresso;

    public Ingressante(String nome, String matricula, int semIngresso) throws DadoInvalidoException {
        super(nome, matricula);
        if (semIngresso != 1 && semIngresso != 2)
            throw new DadoInvalidoException("O semestre de ingresso deve ser 1 ou 2.");
        this.semIngresso = semIngresso;
    }

    @Override
    public String getTipo() {
        return "INGRESSANTE";
    }

    public int getSemIngresso() {
        return semIngresso;
    }
}
