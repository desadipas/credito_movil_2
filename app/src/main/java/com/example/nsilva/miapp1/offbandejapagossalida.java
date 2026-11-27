package com.example.nsilva.miapp1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eKardexpago;

import java.util.List;

public class offbandejapagossalida extends AppCompatActivity {
    AppDatabas appDatabase;
    public ClaseGlobal G;
    String sValida;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offbandejapagossalida);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        sValida= G.ValidaUsuarioOffLine("2",this);

        /*
        if (sValida.compareTo("1")!=0 ){
            Toast.makeText(getApplicationContext(), sValida, Toast.LENGTH_LONG).show();
            finish();
        }
        */

        List<eKardexpago> oCatal;

        appDatabase = AppDatabas.getIntance(this);
        oCatal=appDatabase.GetKardexpagoDAO().LIstaPagosPorSalir(G.sUser.toUpperCase());

        RecyclerView ListaData = (RecyclerView) findViewById(R.id.lstPagossalida);
        ListaData.setHasFixedSize(true);
        ListaData.setLayoutManager(new LinearLayoutManager(this));
        ListaData.setAdapter(new clsAdapterOffListaPagosSalidas(oCatal));




    }

    public void VolverAEnviarTodos(View v){

        appDatabase = AppDatabas.getIntance(this);
        appDatabase.GetKardexpagoDAO().VolverAEnviarTodos();

        Toast.makeText(this,"Se volvió a Enviar Los pagos pendientes de salida",Toast.LENGTH_SHORT).show();

    }
}
