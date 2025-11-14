package com.example.tsdmh_7s22_252_p2p2;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class Agregar_colorActivity extends AppCompatActivity {

    private EditText etNombre, etHex;
    private Button btnAgregar, btnCancelar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_agregar_color);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etNombre = findViewById(R.id.et_nombre);
        etHex = findViewById(R.id.et_hex);
        btnAgregar = findViewById(R.id.btn_agregar_color);
        btnCancelar = findViewById(R.id.btn_cancelar);

        btnAgregar.setOnClickListener(v -> agregarColor());
        btnCancelar.setOnClickListener(v -> finish());
    }

    private void agregarColor() {
        String nombre = etNombre.getText().toString().trim();
        String hex = etHex.getText().toString().trim().toUpperCase();

        if (nombre.isEmpty() || hex.isEmpty()) {
            Toast.makeText(this, "Complete ambos campos", Toast.LENGTH_SHORT).show();
            return;
        }{

        if (!hex.matches("^#[0-9A-F]{6}$")) {
            Toast.makeText(this, "Código HEX inválido", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent data = new Intent();
        data.putExtra("nombre", nombre);
        data.putExtra("hex", hex);
        setResult(RESULT_OK, data);
        finish();
    }
}
}