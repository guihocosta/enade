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

    public String getTipo() {
        return "INGRESSANTE";
    }

    public boolean mesmoCadastro(Aluno outro) {
        return super.mesmoCadastro(outro)
                && outro instanceof Ingressante i && this.semIngresso == i.getSemIngresso();
    }

    public int getSemIngresso() {
        return semIngresso;
    }
}
