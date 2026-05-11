package com.designpatterns.builder;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PizzaBuilderTest {
    @Test
    void deveConstruirPizzaComTodosOsAtributos() {
        Pizza pizza = new PizzaBuilder()
                .tamanho("grande")
                .massa("fina")
                .queijo("mussarela")
                .adicional("calabresa")
                .adicional("cebola")
                .build();

        assertEquals("grande", pizza.getTamanho());
        assertEquals("fina", pizza.getMassa());
        assertEquals("mussarela", pizza.getQueijo());
        assertEquals(2, pizza.getAdicionais().size());
        assertTrue(pizza.getAdicionais().contains("calabresa"));
        assertTrue(pizza.getAdicionais().contains("cebola"));
    }

    @Test
    void deveConstruirPizzaSemAdicionais() {
        Pizza pizza = new PizzaBuilder()
                .tamanho("media")
                .massa("tradicional")
                .queijo("provolone")
                .build();

        assertEquals("media", pizza.getTamanho());
        assertEquals(0, pizza.getAdicionais().size());
    }

    @Test
    void deveAcumularMultiplosAdicionaisNaOrdemCorreta() {
        Pizza pizza = new PizzaBuilder()
                .tamanho("grande")
                .massa("fina")
                .queijo("mussarela")
                .adicional("calabresa")
                .adicional("azeitona")
                .adicional("cebola")
                .adicional("oregano")
                .build();

        assertEquals(4, pizza.getAdicionais().size());
        assertEquals("calabresa", pizza.getAdicionais().get(0));
        assertEquals("oregano", pizza.getAdicionais().get(3));
    }

    @Test
    void deveConstruirPizzasIndependentesAPartirDeBuildersDiferentes() {
        Pizza pizzaA = new PizzaBuilder()
                .tamanho("pequena")
                .massa("fina")
                .queijo("mussarela")
                .adicional("manjericao")
                .build();

        Pizza pizzaB = new PizzaBuilder()
                .tamanho("grande")
                .massa("tradicional")
                .queijo("catupiry")
                .adicional("frango")
                .adicional("milho")
                .build();

        assertEquals("pequena", pizzaA.getTamanho());
        assertEquals("grande", pizzaB.getTamanho());
        assertEquals(1, pizzaA.getAdicionais().size());
        assertEquals(2, pizzaB.getAdicionais().size());
    }

    @Test
    void descricaoDevecConterTodosOsDadosDaPizza() {
        Pizza pizza = new PizzaBuilder()
                .tamanho("grande")
                .massa("fina")
                .queijo("mussarela")
                .adicional("calabresa")
                .build();

        String descricao = pizza.descricao();
        assertTrue(descricao.contains("grande"));
        assertTrue(descricao.contains("fina"));
        assertTrue(descricao.contains("mussarela"));
        assertTrue(descricao.contains("calabresa"));
    }

    @Test
    void buildDeveRetornarInstanciaDePizza() {
        Pizza pizza = new PizzaBuilder()
                .tamanho("media")
                .massa("fina")
                .queijo("mussarela")
                .build();

        assertTrue(pizza instanceof Pizza);
    }
}
