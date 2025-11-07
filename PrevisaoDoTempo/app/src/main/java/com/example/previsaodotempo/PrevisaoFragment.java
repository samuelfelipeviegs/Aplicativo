package com.example.previsaodotempo;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Response;

public class PrevisaoFragment extends Fragment {

    private RecyclerView recyclerView;
    private PrevisaoAdapter previsaoAdapter;
    private ProgressBar progressBar;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private String apiKey = "a88bc561a2d44f099b010840250511";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_previsao, container, false);

        progressBar = view.findViewById(R.id.progress_bar);
        recyclerView = view.findViewById(R.id.recycler_view_previsao);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        previsaoAdapter = new PrevisaoAdapter(new ArrayList<>());
        recyclerView.setAdapter(previsaoAdapter);

        carregarDados("Campo Mourao");

        return view;
    }

    public void carregarDados(String cidade) {
        progressBar.setVisibility(View.VISIBLE);
        recyclerView.setVisibility(View.GONE);

        new Thread(() -> {
            try {
                Response<RespostaApi> response = ApiClient.getApiService()
                        .getPrevisao(apiKey, cidade, 7, "no", "no")
                        .execute();

                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    if (response.isSuccessful() && response.body() != null && response.body().getForecast() != null) {
                        recyclerView.setVisibility(View.VISIBLE);
                        previsaoAdapter.setDados(response.body().getForecast().getPrevisaoDiaria());
                    } else {
                        Toast.makeText(getContext(), "Erro ao buscar dados", Toast.LENGTH_SHORT).show();
                    }
                });
            } catch (IOException e) {
                e.printStackTrace();
                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(getContext(), "Falha na conexão", Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }
}
