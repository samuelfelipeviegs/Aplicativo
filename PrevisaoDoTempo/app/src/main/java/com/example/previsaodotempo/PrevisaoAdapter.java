package com.example.previsaodotempo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class PrevisaoAdapter extends RecyclerView.Adapter<PrevisaoAdapter.PrevisaoViewHolder> {

    private List<RespostaApi.PrevisaoDiaria> dados;

    public PrevisaoAdapter(List<RespostaApi.PrevisaoDiaria> dados) {
        this.dados = dados;
    }

    public void setDados(List<RespostaApi.PrevisaoDiaria> novosDados) {
        this.dados.clear();
        this.dados.addAll(novosDados);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PrevisaoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item_previsao, parent, false);
        return new PrevisaoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PrevisaoViewHolder holder, int position) {
        holder.bind(dados.get(position));
    }

    @Override
    public int getItemCount() {
        return dados.size();
    }

    static class PrevisaoViewHolder extends RecyclerView.ViewHolder {
        private final TextView textViewData, textViewTemperatura, textViewDescricao;

        public PrevisaoViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewData = itemView.findViewById(R.id.text_view_data);
            textViewTemperatura = itemView.findViewById(R.id.text_view_temperatura);
            textViewDescricao = itemView.findViewById(R.id.text_view_descricao);
        }

        public void bind(RespostaApi.PrevisaoDiaria previsao) {
            textViewData.setText(formatarData(previsao.getData()));
            RespostaApi.Dia dia = previsao.getDia();
            if (dia != null) {
                String tempFormatada = "Máx: " + (int)dia.getTempMaxima() + "°C / Mín: " + (int)dia.getTempMinima() + "°C";
                textViewTemperatura.setText(tempFormatada);
                if (dia.getCondicao() != null) {
                    textViewDescricao.setText(dia.getCondicao().getTexto());
                }
            }
        }

        private String formatarData(String dataString) {
            try {
                SimpleDateFormat formatoOriginal = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                SimpleDateFormat formatoDesejado = new SimpleDateFormat("E, dd/MM", new Locale("pt", "BR"));
                Date data = formatoOriginal.parse(dataString);
                return formatoDesejado.format(data);
            } catch (ParseException e) {
                return dataString;
            }
        }
    }
}
