package model;

import exception.DadoInvalidoException;

public abstract class Aluno implements Comparable<Aluno> {
    private String nome, matricula;
    private boolean questionarioRespondido;

    public Aluno(String nome, String matricula) throws DadoInvalidoException {
        validarTexto(nome, "O nome do aluno");
        validarTexto(matricula, "A matrícula");
        this.nome = nome;
        this.matricula = matricula;
    }

    // Texto vazio ou com ";" não pode ser aceito, pois o ";" separa os campos no arquivo de dados.
    private static void validarTexto(String texto, String campo) throws DadoInvalidoException {
        if (texto.isEmpty())
            throw new DadoInvalidoException(campo + " não pode ficar vazio.");
        if (texto.split(";", -1).length > 1)
            throw new DadoInvalidoException(campo + " não pode conter \";\".");
    }

    // Tipo do aluno, usado na listagem e no arquivo de dados.
    public abstract String getTipo();

    // Ordem natural: nome do aluno e, no empate, matrícula.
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
