package com.example;

public class Pedido {

    private TipoAcao tipoAcao;

    public Pedido(TipoAcao tipoAcao) {
        this.tipoAcao = tipoAcao;
    }

    public TipoAcao getTipoAcao() {
        return tipoAcao;
    }
}
