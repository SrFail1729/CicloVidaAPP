package com.example.ciclodevidaapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CicloVidaApp extends AppCompatActivity {
    private static final String TAG = "LOG Pantalla1";
    //Creamos el botón para ir a la segunda activity
    Button btnIrASegunda;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        //Le damos el layaut del botón
        btnIrASegunda = findViewById(R.id.button2);
        //Implementamos la lógica para cambiar de pantalla
        btnIrASegunda.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Cambiamos de pantalla
                Intent intent = new Intent(CicloVidaApp.this, CicloVidaApp2.class);
                startActivity(intent);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Log.v(TAG,"OnCreate");
    }

    @Override
    protected void onStart() { super.onStart();
        Log.v(TAG,"OnStart");
    }
    @Override
    protected void onRestart() { super.onRestart();
        Log.v(TAG,"OnRestart");
    }
    @Override
    protected void onResume() { super.onResume();
        Log.v(TAG,"OnResume");
    }
    @Override
    protected void onPause() { super.onPause();
        Log.v(TAG,"OnPause");
        Toast.makeText(getApplicationContext(), "Esto es un TOAST", Toast.LENGTH_SHORT).show();
    }
    @Override
    protected void onStop() { super.onStop();
        Log.v(TAG,"OnStop");
    }
    @Override
    protected void onDestroy() { super.onDestroy();
        Log.v(TAG,"OnDestroy");
    }
}