package model;

// Exceção lançada quando um equipamento não é encontrado.
public class EquipamentoNaoEncontradoException extends Exception {

    public EquipamentoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
