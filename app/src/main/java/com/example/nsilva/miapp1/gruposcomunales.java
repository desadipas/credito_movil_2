package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsTasaPreferencial;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class gruposcomunales extends AppCompatActivity  implements ListView.OnItemClickListener{
    public ClaseGlobal G;
    private ProgressDialog pd = null;

    TaskProgressBar MyProg;

    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    EditText etBuscarGrupo;
    //List<clsGrupoComunal> grupoComunalList;
    ArrayList<clsGrupoComunal> temp;

    public void ValidaUsuario(String psRol) {
        AppDatabas appDatabase;
        RestService restService;
        inNegocio CC;

        ProgressDialog pd = null;

        restService = new RestService();
        CC = new inNegocio();

        CC.nSolicitud = 45;
        CC.sToken = G.GetClave();
        CC.sCodUsu = G.GetUser();
        CC.cDoc=psRol;

        Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S = response.body().sRespuesta;
                oNegResp = response.body();
                if (oNegResp.nResultado==0 ){

                    if (oNegResp.sRespuesta.compareTo("0")==0 ) {
                        System.exit(0);
                    }
                    else{
                        finish();
                    }
                }else{

                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException) {


                } else {

                }
            }
        });


    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gruposcomunales);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        ValidaUsuario("2");
        etBuscarGrupo = findViewById(R.id.etBuscarGrupo);
        temp = new ArrayList<>();


        ListView ListaData = (ListView) findViewById(R.id.lstGrupos);
        ListaData.setOnItemClickListener(this);

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        MyProg=new TaskProgressBar();
        MyProg.execute("tarea 1");

        etBuscarGrupo.addTextChangedListener(new TextWatcher() {
            public void afterTextChanged(Editable s) {
                filter( s.toString() );
            }
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
        });
    }

    public void LLenaLista(){


        ListView ListaData = (ListView) findViewById(R.id.lstGrupos);
        ListaData.setAdapter(new clsAdapterListaGruposCom(this,oNegResp.ListaGrupos));

    }

    public void RecuperaData(){

        restService= new RestService();
        CC= new inNegocio();

        CC.sCodUsu=G.sUser;
        CC.nSolicitud=6;
        CC.sToken="";


        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, Response<outNegocio> response) {
                String S;

                S=response.body().sRespuesta;
                oNegResp=response.body();
                //grupoComunalList = oNegResp.ListaGrupos;
                LLenaLista();

                if (gruposcomunales.this.pd != null) {
                    gruposcomunales.this.pd.dismiss();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable throwable) {
                String E;
                E=throwable.getMessage();

            }

        });


    }

    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

        Intent intent = new Intent(this, GrupoComunalDetalle.class);
        //intent.putExtra("grupo", oNegResp.ListaGrupos.get(i));
        intent.putExtra("grupo", oNegResp.ListaGrupos.size() == temp.size() ? temp.get(i) : oNegResp.ListaGrupos.get(i));
        intent.putExtra("DatosGloables", G);
        intent.putExtra("tipoact", 1);
        if (oNegResp.ListaGrupos.size() == temp.size()){
            if (temp.get(i).nFormaPago==2){
                intent.putExtra("nProd","15");
            }else{
                intent.putExtra("nProd","9");
            }
        }else{
            if (oNegResp.ListaGrupos.get(i).nFormaPago==2){
                intent.putExtra("nProd","15");
            }else{
                intent.putExtra("nProd","9");
            }
        }

        startActivity(intent);



    }


    private  class  TaskProgressBar extends AsyncTask<String, Integer, String> {

        @Override
        protected String doInBackground(String... strings) {

            RecuperaData();

            return null;
        }

        @Override
        protected void onPreExecute(){


        }

        @Override
        protected void onPostExecute(String result) {


        }

        @Override
        protected void onProgressUpdate(Integer... values) {

        }

    }

    public void AgregarGrupo(View v){

        Intent intent = new Intent(this, GrupoComunalDetalle.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("tipoact", 0);
        intent.putExtra("nProd", "9");


        startActivity(intent);


    }

    void filter(String text){
        temp = new ArrayList();
        for( clsGrupoComunal d: oNegResp.ListaGrupos ){
            //if( d.cNombre.contains( text ) ){
            if( d.cNombre.toLowerCase().contains( text.toLowerCase() ) ){
                temp.add(d);
            }
        }
        ListView ListaData = findViewById(R.id.lstGrupos);
        ListaData.setAdapter(new clsAdapterListaGruposCom(this,temp));
    }

}
