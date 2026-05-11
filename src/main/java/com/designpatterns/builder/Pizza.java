package com.designpatterns.builder;

import java.util.ArrayList;
import java.util.List;

public class Pizza {
    String tamanho;
    String massa;
    String queijo;
    List<String> adicionais;

    public Pizza() {
        this.adicionais = new ArrayList<>();
    }

    public String getTamanho() {
        return tamanho;
    }

    public String getMassa() {
        return massa;
    }

    public String getQueijo() {
        return queijo;
    }

    public List<String> getAdicionais() {
        return adicionais;
    }

    public String descricao() {
        return "Pizza " + tamanho + " de massa " + massa
                + ", queijo " + queijo
                + ", com adicionais: " + String.join(", ", adicionais);
    }
}
