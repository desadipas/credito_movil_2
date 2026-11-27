package com.example.nsilva.miapp1;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;

public class AbonaDesembolsador extends AppCompatActivity {

    public ClaseGlobal G;
    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    Spinner cbodesembolsador;
    TextView txttotal;
    TextView txtdisponible;
    Switch swabonar;
    Spinner cboagencias;

    ArrayList<dAbonoDesemb> ListaAbonos;
    public ArrayList<String>  ArrListaAgencias;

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
                        Toast.makeText(AbonaDesembolsador.this,"No tiene Rol Asignado para Esta Opción",Toast.LENGTH_SHORT).show();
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
                    appDatabase = AppDatabas.getIntance(AbonaDesembolsador.this);
                    appDatabase.GetUsuarioDAO().TruncateTable();
                    appDatabase.GetUsuariorolesDAO().TruncateTable();


                    AbonaDesembolsador.this.finish();
                    Toast.makeText(AbonaDesembolsador.this,"Su Usuario está deshabilitado",Toast.LENGTH_SHORT).show();
                    System.exit(0);

                }else{
                    String R;
                    R=G.ValidaUsuarioOffLine("3",AbonaDesembolsador.this);
                    if (R.compareTo("1")!=0){
                        AbonaDesembolsador.this.finish();
                        Toast.makeText(AbonaDesembolsador.this,R,Toast.LENGTH_SHORT).show();
                    }
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    String R;
                    R=G.ValidaUsuarioOffLine("3",AbonaDesembolsador.this);
                    if (R.compareTo("1")!=0){
                        AbonaDesembolsador.this.finish();
                        Toast.makeText(AbonaDesembolsador.this,R,Toast.LENGTH_SHORT).show();
                    }

                    Toast.makeText(AbonaDesembolsador.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(AbonaDesembolsador.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }
    */

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_abona_desembolsador);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        ValidaUsuario("4");

        txttotal=(TextView) findViewById(R.id.txttotal);
        cbodesembolsador=(Spinner) findViewById(R.id.cbodesembolsador);
        cboagencias=(Spinner) findViewById(R.id.cboagencias);
        txtdisponible=(TextView) findViewById(R.id.txtdisponible);
        swabonar=(Switch) findViewById(R.id.swabonar);

        CargaAgencias();

        cbodesembolsador.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                ObtieneSaldoEfectivo();
                CargaBandeja(position);

            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
            }

        });

        cboagencias.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {

                CargaComboDesembolsadores();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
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

                if (AbonaDesembolsador.this.pd != null) {
                    AbonaDesembolsador.this.pd.dismiss();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                if (AbonaDesembolsador.this.pd != null) {
                    AbonaDesembolsador.this.pd.dismiss();
                }

                if (t instanceof IOException){
                    Toast.makeText(AbonaDesembolsador.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(AbonaDesembolsador.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(AbonaDesembolsador.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }

            }

        });

    }


    public void CargaComboDesembolsadores() {

        if (cboagencias.getSelectedItem()==null){
            return;
        }

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        restService = new RestService();
        CC = new inNegocio();

        CC.sCodUsu = G.sUser;
        CC.nSolicitud = 39;
        CC.nCodAge = Integer.valueOf(cboagencias.getSelectedItem().toString().substring(cboagencias.getSelectedItem().toString().length()-10,cboagencias.getSelectedItem().toString().length()).trim());

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;

                S = response.body().sRespuesta;
                oNegResp = response.body();

                if (oNegResp.ListaDesembolsadoresAbonar==null){
                    oNegResp.ListaDesembolsadoresAbonar=new ArrayList<String>();
                }


                ArrayAdapter adapter = new ArrayAdapter<String>(AbonaDesembolsador.this,
                        android.R.layout.simple_spinner_dropdown_item, oNegResp.ListaDesembolsadoresAbonar);
                cbodesembolsador.setAdapter(adapter);


                if (AbonaDesembolsador .this.pd != null) {
                    AbonaDesembolsador.this.pd.dismiss();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){
                    Toast.makeText(AbonaDesembolsador.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(AbonaDesembolsador.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(AbonaDesembolsador.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }
                if (AbonaDesembolsador .this.pd != null) {
                    AbonaDesembolsador.this.pd.dismiss();
                }


            }




        });

    }


    public void CargaBandeja(int position) {

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        restService = new RestService();
        CC = new inNegocio();

        CC.sCodUsu = cbodesembolsador.getItemAtPosition(position).toString().trim();
        CC.nSolicitud = 37;
        CC.nCodAge = Integer.valueOf(G.sCodAge);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;

                S = response.body().sRespuesta;
                oNegResp = response.body();

                if (oNegResp.ListaAbonos==null){
                    oNegResp.ListaAbonos=new ArrayList<dAbonoDesemb>();
                }

                ListaAbonos=oNegResp.ListaAbonos;
                RecyclerView ListaData = (RecyclerView) findViewById(R.id.lstListaabonos);
                ListaData.setHasFixedSize(true);
                ListaData.setLayoutManager(new LinearLayoutManager(AbonaDesembolsador.this));
                ListaData.setAdapter(new clsAdapterlistaabonos(ListaAbonos,txttotal,txtdisponible,swabonar));



                if (AbonaDesembolsador .this.pd != null) {
                    AbonaDesembolsador.this.pd.dismiss();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){
                    Toast.makeText(AbonaDesembolsador.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(AbonaDesembolsador.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(AbonaDesembolsador.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }
                if (AbonaDesembolsador .this.pd != null) {
                    AbonaDesembolsador.this.pd.dismiss();
                }


            }




        });

    }

    public void EnviaData(){

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        int i;
        if(swabonar.isChecked()) {
            for (i = 0; i <= ListaAbonos.size() - 1; i++) {
                ListaAbonos.get(i).nMontoNeto = 0.0;
            }
        }

        restService = new RestService();
        CC = new inNegocio();

        CC.sCodUsu = cbodesembolsador.getSelectedItem().toString().trim();
        CC.nSolicitud = 38;
        CC.sToken = "";
        CC.ListaAbonos=ListaAbonos;

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;

                S = response.body().sRespuesta;
                oNegResp = response.body();

                if (AbonaDesembolsador.this.pd != null) {
                    AbonaDesembolsador.this.pd.dismiss();
                }
                Toast.makeText(AbonaDesembolsador.this,oNegResp.sRespuesta,Toast.LENGTH_SHORT).show();

                if (oNegResp.nResultado==1){
                    CerrarVentana();
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){
                    Toast.makeText(AbonaDesembolsador.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(AbonaDesembolsador.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(AbonaDesembolsador.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }

                if (AbonaDesembolsador.this.pd != null) {
                    AbonaDesembolsador.this.pd.dismiss();
                }
            }
        });

    }

    public void ObtieneSaldoEfectivo(){



        restService = new RestService();
        CC = new inNegocio();

        CC.sCodUsu = cbodesembolsador.getSelectedItem().toString().trim();
        CC.nSolicitud = 98;
        CC.sToken = "";

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;

                S = response.body().sRespuesta;
                oNegResp = response.body();


                if (oNegResp.nResultado==1){
                    DecimalFormat D=new DecimalFormat("###,###.00");
                    txtdisponible.setText(D.format(oNegResp.nDisponible));

                }else{
                    txtdisponible.setText("0.00");
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){
                    Toast.makeText(AbonaDesembolsador.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(AbonaDesembolsador.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }

            }
        });

    }


    public void CerrarVentana(){
        this.finish();
    }

    public void RegistrarAbonos(View v){

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder
                .setTitle("Atencion!!!")
                .setMessage("Se va a Registrar el Abono por la Suma de : " + txttotal.getText().toString().trim() +", Desea Continuar?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {

                        EnviaData();

                    }
                })
                .setNegativeButton("No", null)						//Do nothing on no
                .show();

    }


}
