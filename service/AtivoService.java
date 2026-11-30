package service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import model.AtivoTI;

public class AtivoService {

    // Lista que mantém os ativos em memória.
    private List<AtivoTI> ativos;

    public AtivoService() {
        this.ativos = new ArrayList<>();
    }

    // Adiciona um ativo à lista.
    public void adicionar(AtivoTI ativo) {
        ativos.add(ativo);
    }

    // Retorna todos os ativos.
    public List<AtivoTI> listarTodos() {
        return new ArrayList<>(ativos);
    }

    // Busca um ativo pelo ID.
    public AtivoTI buscarPorId(int id) {
        return ativos.stream()
                .filter(ativo -> ativo.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Pesquisa ativos pelo modelo.
    public List<AtivoTI> buscarPorModelo(String modelo) {
        return ativos.stream()
                .filter(ativo -> ativo.getModelo() != null &&
                        ativo.getModelo().toLowerCase()
                                .contains(modelo.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Filtra ativos pelo status.
    public List<AtivoTI> filtrarPorStatus(String status) {
        return ativos.stream()
                .filter(ativo -> ativo.getStatus().equals(status))
                .collect(Collectors.toList());
    }

    // Filtra ativos por valor mínimo.
    public List<AtivoTI> filtrarPorValorMinimo(double valorMinimo) {
        return ativos.stream()
                .filter(ativo -> ativo.getValor() >= valorMinimo)
                .collect(Collectors.toList());
    }

    // Ordena os ativos pelo modelo.
    public List<AtivoTI> ordenarPorModelo() {
        return ativos.stream()
                .sorted(Comparator.comparing(AtivoTI::getModelo))
                .collect(Collectors.toList());
    }

    // Ordena os ativos pelo valor.
    public List<AtivoTI> ordenarPorValor() {
        return ativos.stream()
                .sorted(Comparator.comparingDouble(AtivoTI::getValor))
                .collect(Collectors.toList());
    }

    // Ordena os ativos pela data de aquisição.
    public List<AtivoTI> ordenarPorDataAquisicao() {
        return ativos.stream()
                .sorted(Comparator.comparing(AtivoTI::getDataAquisicao))
                .collect(Collectors.toList());
    }
}
