package br.com.lanchefacil.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    @Test
    void AlterarQuantidade(){
        Produto produto = new Produto("Estrogonofe", BigDecimal.valueOf(10), true);
        ItemPedido item = new ItemPedido(produto, 5);
        item.setQuantidade(5);
        assertEquals(5, item.getQuantidade());
    }
    @Test
    void DimininuirQuantidade(){
        Produto produto =  new Produto("Estrogonofe", BigDecimal.valueOf(10), true);
        ItemPedido item = new ItemPedido(produto, 5);
        item.setQuantidade(2);
        assertEquals(2, item.getQuantidade());
    }
    @Test
    void DefinirQuantidadeZero() {
        Produto produto = new Produto("Estrogonofe", BigDecimal.valueOf(10), true);
        ItemPedido item = new ItemPedido(produto, 5);
        assertThrows(IllegalArgumentException.class, () -> {
            item.setQuantidade(0);
        });
    }
    @Test
        //pedido não pode ter o valor 0
    void PedidoVazio(){
        Pedido pedido = new Pedido();
        assertThrows(IllegalArgumentException.class, () -> {
            pedido.calcularTotal();
        });
    }
    @Test
    void AdicionarProdutoPedido(){
        Pedido pedido = new Pedido();
        Produto produto = new Produto("Estrogonofe", BigDecimal.valueOf(10), true);
        pedido.adicionarItem(produto, 2);
        assertEquals(1, pedido.getQuantidadeItens());
        }
    @Test
    void RemoverProdutoPedido(){
        Pedido pedido = new Pedido();
        Produto produto = new Produto("Estrogonofe", BigDecimal.valueOf(10), true);
        pedido .adicionarItem(produto, 2);
        pedido.removerItem(produto);
        assertEquals(0, pedido.getQuantidadeItens());
    }
    @Test
    void CalculoValorTotal(){
        Pedido pedido = new Pedido();
        Produto produto1 = new Produto("Estrogonofe", BigDecimal.valueOf(10), true);
        Produto produto2 = new Produto("Arroz", BigDecimal.valueOf(5), true);
        Produto produto3 = new Produto("Feijão", BigDecimal.valueOf(7), true);

    }
}