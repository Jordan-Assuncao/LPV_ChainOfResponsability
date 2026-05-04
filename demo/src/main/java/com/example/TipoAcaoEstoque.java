package com.example;

public class TipoAcaoEstoque implements TipoAcao {
    private static TipoAcaoEstoque instance = new TipoAcaoEstoque();
    private TipoAcaoEstoque() {}
    public static TipoAcaoEstoque getInstance() {
        return instance;
    }
}
