package com.example.nsilva.miapp1;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;
import com.example.nsilva.miapp1.entidad.eVerificacionCliente;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class callverificaciones extends AppCompatActivity {

    AppDatabas appDatabase;
    public ClaseGlobal G;
    int nCodCred;
    TextView txtcliente;
    TextView txtdireccion;
    Spinner cbotiempo;
    ImageButton cmdatender;
    ImageButton cmdposponer;
    List<eVerificacionCliente> oVerificacionCliente;
    List<eCatalogocodigos> oCatalogo;
    ArrayList<String> oTiempos;

    Timer timer;
    TimerTask Mitarea;

    public void IniciarTimer(){


        if(timer != null){
            timer.cancel();
        }
        timer = new Timer();
        Mitarea= new TimerTask() {
            @Override
            public void run() {


                runOnUiThread(new Runnable(){

                    @Override
                    public void run() {

                        try{

                            sonido();

                        } catch (Exception e) {

                            Toast.makeText(callverificaciones.this, e.getMessage(), Toast.LENGTH_LONG).show();
                            Log.e("ERROR", e.getMessage());
                        }


                    }});
            }
        };

        timer.schedule(Mitarea, 1000,8000);

    }


    public void sonido(){
        MediaPlayer mp = MediaPlayer.create(this, R.raw.callverif);
        mp.start();

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_callverificaciones);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        //IniciarTimer();
        sonido();

        cmdatender = (ImageButton)  findViewById(R.id.cmdatender);
        cmdposponer = (ImageButton)  findViewById(R.id.cmdposponer);
        cbotiempo = (Spinner)  findViewById(R.id.cbotiempo);
        txtdireccion = (TextView)  findViewById(R.id.txtdireccion);
        txtcliente = (TextView)  findViewById(R.id.txtcliente);

        Calendar calendar = Calendar.getInstance();
        long nFechaHora;
        nFechaHora=calendar.getTimeInMillis();


        appDatabase = AppDatabas.getIntance(this);
        oVerificacionCliente=appDatabase.GetVerificacionClienteDAO().ListaVerifiacionClienteXVerificarLlamada(nFechaHora);
        oCatalogo=appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(1036,"1036");
        nCodCred=oVerificacionCliente.get(0).nCodCred;

        int i;
        oTiempos=new ArrayList<String>();
        for(i=0;i<=oCatalogo.size()-1;i++){
            oTiempos.add(oCatalogo.get(i).cDescripcion);
        }

        ArrayAdapter adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, oTiempos);
        cbotiempo.setAdapter(adapter);

        txtcliente.setText(oVerificacionCliente.get(0).cCliente);
        txtdireccion.setText(oVerificacionCliente.get(0).cDirecNeg + " / " +oVerificacionCliente.get(0).cReferenciaNeg);

        cmdatender.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                LlamaraAVerificacion();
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
                appDatabase = AppDatabas.getIntance(callverificaciones.this);
                appDatabase.GetVerificacionClienteDAO().PostPoner(nFechaHora,nCodCred);

                SimpleDateFormat F=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
                calendar.setTimeInMillis(nFechaHora);
                String sHora;
                sHora=F.format(calendar.getTime());

                cerrarventana();

            }
        });


    }

    public void cerrarventana(){

        this.finish();
    }

    public void LlamaraAVerificacion(){

        Intent intent = new Intent(this, verificacioncliente.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("ncodcred", nCodCred);
        this.startActivity(intent);

        //timer.cancel();
        this.finish();
    }


}
