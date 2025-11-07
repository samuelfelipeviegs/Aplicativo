package com.example.previsaodotempo;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ApiService {
    @GET("forecast.json")
    Call<RespostaApi> getPrevisao(
        @Query("key") String apiKey,
        @Query("q") String cidade,
        @Query("days") int dias,
        @Query("aqi") String aqi,
        @Query("alerts") String alerts
    );
}
