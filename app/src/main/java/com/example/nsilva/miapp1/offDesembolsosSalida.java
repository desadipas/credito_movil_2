package com.example.nsilva.miapp1;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eCreditosXDesemb;

import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class offDesembolsosSalida extends AppCompatActivity {


    AppDatabas appDatabase;
    public ClaseGlobal G;
    String sValida;
    List<eCreditosXDesemb> oListaSol;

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

                try{
                    appDatabase = AppDatabas.getIntance(getApplicationContext());
                    oListaSol=appDatabase.GetCreditosXDesembDAO().Listabandejasalida();

                    runOnUiThread(new Runnable(){

                        @Override
                        public void run() {

                            RecyclerView ListaData = (RecyclerView) findViewById(R.id.lstsolsalida);
                            ListaData.setHasFixedSize(true);
                            ListaData.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
                            ListaData.setAdapter(new clsAdapterOffListaSolicitudesSalidas(null,getApplicationContext(),G,false,null,oListaSol));


                        }});


                } catch (Exception e) {

                    Toast.makeText(getApplicationContext(), e.getMessage(), Toast.LENGTH_LONG).show();

                }


            }
        };

        //singleshot delay 1000 ms
        timer.schedule(Mitarea, 30000,30000);

    }

    public void ActualizaBandeja(){

        try {

            appDatabase = AppDatabas.getIntance(this);
            oListaSol=appDatabase.GetCreditosXDesembDAO().Listabandejasalida();

            RecyclerView ListaData = (RecyclerView) findViewById(R.id.lstsolsalida);
            ListaData.setHasFixedSize(true);
            ListaData.setLayoutManager(new LinearLayoutManager(this));
            ListaData.setAdapter(new clsAdapterOffListaSolicitudesSalidas(null,this,G,false,null,oListaSol));


        } catch (Exception e) {

            Toast.makeText(getApplicationContext(), e.getMessage(), Toast.LENGTH_LONG).show();

        }


    }



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_off_desembolsos_salida);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        sValida= G.ValidaUsuarioOffLine("-1",this);

        if (sValida.compareTo("1")!=0 ){
            Toast.makeText(getApplicationContext(), sValida, Toast.LENGTH_LONG).show();
            finish();
        }

        ActualizaBandeja();
        IniciarTimer();


    }

    public void ReEnviaData(View v){

        appDatabase = AppDatabas.getIntance(this);
        appDatabase.GetCreditosXDesembDAO().VolverAEnviarTodoLoPendiente();

        ActualizaBandeja();
    }

}
