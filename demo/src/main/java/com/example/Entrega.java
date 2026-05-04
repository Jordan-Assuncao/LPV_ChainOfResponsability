package com.example;

public class Entrega extends EtapaProcessamento {

    public Entrega(EtapaProcessamento proxima) {
        listaAcoes.add(TipoAcaoEntrega.getInstance());
        setProximaEtapa(proxima);
    }

    public String getDescricao() {
        return "Entrega";
    }
}