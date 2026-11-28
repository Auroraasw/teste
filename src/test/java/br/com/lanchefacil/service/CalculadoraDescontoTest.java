package br.com.lanchefacil.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculadoraDescontoTest {
    @Test
    void calcularSemDesconto() {
        CalculadoraDesconto calculadora = new CalculadoraDesconto();
        BigDecimal resultado = calculadora.calcularValorFinal(new BigDecimal("100.00"));

        assertEquals(new BigDecimal("100.00"), resultado);
    }

    @Test
    void aplicarDesconto10Porcento() {
        CalculadoraDesconto calculadora = new CalculadoraDesconto();
        BigDecimal resultado = calculadora.calcularValorFinal(new BigDecimal("150.00"));

        assertEquals(new BigDecimal("135.00"), resultado);
    }

    @Test
    void aplicarDesconto15Porcento() {
        CalculadoraDesconto calculadora = new CalculadoraDesconto();
        BigDecimal resultado = calculadora.calcularValorFinal(new BigDecimal("300.00"));

        assertEquals(new BigDecimal("255.00"), resultado);
    }
}
