package br.com.lanchefacil.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ItemPedidoTest {
    @Test
    void calculoSubTotal(){

        Produto produto = new Produto("Estrogonofe", BigDecimal.valueOf(10), true);
        ItemPedido item = new ItemPedido(produto, 3);
        BigDecimal subtotal = item.calcularSubtotal();
        assertEquals(BigDecimal.valueOf(30), subtotal);
    }
    @Test
    //Alteração para uma quantidade maior.
    void CalculoQuantiMaior(){
        Produto produto = new Produto("Estrogonofe", BigDecimal.valueOf(10), true);
        ItemPedido item = new ItemPedido(produto, 3);
        BigDecimal subtotal = item.calcularSubtotal();
        assertEquals(BigDecimal.valueOf(50), subtotal);

    }
    @Test
    void CalculoQuantiMenor(){
        Produto produto = new Produto("Estrogonofe", BigDecimal.valueOf(10), true);
        ItemPedido item = new ItemPedido(produto, 3);
        assertThrows(IllegalArgumentException.class, () -> {
            item.setQuantidade(0);
        });
    }

}