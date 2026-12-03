package model;

import exception.CadastroIdenticoException;
import exception.DadoInvalidoException;
import exception.JaCadastradoException;

public class Concluinte extends Aluno{
    private double notaFormacaoGeral, notaComponenteEspecifico;
    private boolean presente;

    public Concluinte(String nome, String matricula) throws DadoInvalidoException {
        super(nome, matricula);
        this.presente = false;
    }

    public String getTipo() {
        return "CONCLUINTE";
    }

    public void cadastrarProva(double n1, double n2) throws DadoInvalidoException, JaCadastradoException {
        validarNota(n1, "formação geral");
        validarNota(n2, "conhecimentos específicos");
        if (this.presente) {
            if (n1 == this.notaFormacaoGeral && n2 == this.notaComponenteEspecifico)
                throw new CadastroIdenticoException("A prova do concluinte " + getMatricula() + " já estava cadastrada.");
            throw new JaCadastradoException("O concluinte " + getMatricula() + " já tem prova cadastrada com outras notas.");
        }
        this.presente = true;
        this.notaFormacaoGeral = n1;
        this.notaComponenteEspecifico = n2;
    }

    private static void validarNota(double nota, String parte) throws DadoInvalidoException {
        if (!(nota >= 0 && nota <= 10))
            throw new DadoInvalidoException("A nota de " + parte + " deve estar entre 0 e 10.");
    }

    public double calcularNota(){
        return (this.notaFormacaoGeral * 3 + this.notaComponenteEspecifico * 7) / 10;
    }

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
