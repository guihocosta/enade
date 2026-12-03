package exception;

// Mesmo cadastro já feito antes, com os mesmos dados (por exemplo, um entrada.txt executado de novo)
public class CadastroRepetidoException extends JaCadastradoException {
    public CadastroRepetidoException(String mensagem) {
        super(mensagem);
    }
}
