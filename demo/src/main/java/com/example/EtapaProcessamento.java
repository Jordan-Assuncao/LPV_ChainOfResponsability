package com.example;

import java.util.ArrayList;

public abstract class EtapaProcessamento {

    protected ArrayList listaAcoes = new ArrayList();
    private EtapaProcessamento proximaEtapa;

    public EtapaProcessamento getProximaEtapa() {
        return proximaEtapa;
    }

    public void setProximaEtapa(EtapaProcessamento proximaEtapa) {
        this.proximaEtapa = proximaEtapa;
    }

    public abstract String getDescricao();

    public String processar(Pedido pedido) {
        if (listaAcoes.contains(pedido.getTipoAcao())) {
            return getDescricao();
        } else {
            if (proximaEtapa != null) {
                return proximaEtapa.processar(pedido);
            } else {
                return "Ação não processada";
            }
        }
    }
}