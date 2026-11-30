package model;

// Exceção para quando o status de um equipamento é inválido.
public class StatusAtivoInvalidoException extends RuntimeException {

    public StatusAtivoInvalidoException(String mensagem) {
        super(mensagem);
    }
}
