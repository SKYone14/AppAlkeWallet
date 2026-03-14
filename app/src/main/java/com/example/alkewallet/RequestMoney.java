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

public class RequestMoney extends AppCompatActivity {

    Button btnIngresarDinero;

    ImageView btnVolverAtras;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_request_money_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnIngresarDinero = findViewById(R.id.btn_ingresar_dinero_request_page);
        btnIngresarDinero.setOnClickListener(view ->{
            Intent intent = new Intent(RequestMoney.this, HomePage.class);
            HomePage.hayTransacciones = true;
            finish();
        });

        btnVolverAtras = findViewById(R.id.btn_volver_atras_request_page);
        btnVolverAtras.setOnClickListener(view ->{
            Intent intent = new Intent(RequestMoney.this, HomePage.class);
            finish();
        });

    }
}