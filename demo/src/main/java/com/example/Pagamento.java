package com.example;

public class Pagamento extends EtapaProcessamento {

    public Pagamento(EtapaProcessamento proxima) {
        listaAcoes.add(TipoAcaoPagamento.getInstance());
        setProximaEtapa(proxima);
    }

    public String getDescricao() {
        return "Pagamento";
    }
}
