package com.example.checkin;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.checkin.model.Assento;
import com.google.firebase.auth.FirebaseAuth;

import java.util.ArrayList;
import java.util.List;

public class SelectAssento extends AppCompatActivity {

    private AssentoAdapter adapter;
    private List<Assento> assentos;
    private String data;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_select_assento);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView recyclerView =
                findViewById(R.id.recyclerAssentos);

        recyclerView.setLayoutManager(
                new GridLayoutManager(this, 4)
        );

        assentos = new ArrayList<>();


        for(int i = 1; i <= 10; i++) {

            assentos.add(
                    new Assento(i + "A", false, false, false)
            );

            assentos.add(
                    new Assento("", false, true, false)
            );

            assentos.add(
                    new Assento("", false, true, false)
            );

            if(i == 7) {

                assentos.add(
                        new Assento(
                                i + "B",
                                false,
                                false,
                                true
                        )
                );

            } else {

                assentos.add(
                        new Assento(
                                i + "B",
                                false,
                                false,
                                false
                        )
                );
            }
        }

        data =
                getIntent().getStringExtra("data");

        String uid =
                FirebaseAuth
                        .getInstance()
                        .getCurrentUser()
                        .getUid();

        adapter =
                new AssentoAdapter(
                        this,
                        assentos,
                        uid,
                        data
                );

        recyclerView.setAdapter(adapter);
        carregarAssentos();
    }

    private void carregarAssentos() {

        DatabaseManager databaseManager =
                new DatabaseManager();

        Log.d(
                "DATA",
                "Buscando: " + data
        );

        databaseManager.carregarAssentos(
                data,
                new AssentosCallback() {

                    @Override
                    public void onSuccess(
                            List<Assento> ocupados
                    ) {

                        for(Assento local : assentos) {

                            local.setOcupado(false);
                        }

                        for(Assento ocupado : ocupados) {

                            Log.d(
                                    "ASSENTO",
                                    ocupado.getCodigo() + " -> " + ocupado.isOcupado()
                            );

                            for(Assento local : assentos) {

                                if(
                                        local.getCodigo().equals(
                                                ocupado.getCodigo()
                                        )
                                ) {

                                    local.setOcupado(true);
                                }
                            }
                        }

                        Log.d(
                                "FIREBASE",
                                "Quantidade: " + ocupados.size()
                        );

                        adapter.notifyDataSetChanged();
                    }

                    @Override
                    public void onError(String erro) {

                    }
                });
    }

    @Override
    protected void onResume() {
        super.onResume();

        carregarAssentos();
    }
}