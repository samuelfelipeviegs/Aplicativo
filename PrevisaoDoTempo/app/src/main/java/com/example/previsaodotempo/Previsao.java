package com.example.previsaodotempo;

import com.google.gson.annotations.SerializedName;

// O modelo de dados para um único item da lista (um dia de previsão)
public class Previsao {

    @SerializedName("date")
    private String data;

    @SerializedName("weekday")
    private String diaSemana;

    @SerializedName("max")
    private int maxima;

    @SerializedName("min")
    private int minima;

    @SerializedName("description")
    private String descricao;

    // MÉTODOS GET
    public String getData() { return data; }
    public String getDiaSemana() { return diaSemana; }
    public int getMaxima() { return maxima; }
    public int getMinima() { return minima; }
    public String getDescricao() { return descricao; }

}