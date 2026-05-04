package com.example;

public class TipoAcaoEntrega implements TipoAcao {
    private static TipoAcaoEntrega instance = new TipoAcaoEntrega();
    private TipoAcaoEntrega() {}
    public static TipoAcaoEntrega getInstance() {
        return instance;
    }
}