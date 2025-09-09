package com.example.practica_1;

import static java.lang.Thread.sleep;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Inicio extends AppCompatActivity {

    Button btn1, btn2, btn3;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_inicio);

        btn1 = findViewById(R.id.button);
        btn2 = findViewById(R.id.button2);
        btn3 = findViewById(R.id.calc_btn);

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(Inicio.this, "Hola usuario, estas siendo redirigido al catalogo de plantas", Toast.LENGTH_SHORT).show();
                try {
                    sleep(3000);
                }catch(InterruptedException  e){
                    e.printStackTrace();
                }finally {
                    Intent intent = new Intent(Inicio.this, plantas.class);
                    startActivity(intent);
                    finish();
                }
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {
                    sleep(500);
                }catch(InterruptedException  e){
                    e.printStackTrace();
                }finally {
                    Intent intent = new Intent(Inicio.this, Calculadora.class);
                    startActivity(intent);
                    finish();
                }
            }
        });

        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(Inicio.this, "Ingresando a la calculadora...", Toast.LENGTH_SHORT).show();
                try {
                    sleep(500);
                }catch(InterruptedException  e){
                    e.printStackTrace();
                }finally {
                    Intent intent = new Intent(Inicio.this, Calculadora.class);
                    startActivity(intent);
                    finish();
                }
            }
        });



        }
}
