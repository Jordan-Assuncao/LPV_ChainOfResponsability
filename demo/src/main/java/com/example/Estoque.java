package com.example;

public class Estoque extends EtapaProcessamento {

    public Estoque(EtapaProcessamento proxima) {
        listaAcoes.add(TipoAcaoEstoque.getInstance());
        setProximaEtapa(proxima);
    }

    public String getDescricao() {
        return "Estoque";
    }
}
