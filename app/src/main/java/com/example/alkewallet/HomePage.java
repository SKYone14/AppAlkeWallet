package com.example.alkewallet;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HomePage extends AppCompatActivity {


    LinearLayout layTransacciones;
    LinearLayout layEmpty;
    Button btnEnviar;
    Button btnIngresar;
    ImageView btnPerfilHome;
    static boolean hayTransacciones = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        layTransacciones = findViewById(R.id.lay_transacciones_home_page);
        layEmpty = findViewById(R.id.lay_transacciones_home_page_empty);

        btnEnviar = findViewById(R.id.btn_enviar_home_page);
        btnIngresar = findViewById(R.id.btn_ingreso_home_page);

        btnEnviar.setOnClickListener(view -> {
            Intent intent = new Intent(HomePage.this, SendMoney.class);
            startActivity(intent);
        });
        btnIngresar.setOnClickListener(view -> {
            Intent intent = new Intent(HomePage.this, RequestMoney.class);
            startActivity(intent);
        });

        btnPerfilHome = findViewById(R.id.btn_perfil_home_page);
        btnPerfilHome.setOnClickListener(view -> {
            Intent intent = new Intent(HomePage.this, ProfilePage.class);
            startActivity(intent);
        });

        }
        @Override
        protected void onResume() {
            super.onResume();


            if (hayTransacciones) {
                layTransacciones.setVisibility(View.VISIBLE);
                layEmpty.setVisibility(View.GONE);
            } else {
                layTransacciones.setVisibility(View.GONE);
                layEmpty.setVisibility(View.VISIBLE);
            }
        }
    }
