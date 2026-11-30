package model;

import exception.DadoInvalidoException;

public abstract class Aluno implements Comparable<Aluno> {
    private String nome, matricula;
    private boolean questionarioRespondido;

    public Aluno(String nome, String matricula) throws DadoInvalidoException {
        if (nome.trim().isEmpty()) throw new DadoInvalidoException("O nome do aluno não pode ficar vazio.");
        if (matricula.trim().isEmpty()) throw new DadoInvalidoException("A matrícula não pode ficar vazia.");
        this.nome = nome;
        this.matricula = matricula;
    }

    /** Tipo do aluno, usado na listagem e no arquivo de dados. */
    public abstract String getTipo();

    /** Ordem natural: nome do aluno e, no empate, matrícula. */
    @Override
    public int compareTo(Aluno outro) {
        int porNome = this.nome.compareTo(outro.nome);
        if (porNome != 0) return porNome;
        return this.matricula.compareTo(outro.matricula);
    }

    @Override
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
