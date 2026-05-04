package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    Entrega entrega;
    Pagamento pagamento;
    Estoque estoque;

    @BeforeEach
    void setUp() {
        entrega = new Entrega(null);
        pagamento = new Pagamento(entrega);
        estoque = new Estoque(pagamento);
    }

    @Test
    void deveProcessarEstoque() {
        assertEquals(
                "Estoque",
                estoque.processar(new Pedido(TipoAcaoEstoque.getInstance()))
        );
    }

    @Test
    void deveProcessarPagamento() {
        assertEquals(
                "Pagamento",
                estoque.processar(new Pedido(TipoAcaoPagamento.getInstance()))
        );
    }

    @Test
    void deveProcessarEntrega() {
        assertEquals(
                "Entrega",
                estoque.processar(new Pedido(TipoAcaoEntrega.getInstance()))
        );
    }

    @Test
    void deveRetornarAcaoNaoProcessada() {
        assertEquals(
                "Ação não processada",
                estoque.processar(new Pedido(new TipoAcao() {}))
        );
    }
}