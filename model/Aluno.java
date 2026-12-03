package model;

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

    // Compara só os dados informados no cadastro (questionário e notas são cadastrados depois)
    public boolean mesmoCadastro(Aluno outro) {
        return this.nome.equals(outro.getNome()) && this.getTipo().equals(outro.getTipo());
    }

    public int compareTo(Aluno outro) {
        int porNome = this.nome.compareTo(outro.nome);
        if (porNome != 0) return porNome;
        return this.matricula.compareTo(outro.matricula);
    }

    public String toString() {
        return this.nome + " (" + this.matricula + ") - " + getTipo();
    }

    public boolean regular(){
        return this.questionarioRespondido;
    }

    public void cadastrarResposta(){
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
