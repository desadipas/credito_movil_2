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
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;
import com.example.nsilva.miapp1.entidad.eCreditosXDesemb;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class calldesembolsos extends AppCompatActivity {
    AppDatabas appDatabase;
    public ClaseGlobal G;
    List<eCreditosXDesemb> oDesembolsos;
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
        setContentView(R.layout.activity_calldesembolsos);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        sonido();

        cmdatender = (ImageButton)  findViewById(R.id.cmdatender);
        cmdposponer = (ImageButton)  findViewById(R.id.cmdposponer);
        cbotiempo = (Spinner)  findViewById(R.id.cbotiempo);
        txtcliente = (TextView)  findViewById(R.id.txtcliente);
        txtprestamo = (TextView)  findViewById(R.id.txtprestamo);

        Calendar calendar = Calendar.getInstance();
        long nFechaHora;
        nFechaHora=calendar.getTimeInMillis();

        appDatabase = AppDatabas.getIntance(this);
        oDesembolsos=appDatabase.GetCreditosXDesembDAO().ListaClienteXDesembolsarLlamada(nFechaHora);
        oCatalogo=appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(1036,"1036");

        if(oCatalogo.size()==0){
            this.finish();
        }

        sDoc=oDesembolsos.get(0).cDoc;

        int i;
        oTiempos=new ArrayList<String>();
        for(i=0;i<=oCatalogo.size()-1;i++){
            oTiempos.add(oCatalogo.get(i).cDescripcion);
        }

        ArrayAdapter adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, oTiempos);
        cbotiempo.setAdapter(adapter);

        txtcliente.setText(oDesembolsos.get(0).Cliente);
        txtprestamo.setText(String.valueOf(oDesembolsos.get(0).nPrestamo));

        cmdatender.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                LlamaBandejaDesembolsos();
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
                nFechaHora=calendar.getTimeInMillis();
                nFechaHora=nFechaHora+nMinutosAdd*60*1000;
                appDatabase = AppDatabas.getIntance(calldesembolsos.this);
                appDatabase.GetCreditosXDesembDAO().PostPoner(nFechaHora,oDesembolsos.get(0).nCodCred);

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

    public void cerrarventana(){

        this.finish();
    }

    public void LlamaBandejaDesembolsos(){
        Intent intent = new Intent(this, bandejadesembolso.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }
}
