package model;

import exception.DadoInvalidoException;

public class Concluinte extends Aluno{
    private double notaFormacaoGeral, notaComponenteEspecifico;
    private boolean presente;

    public Concluinte(String nome, String matricula) throws DadoInvalidoException {
        super(nome, matricula);
        this.presente = false;
    }

    @Override
    public String getTipo() {
        return "CONCLUINTE";
    }

    public void cadastrarProva(double n1, double n2) throws DadoInvalidoException {
        validarNota(n1, "formação geral");
        validarNota(n2, "conhecimentos específicos");
        this.presente = true;
        this.notaFormacaoGeral = n1;
        this.notaComponenteEspecifico = n2;
    }

    private static void validarNota(double nota, String parte) throws DadoInvalidoException {
        if (Double.isNaN(nota) || nota < 0 || nota > 10)
            throw new DadoInvalidoException("A nota de " + parte + " deve estar entre 0 e 10.");
    }

    public double calcularNota(){
        return (this.notaFormacaoGeral * 3 + this.notaComponenteEspecifico * 7) / 10;
    }

    @Override
    public boolean regular(){
        return super.regular() && this.presente;
    }

    public double getNotaFormacaoGeral() {
        return notaFormacaoGeral;
    }

    public double getNotaComponenteEspecifico() {
        return notaComponenteEspecifico;
    }

    public boolean isPresente() {
        return presente;
    }
}
