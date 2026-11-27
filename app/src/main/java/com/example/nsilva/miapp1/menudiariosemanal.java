package com.example.nsilva.miapp1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class menudiariosemanal extends AppCompatActivity {
    public ClaseGlobal G;
    public String vDoc;
    public String sProd;
    public int nAmpliado;

    ImageButton cmdDiario;
    ImageButton cmdsemanal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menudiariosemanal);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        vDoc=intent.getStringExtra("vDoc");
        sProd=intent.getStringExtra("sProd");
        nAmpliado=Integer.valueOf(intent.getStringExtra("nAmpliado"));

        cmdDiario = (ImageButton) findViewById(R.id.cmdDiario);
        cmdsemanal = (ImageButton) findViewById(R.id.cmdsemanal);

        cmdDiario.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                Intent intent = new Intent(menudiariosemanal.this, solcredpyme.class);
                intent.putExtra("DatosGloables", G);
                intent.putExtra("sProd", "3");
                intent.putExtra("nAmpliado", "1");
                intent.putExtra("vDoc", vDoc);

                startActivity(intent);

                CierraVentana();

            }
        });

        cmdsemanal.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                Intent intent = new Intent(menudiariosemanal.this, solcredpyme.class);
                intent.putExtra("DatosGloables", G);
                intent.putExtra("sProd", "7");
                intent.putExtra("nAmpliado", "1");
                intent.putExtra("vDoc", vDoc);

                startActivity(intent);

                CierraVentana();
            }
        });

    }

    public void CierraVentana(){
        this.finish();
    }

}
