package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class score extends AppCompatActivity {
    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;
    public ClaseGlobal G;

    EditText txtdni;
    Button cmdbuscar;
    TextView txtpuntaje;
    TextView txtrecomendacion;
    RecyclerView lstdetalle;
    String sDoc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_score);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        sDoc = (String) getIntent().getExtras().getSerializable("sdoc");

        if(sDoc==null){
            sDoc="";
        }

        txtdni = (EditText)findViewById(R.id.txtdni);
        cmdbuscar = (Button)findViewById(R.id.cmdbuscar);
        txtpuntaje = (TextView)findViewById(R.id.txtpuntaje);
        txtrecomendacion = (TextView)findViewById(R.id.txtrecomendacion);
        lstdetalle = (RecyclerView)findViewById(R.id.lstdetalle);

        if(sDoc.trim().length()>0){
            txtdni.setText(sDoc);
            CargaDatos();
        }

        cmdbuscar.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                if(txtdni.getText().toString().trim().length()!=8){
                    Toast.makeText(score.this,"DNI Incorrecto",Toast.LENGTH_SHORT).show();
                    return;
                }

                CargaDatos();

            }
        });

    }

    public void CargaDatos(){

        restService= new RestService();
        CC= new inNegocio();


        CC.nSolicitud=95;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();
        CC.cDoc=txtdni.getText().toString().trim();

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                if (score.this.pd != null) {
                    score.this.pd.dismiss();
                }

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if (oNegResp.nResultado==1) {

                    if(oNegResp.oScore!=null){

                        txtpuntaje.setText(oNegResp.oScore.cPuntaje);
                        txtrecomendacion.setText(oNegResp.oScore.cRecomendacion);
                        if(txtrecomendacion.getText().toString().trim().compareTo("APROBAR")==0){
                            txtrecomendacion.setTextColor(Color.parseColor("#008f39"));
                        }
                        if(txtrecomendacion.getText().toString().trim().compareTo("A CRITERIO")==0){
                            txtrecomendacion.setTextColor(Color.parseColor("#ffbf00"));
                        }
                        if(txtrecomendacion.getText().toString().trim().compareTo("RECHAZAR")==0){
                            txtrecomendacion.setTextColor(Color.parseColor("#eb0025"));
                        }
                        if(oNegResp.oScore.oScoreDetalle.size()>0){

                            lstdetalle.setHasFixedSize(true);
                            lstdetalle.setLayoutManager(new LinearLayoutManager(score.this));
                            lstdetalle.setAdapter(new clsAdapterListaScore(oNegResp.oScore.oScoreDetalle));

                        }
                    }

                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                if (score.this.pd != null) {
                    score.this.pd.dismiss();
                }


                if (t instanceof IOException){

                    Toast.makeText(score.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(score.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }


}
