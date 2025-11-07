package com.example.previsaodotempo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Resultados {

    // Mapeia o campo "city_name" do JSON
    @SerializedName("city_name")
    private String nomeCidade;

    // Mapeia a lista de previsão usando sua classe Previsao
    @SerializedName("forecast")
    private List<Previsao> previsaoDias;

    // Getter COMPLETO e correto
    public String getNomeCidade() {
        return nomeCidade;
    }

    // Getter COMPLETO e correto para a lista (CORREÇÃO DE SINTAXE)
    public List<Previsao> getPrevisaoDias() {
        return previsaoDias;
    }
}