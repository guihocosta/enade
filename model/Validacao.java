package model;

import exception.DadoInvalidoException;

public class Validacao {
    public static void validarTexto(String texto, String campo) throws DadoInvalidoException {
        if (texto.isEmpty())
            throw new DadoInvalidoException(campo + " não pode ficar vazio.");
        if (texto.contains(";"))
            throw new DadoInvalidoException(campo + " não pode conter \";\".");
    }
}
