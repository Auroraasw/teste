package br.com.lanchefacil.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ProdutoTest {
    @Test
    void criaProduto() {
        Produto produto =  new Produto("Estrogonofe", new BigDecimal("10.00"), true);

        assertEquals("Estrogonofe", produto.getNome());
        assertEquals(BigDecimal.valueOf(10), produto.getPreco());
        assertTrue(produto.isDisponivel());
    }
    @Test
    void validarProduto(){
           assertThrows(IllegalArgumentException.class, () ->{
               new Produto("Produto teste", BigDecimal.valueOf(-10), true);
           });

    }

}