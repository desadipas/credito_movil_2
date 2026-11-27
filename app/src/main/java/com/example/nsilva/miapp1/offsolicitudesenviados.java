package com.example.nsilva.miapp1;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eSolicitud;

import java.util.List;

public class offsolicitudesenviados extends AppCompatActivity {
    AppDatabas appDatabase;
    public ClaseGlobal G;
    String sValida;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offsolicitudesenviados);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        sValida= G.ValidaUsuarioOffLine("1",this);

        if (sValida.compareTo("1")!=0 ){
            Toast.makeText(getApplicationContext(), sValida, Toast.LENGTH_LONG).show();
            finish();
        }

        List<eSolicitud> oListaSol;
        appDatabase = AppDatabas.getIntance(this);
        oListaSol=appDatabase.GetSolicitudDAO().Listabandejaenviados();

        RecyclerView ListaData = (RecyclerView) findViewById(R.id.lstsolsalida);
        ListaData.setHasFixedSize(true);
        ListaData.setLayoutManager(new LinearLayoutManager(this));
        ListaData.setAdapter(new clsAdapterOffListaSolicitudesSalidas(oListaSol,this,G,true));


    }
}
