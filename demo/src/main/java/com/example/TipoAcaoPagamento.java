package com.example;

public class TipoAcaoPagamento implements TipoAcao {
    private static TipoAcaoPagamento instance = new TipoAcaoPagamento();
    private TipoAcaoPagamento() {}
    public static TipoAcaoPagamento getInstance() {
        return instance;
    }
}
