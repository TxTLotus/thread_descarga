package com.example.threaddescarga;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button btnIniciarDescarga;
    private ProgressBar progressBarDescarga;
    private TextView tvEstadoDescarga;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private  boolean estado = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        btnIniciarDescarga = findViewById(R.id.btnIniciarDescarga);
        progressBarDescarga = findViewById(R.id.progressBarDescarga);
        tvEstadoDescarga = findViewById(R.id.tvEstadoDescarga);

        btnIniciarDescarga.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (estado) return;
                estado = true;
                progressBarDescarga.setProgress(0);
                tvEstadoDescarga.setText("Iniciando la descarga en breve...");
                Thread thread = new Thread(){
                    @Override
                    public void run() {
                        try {
                            for (int i = 1; 1 <= 100; i++) {
                                Thread.sleep(100);
                                int progress = i;

                                //progressBarDescarga.post(new Runnable() {
                                //@Override
                                //public void run() {
                                //    progressBarDescarga.setProgress(progress);
                                //    tvEstadoDescarga.setText("Descargando... " + progress + "%");
                                //}
                                //});


                                //Enivar actualizacion a la UI con el Handler
                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        progressBarDescarga.setProgress(progress);
                                        tvEstadoDescarga.setText("Descargando... " + progress + "%");
                                    }
                                });
                            }
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    progressBarDescarga.setProgress(100);
                                    estado = false;
                                }
                            });
                            // cuando termina la descarga
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                };
                thread.start();
            }
        });
    }
}