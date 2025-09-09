package com.example.practica_1;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Calculadora extends AppCompatActivity {

    Button btn1,btn2,btn3,btn4;
    EditText editText1, editText2;
    TextView txt1, txt2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.calculadora);

        btn1 = findViewById(R.id.sumabtn);
        btn2 = findViewById(R.id.restabtn);
        btn3 = findViewById(R.id.multbtn);
        btn4 = findViewById(R.id.divbtn);
        editText1 = findViewById(R.id.numero_1);
        editText2 = findViewById(R.id.numero_2);
        txt1 = findViewById(R.id.resultado);
        txt2 = findViewById(R.id.operText);


        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String n1, n2;
                Float resultado;

                txt1.setText("+");
                n1 = editText1.getText().toString();
                n2 = editText2.getText().toString();
                resultado = Float.parseFloat(n1) + Float.parseFloat(n2);
                txt2.setText(resultado.toString());
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String n1, n2;
                Float resultado;

                txt1.setText("-");
                n1 = editText1.getText().toString();
                n2 = editText2.getText().toString();
                resultado = Float.parseFloat(n1) - Float.parseFloat(n2);
                txt2.setText(resultado.toString());
            }
        });

        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String n1, n2;
                Float resultado;

                txt1.setText("*");
                n1 = editText1.getText().toString();
                n2 = editText2.getText().toString();
                resultado = Float.parseFloat(n1) * Float.parseFloat(n2);
                txt2.setText(resultado.toString());
            }
        });

        btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String n1, n2;
                Float resultado;

                txt1.setText("/");
                n1 = editText1.getText().toString();
                n2 = editText2.getText().toString();
                resultado = Float.parseFloat(n1) / Float.parseFloat(n2);
                txt2.setText(resultado.toString());
            }
        });


    }
}
