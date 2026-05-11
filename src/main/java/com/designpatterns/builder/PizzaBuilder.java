package com.designpatterns.builder;

public class PizzaBuilder {
    Pizza pizza;

    public PizzaBuilder() {
        this.pizza = new Pizza();
    }

    public PizzaBuilder tamanho(String tamanho) {
        pizza.tamanho = tamanho;
        return this;
    }

    public PizzaBuilder massa(String massa) {
        pizza.massa = massa;
        return this;
    }

    public PizzaBuilder queijo(String queijo) {
        pizza.queijo = queijo;
        return this;
    }

    public PizzaBuilder adicional(String ingrediente) {
        pizza.adicionais.add(ingrediente);
        return this;
    }

    public Pizza build() {
        return pizza;
    }
}
