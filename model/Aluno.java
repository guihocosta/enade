package model;

import exception.CadastroIdenticoException;
import exception.DadoInvalidoException;

public abstract class Aluno implements Comparable<Aluno> {
    private String nome, matricula;
    private boolean questionarioRespondido;

    public Aluno(String nome, String matricula) throws DadoInvalidoException {
        Validacao.validarTexto(nome, "O nome do aluno");
        Validacao.validarTexto(matricula, "A matrícula");
        this.nome = nome;
        this.matricula = matricula;
    }

    public abstract String getTipo();

    public boolean mesmoCadastro(Aluno a2) {
        return this.nome.equals(a2.getNome()) && this.getTipo().equals(a2.getTipo());
    }

    public int compareTo(Aluno a2) {
        int porNome = this.nome.compareTo(a2.nome);
        if (porNome != 0) return porNome;
        return this.matricula.compareTo(a2.matricula);
    }

    public String toString() {
        return this.nome + " (" + this.matricula + ") - " + getTipo();
    }

    public boolean regular(){
        return this.questionarioRespondido;
    }

    public void cadastrarResposta() throws CadastroIdenticoException {
        if (this.questionarioRespondido)
            throw new CadastroIdenticoException("O aluno " + this.matricula + " já tinha respondido ao questionário.");
        this.questionarioRespondido = true;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public boolean isQuestionarioRespondido() {
        return questionarioRespondido;
    }

}
