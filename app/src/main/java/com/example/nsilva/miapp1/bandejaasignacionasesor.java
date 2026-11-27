package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;

public class bandejaasignacionasesor extends AppCompatActivity {

    public ClaseGlobal G;
    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;
    Spinner cboagencias;
    public ArrayList<String>  ArrListaAgencias;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bandejaasignacionasesor);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        cboagencias=(Spinner) findViewById(R.id.cboagencias);

        ValidaUsuario("4");


        CargaAgencias();

        cboagencias.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {

                CargaBandeja();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
            }

        });
    }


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
                        Toast.makeText(bandejaasignacionasesor.this,"No tiene Rol Asignado para Esta Opción",Toast.LENGTH_SHORT).show();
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

    /*
    public void ValidaUsuario(){
        //Validar online en caso el usuario ya no exista eliminar todas las tablas

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=22;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();


                if (oNegResp.nExisteUsuario==0){
                    AppDatabas appDatabase;
                    appDatabase = AppDatabas.getIntance(bandejaasignacionasesor.this);
                    appDatabase.GetUsuarioDAO().TruncateTable();
                    appDatabase.GetUsuariorolesDAO().TruncateTable();


                    bandejaasignacionasesor.this.finish();
                    Toast.makeText(bandejaasignacionasesor.this,"Su Usuario está deshabilitado",Toast.LENGTH_SHORT).show();
                    System.exit(0);

                }else{
                    String R;
                    R=G.ValidaUsuarioOffLine("3",bandejaasignacionasesor.this);
                    if (R.compareTo("1")!=0){
                        bandejaasignacionasesor.this.finish();
                        Toast.makeText(bandejaasignacionasesor.this,R,Toast.LENGTH_SHORT).show();
                    }
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    String R;
                    R=G.ValidaUsuarioOffLine("3",bandejaasignacionasesor.this);
                    if (R.compareTo("1")!=0){
                        bandejaasignacionasesor.this.finish();
                        Toast.makeText(bandejaasignacionasesor.this,R,Toast.LENGTH_SHORT).show();
                    }

                    Toast.makeText(bandejaasignacionasesor.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(bandejaasignacionasesor.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }
    */

    @Override
    protected void onStart() {
        super.onStart();

        CargaBandeja();
    }

    public void CargaBandeja() {


        if (cboagencias.getSelectedItem()==null){
            return;
        }

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        restService = new RestService();
        CC = new inNegocio();

        CC.sCodUsu = G.sUser;
        CC.nSolicitud = 35;
        CC.nCodAge = Integer.valueOf(cboagencias.getSelectedItem().toString().substring(cboagencias.getSelectedItem().toString().length()-10,cboagencias.getSelectedItem().toString().length()).trim());

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;

                S = response.body().sRespuesta;
                oNegResp = response.body();

                if (oNegResp.ListaCreditosXAsignar==null){
                    oNegResp.ListaCreditosXAsignar=new ArrayList<dAsignaAsesor>();
                }
                RecyclerView ListaData = (RecyclerView) findViewById(R.id.lstbandejaasignar);
                ListaData.setHasFixedSize(true);
                ListaData.setLayoutManager(new LinearLayoutManager(bandejaasignacionasesor.this));
                ListaData.setAdapter(new clsAdapterBandejaAsignar(oNegResp.ListaCreditosXAsignar,bandejaasignacionasesor.this,G));


                if (bandejaasignacionasesor.this.pd != null) {
                    bandejaasignacionasesor.this.pd.dismiss();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                if (bandejaasignacionasesor.this.pd != null) {
                    bandejaasignacionasesor.this.pd.dismiss();
                }

                if (t instanceof IOException){
                    Toast.makeText(bandejaasignacionasesor.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(bandejaasignacionasesor.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(bandejaasignacionasesor.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }

            }




        });

    }

    public void LLenaCombo(){
        ArrayAdapter adapter = new ArrayAdapter<String>(this,android.R.layout.simple_spinner_dropdown_item, ArrListaAgencias);
        cboagencias.setAdapter(adapter);

    }

    public void CargaAgencias() {

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        restService = new RestService();
        CC = new inNegocio();

        CC.sCodUsu = G.sUser;
        CC.nSolicitud = 42;
        CC.nCodAge = Integer.valueOf(G.sCodAge);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;

                S = response.body().sRespuesta;
                oNegResp = response.body();

                int i;
                ArrListaAgencias= new ArrayList<String>();
                for(i=0;i<=oNegResp.ListaAgencias.size()-1;i++){
                    ArrListaAgencias.add(String.format("%-100s", oNegResp.ListaAgencias.get(i).cNomAge) + String.valueOf(oNegResp.ListaAgencias.get(i).nCodAge));
                }

                LLenaCombo();

                if (bandejaasignacionasesor.this.pd != null) {
                    bandejaasignacionasesor.this.pd.dismiss();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                if (bandejaasignacionasesor.this.pd != null) {
                    bandejaasignacionasesor.this.pd.dismiss();
                }

                if (t instanceof IOException){
                    Toast.makeText(bandejaasignacionasesor.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(bandejaasignacionasesor.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(bandejaasignacionasesor.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }

            }

        });

    }

}
