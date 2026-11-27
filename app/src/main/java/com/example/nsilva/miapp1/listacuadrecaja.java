package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class listacuadrecaja extends AppCompatActivity  implements ListView.OnItemClickListener {
    public ClaseGlobal G;
    private ProgressDialog pd = null;

    TaskProgressBar MyProg;

    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listacuadrecaja);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");


        ListView ListaData = (ListView) findViewById(R.id.lstUsu2);
        ListaData.setOnItemClickListener(this);

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        MyProg=new TaskProgressBar();
        MyProg.execute("tarea 1");

    }



    public void LLengaListaUsu(){

        String sCodAge;

        Spinner cboAgencias = (Spinner) findViewById(R.id.spAgencia);

        sCodAge=cboAgencias.getSelectedItem().toString().substring(cboAgencias.getSelectedItem().toString().length()-5,cboAgencias.getSelectedItem().toString().length()).trim();


        ListView ListaData = (ListView) findViewById(R.id.lstUsu2);
        ListaData.setAdapter(new clsAdapterListaCuadreCaja(this,oNegResp.CuadreCajaUsuarios,sCodAge));

    }

    public void LlenaLista(){

        ArrayList<String> lAgencias;
        int i;

        lAgencias=new ArrayList<String>();

        for (i=0;i<=oNegResp.ListaAgencias.size()-1;i++){

            lAgencias.add(String.format("%-100s", oNegResp.ListaAgencias.get(i).cNomAge) + String.valueOf( oNegResp.ListaAgencias.get(i).nCodAge));

        }

        ArrayAdapter<String> dataAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, lAgencias);
        dataAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        Spinner cboAgencias = (Spinner) findViewById(R.id.spAgencia);
        cboAgencias.setAdapter(dataAdapter);

        cboAgencias.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                LLengaListaUsu();
            }

            public void onNothingSelected(AdapterView<?> adapterView) {
                return;
            }
        });

        LLengaListaUsu();

    }

    public void RecuperaData(){

        restService= new RestService();
        CC= new inNegocio();

        CC.nCodAge=1;
        CC.sCodUsu="NSILVA";
        CC.nSolicitud=5;
        CC.sToken="";


        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, Response<outNegocio> response) {
                String S;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                LlenaLista();
                if (listacuadrecaja.this.pd != null) {
                    listacuadrecaja.this.pd.dismiss();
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

        Intent intent = new Intent(this, cuadrecaja.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("cajausuario", oNegResp.CuadreCajaUsuarios.get(i));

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

}
