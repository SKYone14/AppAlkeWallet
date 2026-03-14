package com.example.alkewallet;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SendMoney extends AppCompatActivity {

    Button btnEnviarDinero;
    ImageView btnVolverAtras;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_send_money_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnEnviarDinero = findViewById(R.id.btn_enviar_dinero_send_page);
        btnEnviarDinero.setOnClickListener(view ->{
            Intent intent = new Intent(SendMoney.this, HomePage.class);
            HomePage.hayTransacciones = true;
            finish();
        });

        btnVolverAtras = findViewById(R.id.btn_volver_atras_send_page);
        btnVolverAtras.setOnClickListener(view ->{
            Intent intent = new Intent(SendMoney.this, HomePage.class);
            finish();
        });

    }
}