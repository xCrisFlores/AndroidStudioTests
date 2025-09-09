package com.example.practica_1;

import static java.lang.Thread.sleep;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button btn;
    private EditText editText1;
    private EditText editText2;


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

        editText1 = findViewById(R.id.editTextTextEmailAddress);
        editText2 = findViewById(R.id.editTextTextEmailAddress2);

        btn = findViewById(R.id.login_btn);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {
                    Toast.makeText(MainActivity.this, "Hola " + editText1.getText().toString()  +", estas siendo redirigido al inicio", Toast.LENGTH_SHORT).show();
                    sleep(100);
                }catch(InterruptedException  e){
                    e.printStackTrace();
                }finally {
                    Intent intent = new Intent(MainActivity.this, Inicio.class);
                    startActivity(intent);
                    finish();
                }
                /*
               if (editText1.getText().toString().equals("admin") && editText2.getText().toString().equals("test")){
                   try {
                       Toast.makeText(MainActivity.this, "Hola " + editText1.getText().toString()  +", estas siendo redirigido al inicio", Toast.LENGTH_SHORT).show();
                       sleep(100);
                   }catch(InterruptedException  e){
                       e.printStackTrace();
                   }finally {
                       Intent intent = new Intent(MainActivity.this, Inicio.class);
                       startActivity(intent);
                       finish();
                   }
               }else {
                   Toast.makeText(MainActivity.this, editText1.getText().toString()  + " y " + editText2.getText().toString() +",no son la credenciales correctas", Toast.LENGTH_SHORT).show();
               }

                 */
            }
        });

    }
}