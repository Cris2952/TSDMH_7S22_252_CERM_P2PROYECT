package com.example.tsdmh_7s22_252_p2p2;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import androidx.constraintlayout.widget.ConstraintLayout;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private Spinner spnColor;
    private Button btnAplicar, btnAgregar;
    private ConstraintLayout mainLayout;

    private ArrayList<String> listaNombres = new ArrayList<>();
    private ArrayList<String> listaHex = new ArrayList<>();

    private final int REQUEST_ADD_COLOR = 1000;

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
        spnColor = findViewById(R.id.spn_color);
        btnAplicar = findViewById(R.id.btn_aplicar);
        btnAgregar = findViewById(R.id.btn_agregar);
        mainLayout = findViewById(R.id.main);

       /* inicializarColores();*/
        cargarSpinner();

        btnAplicar.setOnClickListener(v ->
                {
                    if (spnColor.getSelectedItemPosition()>=0) {
                        aplicarColor();
                    }
                }

        );

        btnAgregar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Agregar_colorActivity.class);
            startActivityForResult(intent, REQUEST_ADD_COLOR);
        });
    }

   /*private void inicializarColores() {
        listaNombres.add("Rojo");
        listaHex.add("#FF0000");

        listaNombres.add("Verde");
        listaHex.add("#00FF00");

        listaNombres.add("Azul");
        listaHex.add("#0000FF");
    }*/

    private void cargarSpinner() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                listaNombres
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnColor.setAdapter(adapter);
    }

    private void aplicarColor() {
        int pos = spnColor.getSelectedItemPosition();
        String hex = listaHex.get(pos);
        mainLayout.setBackgroundColor(Color.parseColor(hex));
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_ADD_COLOR && resultCode == RESULT_OK) {
            String nombre = data.getStringExtra("nombre");
            String hex = data.getStringExtra("hex");

            listaNombres.add(nombre);
            listaHex.add(hex);

            cargarSpinner();
        }
    }

}