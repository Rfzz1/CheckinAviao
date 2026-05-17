package com.example.checkin;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.checkin.R;
import com.example.checkin.model.Assento;
import com.example.checkin.model.Checkin;

import java.util.List;

public class AssentoAdapter
        extends RecyclerView.Adapter<AssentoAdapter.AssentoViewHolder> {

    private Context context;
    private List<Assento> lista;
    private DatabaseManager databaseManager;
    private String uid;
    private String data;

    public AssentoAdapter(
            Context context,
            List<Assento> lista,
            String uid,
            String data
    ) {

        this.context = context;
        this.lista = lista;

        this.uid = uid;
        this.data = data;

        databaseManager = new DatabaseManager();
    }

    @NonNull
    @Override
    public AssentoViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {

        View view = LayoutInflater
                .from(context)
                .inflate(
                        R.layout.item_assento,
                        parent,
                        false
                );

        return new AssentoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull AssentoViewHolder holder,
            int position
    ) {

        Assento assento = lista.get(position);

        holder.btnAssento.setText(
                assento.getCodigo()
        );

        if(assento.isOcupado()) {

            holder.btnAssento.setEnabled(false);
            holder.btnAssento.setBackgroundColor(
                    Color.RED
            );

        } else if (assento.isSelecionado()) {
            holder.btnAssento.setBackgroundColor(
                    Color.BLUE
            );
        } else {
            holder.btnAssento.setEnabled(true);
            holder.btnAssento.setBackgroundColor(
                    Color.GREEN
            );
        }

        holder.btnAssento.setOnClickListener(v -> {

            if(assento.isEasterEgg()) {

                Toast.makeText(
                        context,
                        "Easter Egg encontrado!",
                        Toast.LENGTH_LONG
                ).show();
            }

            if(!assento.isOcupado()) {

                DatabaseManager databaseManager =
                        new DatabaseManager();

                databaseManager.buscarCheckin(
                        uid,
                        new CheckinCallback() {

                            @Override
                            public void onSuccess(
                                    Checkin checkin
                            ) {

                                Intent intent =
                                        new Intent(
                                                context,
                                                ConfirmarReservaActivity.class
                                        );

                                intent.putExtra(
                                        "nome",
                                        checkin.getNome()
                                );

                                intent.putExtra(
                                        "cpf",
                                        checkin.getCpf()
                                );

                                intent.putExtra(
                                        "origem",
                                        checkin.getOrigem()
                                );

                                intent.putExtra(
                                        "destino",
                                        checkin.getDestino()
                                );

                                intent.putExtra(
                                        "data",
                                        checkin.getData()
                                );

                                intent.putExtra(
                                        "assento",
                                        assento.getCodigo()
                                );

                                context.startActivity(intent);
                            }

                            @Override
                            public void onError(
                                    String erro
                            ) {

                            }
                        });
            }
        });

        if(assento.isVazio()) {

            holder.btnAssento.setVisibility(View.INVISIBLE);

        } else {

            holder.btnAssento.setVisibility(View.VISIBLE);

            holder.btnAssento.setText(
                    assento.getCodigo()
            );
        }
    }

    @Override
    public int getItemCount() {

        return lista.size();
    }

    public static class AssentoViewHolder
            extends RecyclerView.ViewHolder {

        Button btnAssento;

        public AssentoViewHolder(
                @NonNull View itemView
        ) {

            super(itemView);

            btnAssento =
                    itemView.findViewById(
                            R.id.btnAssento
                    );
        }
    }
}