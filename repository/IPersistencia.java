package repository;

import java.util.List;

import domain.AtivoTI;

// Define os métodos necessários para persistir os ativos.
public interface IPersistencia {

    void salvarTodos(List<AtivoTI> ativos, String caminhoArquivo);

    List<AtivoTI> carregarTodos(String caminhoArquivo);
}
