package com.example.ciclodevidaapp;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CicloVidaApp2 extends AppCompatActivity {
    private static final String TAG = "LOG Pantalla2";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ciclo_vida_app2);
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