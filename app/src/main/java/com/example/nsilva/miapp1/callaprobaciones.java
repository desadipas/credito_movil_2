package com.example.nsilva.miapp1;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eAprobacion;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class callaprobaciones extends AppCompatActivity {
    AppDatabas appDatabase;
    public ClaseGlobal G;
    List<eAprobacion> oAprobacionClientes;
    List<eCatalogocodigos> oCatalogo;
    ArrayList<String> oTiempos;
    ImageButton cmdatender;
    ImageButton cmdposponer;
    Spinner cbotiempo;
    TextView txtcliente;
    TextView txtcategoria;
    TextView txtprestamo;
    String sDoc;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_callaprobaciones);


        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        cmdatender = (ImageButton)  findViewById(R.id.cmdatender);
        cmdposponer = (ImageButton)  findViewById(R.id.cmdposponer);
        cbotiempo = (Spinner)  findViewById(R.id.cbotiempo);
        txtcategoria = (TextView)  findViewById(R.id.txtcategoria);
        txtcliente = (TextView)  findViewById(R.id.txtcliente);
        txtprestamo = (TextView)  findViewById(R.id.txtprestamo);

        Calendar calendar = Calendar.getInstance();
        long nFechaHora;
        nFechaHora=calendar.getTimeInMillis();

        appDatabase = AppDatabas.getIntance(this);
        oAprobacionClientes=appDatabase.GetAprobacionDAO().ListaClienteXAprobarLlamada(nFechaHora);
        oCatalogo=appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(1036,"1036");

        if(oCatalogo.size()==0){
            this.finish();
        }

        sonido();

        sDoc=oAprobacionClientes.get(0).cDoc;

        int i;
        oTiempos=new ArrayList<String>();
        for(i=0;i<=oCatalogo.size()-1;i++){
            oTiempos.add(oCatalogo.get(i).cDescripcion);
        }

        ArrayAdapter adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, oTiempos);
        cbotiempo.setAdapter(adapter);

        txtcliente.setText(oAprobacionClientes.get(0).cCliente);
        txtcategoria.setText(oAprobacionClientes.get(0).cCategoria2);
        txtprestamo.setText(String.valueOf(oAprobacionClientes.get(0).nPrestamo));

        cmdatender.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                LlamaraAprobacion();
            }
        });

        cmdposponer.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                //timer.cancel();

                Calendar calendar = Calendar.getInstance();
                int i;
                int nMinutosAdd;
                i=cbotiempo.getSelectedItemPosition();
                nMinutosAdd = Integer.valueOf(oCatalogo.get(i).cValor);
                long nFechaHora;
                calendar.add(Calendar.MINUTE, nMinutosAdd);
                nFechaHora=calendar.getTimeInMillis();

                //nFechaHora=nFechaHora+(nMinutosAdd*60*1000);
                appDatabase = AppDatabas.getIntance(callaprobaciones.this);
                appDatabase.GetAprobacionDAO().PostPoner(nFechaHora,sDoc);

                SimpleDateFormat F=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
                calendar.setTimeInMillis(nFechaHora);
                String sHora;
                sHora=F.format(calendar.getTime());

                cerrarventana();

            }
        });


    }


    public void sonido(){
        MediaPlayer mp = MediaPlayer.create(this, R.raw.callverif);
        mp.start();

    }

    public void LlamaraAprobacion(){

        Intent intent = new Intent(this, aprobacionnueva.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sdoc", sDoc);

        startActivity(intent);

        this.finish();
    }
    public void cerrarventana(){

        this.finish();
    }


}
