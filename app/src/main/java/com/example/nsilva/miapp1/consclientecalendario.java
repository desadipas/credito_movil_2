package com.example.nsilva.miapp1;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class consclientecalendario extends AppCompatActivity {
    public ClaseGlobal G;
    public clsRecord oRecord;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consclientecalendario);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        oRecord = (clsRecord) getIntent().getExtras().getSerializable("record");
        if (oRecord.Calendario.size()>0){

            RecyclerView ListaData = (RecyclerView) findViewById(R.id.lstcalendario);
            ListaData.setHasFixedSize(true);
            ListaData.setLayoutManager(new LinearLayoutManager(consclientecalendario.this));
            ListaData.setAdapter(new clsAdapterCalendario(oRecord.Calendario));

        }




    }
}
