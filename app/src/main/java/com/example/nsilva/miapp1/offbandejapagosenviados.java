package com.example.nsilva.miapp1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eKardexpago;

import java.util.List;

public class offbandejapagosenviados extends AppCompatActivity {
    AppDatabas appDatabase;
    public ClaseGlobal G;
    String sValida;

    TextView lblnumpagos;
    TextView lblmontocobrado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offbandejapagosenviados);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        /*
        sValida= G.ValidaUsuarioOffLine("2",this);

        if (sValida.compareTo("1")!=0 ){
            Toast.makeText(getApplicationContext(), sValida, Toast.LENGTH_LONG).show();
            finish();
        }
    */


        lblnumpagos=(TextView) findViewById(R.id.lblnumpagos);
        lblmontocobrado=(TextView) findViewById(R.id.lblmontocobrado);

        List<eKardexpago> oCatal;

        appDatabase = AppDatabas.getIntance(this);
        oCatal=appDatabase.GetKardexpagoDAO().LIstaPagos(G.sUser.toUpperCase());
        lblnumpagos.setText("Numero de Pagos: " + String.valueOf(appDatabase.GetKardexpagoDAO().NumPagosRealizados(G.sUser.toUpperCase())));
        lblmontocobrado.setText("Monto Cobrado: " + String.valueOf(appDatabase.GetKardexpagoDAO().MontoCobrado(G.sUser.toUpperCase())));


        RecyclerView ListaData = (RecyclerView) findViewById(R.id.lstenviados);
        ListaData.setHasFixedSize(true);
        ListaData.setLayoutManager(new LinearLayoutManager(this));
        ListaData.setAdapter(new clsAdapterOffListaPagosSalidas(oCatal));

    }


}
