package com.example.plantilla_banco;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 🔹 CLICK USUARIO
        LinearLayout btnUsuario = findViewById(R.id.btnUsuario);
        btnUsuario.setOnClickListener(v ->
                Toast.makeText(this, "Se mostró usuario", Toast.LENGTH_SHORT).show()
        );

        // 🔹 CLICK HUELLA (opcional)
        LinearLayout btnHuella = findViewById(R.id.btnHuella);
        btnHuella.setOnClickListener(v ->
                Toast.makeText(this, "Se mostró huella", Toast.LENGTH_SHORT).show()
        );

        // 🔹 CLICK PIN (opcional)
        LinearLayout btnPin = findViewById(R.id.btnPin);
        btnPin.setOnClickListener(v ->
                Toast.makeText(this, "Se mostró pin", Toast.LENGTH_SHORT).show()
        );
    }
}
