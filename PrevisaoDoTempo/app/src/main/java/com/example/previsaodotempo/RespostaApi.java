package com.example.previsaodotempo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class RespostaApi {

    @SerializedName("location")
    private Localizacao localizacao;

    @SerializedName("forecast")
    private Previsao forecast;

    public Localizacao getLocalizacao() { return localizacao; }
    public Previsao getForecast() { return forecast; }

    public static class Localizacao {
        @SerializedName("name")
        private String nome;
        @SerializedName("lat")
        private double latitude;
        @SerializedName("lon")
        private double longitude;

        public String getNome() { return nome; }
        public double getLatitude() { return latitude; }
        public double getLongitude() { return longitude; }
    }

    public static class Previsao {
        @SerializedName("forecastday")
        private List<PrevisaoDiaria> previsaoDiaria;

        public List<PrevisaoDiaria> getPrevisaoDiaria() { return previsaoDiaria; }
    }

    public static class PrevisaoDiaria {
        @SerializedName("date")
        private String data;

        @SerializedName("day")
        private Dia dia;

        public String getData() { return data; }
        public Dia getDia() { return dia; }
    }

    public static class Dia {
        @SerializedName("maxtemp_c")
        private double tempMaxima;

        @SerializedName("mintemp_c")
        private double tempMinima;

        @SerializedName("condition")
        private Condicao condicao;

        public double getTempMaxima() { return tempMaxima; }
        public double getTempMinima() { return tempMinima; }
        public Condicao getCondicao() { return condicao; }
    }

    public static class Condicao {
        @SerializedName("text")
        private String texto;

        public String getTexto() { return texto; }
    }
}
