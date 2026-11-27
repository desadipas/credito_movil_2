package com.example.nsilva.miapp1;

import android.content.Intent;
import android.graphics.Color;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class PreCalificacionResultado extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pre_calificacion_resultado);

        Intent intent = getIntent();
        String sResp = intent.getStringExtra("sResp");
        String sRespMsg = intent.getStringExtra("sRespMsg");

        TextView TextView9 = (TextView) findViewById(R.id.textView9);
        TextView TextView10 = (TextView) findViewById(R.id.textView10);

        if (sResp.trim().compareTo("0")==0) {
            TextView9.setTextColor(Color.rgb(255,0,0));
            TextView9.setText("RECHAZADO");
            TextView10.setText(sRespMsg);
        }else {
            TextView9.setTextColor(Color.rgb(0,0,255));
            TextView9.setText("APROBADO");
            TextView10.setText(sRespMsg);
        }


    }
}
