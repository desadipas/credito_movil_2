package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;
import java.util.Date;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GrupoComunalDetalle extends AppCompatActivity implements ListView.OnItemClickListener{
    public ClaseGlobal G;
    public clsGrupoComunal GC;
    public int nTipoAct;
    private ProgressDialog pd = null;
    public int nAmpiacion=0;
    public String sProd="9";
    EditText txtnomgrupo;
    EditText txtnumcuotas;
    Button cmdEditar,cmdactualizar,cmdagregarsocio;
    RecyclerView lstSocios;
    String txtNomGrupoAnt;
    Switch swampliar;
    Switch swspagocatorce;
    TaskProgressBar MyProg;

    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;

    @Override
    protected void onStart() {
        super.onStart();

        CargaData();

    }

    public void RcuperaGrupo(int nIdGrupo){

        restService= new RestService();
        CC= new inNegocio();

        CC.sCodUsu=G.sUser;
        CC.nSolicitud=12;
        CC.sToken="";
        CC.nIdGrupo=nIdGrupo;

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, Response<outNegocio> response) {
                String S;
                S=response.body().sRespuesta;
                oNegResp=response.body();


                if (GrupoComunalDetalle.this.pd != null) {
                    GrupoComunalDetalle.this.pd.dismiss();
                }

                GC=oNegResp.oGrupoComunal;

                EditText Dato = (EditText) findViewById(R.id.txtnomgrupo);

                if (nTipoAct==1) {

                    RecyclerView ListaData = (RecyclerView) findViewById(R.id.lstSocios);
                    ListaData.setHasFixedSize(true);
                    ListaData.setLayoutManager(new LinearLayoutManager(GrupoComunalDetalle.this));
                    if(swampliar.isChecked()){
                        nAmpiacion=1;
                    }else{
                        nAmpiacion=0;
                    }

                    if (swspagocatorce.isChecked()) {
                        ListaData.setAdapter(new clsAdapterListaGruposSocios(GC.ListaSocios,G,nAmpiacion,15));
                    }else{
                        ListaData.setAdapter(new clsAdapterListaGruposSocios(GC.ListaSocios,G,nAmpiacion,9));
                    }


                    Dato.setText(GC.cNombre);
                    HabilitaEdicionPantalla(false);

                    TextView Dato2 = (TextView) findViewById(R.id.textView102);
                    Dato2.setText(String.valueOf( GC.nNumSocios));

                    Dato2 = (TextView) findViewById(R.id.lblestado);
                    Dato2.setText(GC.cNomEstado);

                    Dato2 = (TextView) findViewById(R.id.lblciclo);
                    Dato2.setText(String.valueOf( GC.nNumCiclo));


                }
                else{
                    Dato.setText("");
                    HabilitaEdicionPantalla(true);

                    TextView Dato2 = (TextView) findViewById(R.id.textView102);
                    Dato2.setText("0");

                    Dato2 = (TextView) findViewById(R.id.lblestado);
                    Dato2.setText("");

                    Dato2 = (TextView) findViewById(R.id.lblciclo);
                    Dato2.setText("0");

                }

                Toast.makeText(getApplicationContext(), S, Toast.LENGTH_LONG).show();
                HabilitaEdicionPantalla(false);


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable throwable) {
                String E;
                E=throwable.getMessage();
                Toast.makeText(getApplicationContext(), E, Toast.LENGTH_LONG).show();

                if (GrupoComunalDetalle.this.pd != null) {
                    GrupoComunalDetalle.this.pd.dismiss();
                }

            }

        });



    }

    public void CargaData(){

        txtnomgrupo=findViewById(R.id.txtnomgrupo);
        cmdEditar=findViewById(R.id.cmdEditar);
        cmdactualizar=findViewById(R.id.cmdactualizar);
        cmdagregarsocio=findViewById(R.id.cmdagregarsocio);
        lstSocios=findViewById(R.id.lstSocios);
        swampliar=findViewById(R.id.swampliar);
        swspagocatorce=(Switch) findViewById(R.id.swspagocatorce);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        GC = (clsGrupoComunal)getIntent().getExtras().getSerializable("grupo");
        nTipoAct=(int)getIntent().getExtras().getSerializable("tipoact");
        sProd=(String)getIntent().getExtras().getSerializable("nProd");
        if (GC!=null){
            if (GC.nFormaPago==2){
                swspagocatorce.setChecked(true);
            }else{
                swspagocatorce.setChecked(false);
            }
        }else{
            swspagocatorce.setChecked(false);
        }
        if (GC==null){
            RcuperaGrupo(0);
        }else {
            RcuperaGrupo(GC.nIdGrupo);
        }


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
        setContentView(R.layout.activity_grupo_comunal_detalle);



        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        GC = (clsGrupoComunal)getIntent().getExtras().getSerializable("grupo");
        nTipoAct=(int)getIntent().getExtras().getSerializable("tipoact");

        txtnumcuotas=findViewById(R.id.txtnumcuotas);
        txtnomgrupo=findViewById(R.id.txtnomgrupo);
        cmdEditar=findViewById(R.id.cmdEditar);
        cmdactualizar=findViewById(R.id.cmdactualizar);
        cmdagregarsocio=findViewById(R.id.cmdagregarsocio);
        lstSocios=findViewById(R.id.lstSocios);
        swampliar=findViewById(R.id.swampliar);
        swspagocatorce=(Switch) findViewById(R.id.swspagocatorce);

        if (nTipoAct==0){
            cmdEditar.setText("NUEVO");
            HabilitaEdicionPantalla(false);
        }else{
            HabilitaEdicionPantalla(true);
        }
        //ValidaUsuario("2");

        //CargaData();
    }

    public void HabilitaEdicionPantalla(boolean bHab){



        txtnomgrupo.setEnabled(bHab);
        cmdEditar.setEnabled(!bHab);
        txtnumcuotas.setEnabled(bHab);
        cmdactualizar.setEnabled(bHab);
        cmdagregarsocio.setEnabled(!bHab);
        lstSocios.setEnabled(!bHab);

    }

    public void EditarDatos(View view){

        HabilitaEdicionPantalla(true);
        txtNomGrupoAnt=txtnomgrupo.getText().toString();

    }

    public void ActualizaDataGrupoComunal(View v){

        restService= new RestService();
        CC= new inNegocio();

        CC.sCodUsu=G.sUser;
        CC.nSolicitud=8;
        CC.sToken="";
        CC.oGrupoComunal= new clsGrupoComunal();
        if (nTipoAct==1){
            CC.oGrupoComunal.nIdGrupo=GC.nIdGrupo;
        }
        else{
            CC.oGrupoComunal.nIdGrupo=0;
        }
        CC.oGrupoComunal.cNombre=txtnomgrupo.getText().toString();
        CC.oGrupoComunal.cLugarProxReunion="";
        CC.oGrupoComunal.sCodUsuCob=G.sUser;
        if (swspagocatorce.isChecked()){
            CC.oGrupoComunal.nFormaPago=2;
        }else{
            CC.oGrupoComunal.nFormaPago=1;
        }


        if(!G.isNumeric(txtnumcuotas.getText().toString())){

            Toast.makeText(this,"Numero de Cuotas Incorrecto",Toast.LENGTH_SHORT).show();
            txtnumcuotas.requestFocus();
            return;
        }

        CC.oGrupoComunal.nNumCuotas=Integer.valueOf(txtnumcuotas.getText().toString());


        Date Fecha;
        Fecha=new Date();
        CC.oGrupoComunal.dFechaReunion=Fecha;

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, Response<outNegocio> response) {
                String S;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if (GrupoComunalDetalle.this.pd != null) {
                    GrupoComunalDetalle.this.pd.dismiss();
                }

                GC.nIdGrupo=oNegResp.nResultado;
                if (nTipoAct==0){
                    cmdEditar.setText("EDITAR");
                    nTipoAct=1;
                }
                HabilitaEdicionPantalla(false);

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable throwable) {
                String E;
                E=throwable.getMessage();

            }


        });


    }

    public void ActualizarDatos(View view){
        HabilitaEdicionPantalla(false);
    }

    public void LlamaNuevoSocio(View v){

        /*
        Intent intent = new Intent(this, grucomsocio.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("tipoactSocio", 0);
        intent.putExtra("nidgrupo", GC.nIdGrupo);
        intent.putExtra("listacatalogo", GC.ListaCargosSocios);
        startActivity(intent);
        */

        if(nTipoAct==0){
            Toast.makeText(this,"Debe Crear el Grupo antes de Agregar los Socios",Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(this, solcredpyme.class);
        intent.putExtra("DatosGloables", G);
        if (swspagocatorce.isChecked()) {
            intent.putExtra("sProd", "15");
        }else{
            intent.putExtra("sProd", "9");
        }
        intent.putExtra("nIDGrupo", GC.nIdGrupo);
        intent.putExtra("nAmpliado", "0");
        intent.putExtra("sCuotasParam", txtnumcuotas.getText().toString());
        intent.putExtra("bDatosTemporales", true); // muestra el botón Datos Temporales y la precarga

        startActivity(intent);

    }

    /**
     * Nuevo ciclo: elimina el listado de socios (solo en pantalla),
     * siempre que todos los socios tengan cEstado = CANCELADO o RECHAZADO.
     */
    public void NuevoCiclo(View v){

        if (GC == null || GC.ListaSocios == null || GC.ListaSocios.isEmpty()) {
            Toast.makeText(this, "El grupo no tiene socios", Toast.LENGTH_SHORT).show();
            return;
        }

        for (clsGrupoComunalSocio s : GC.ListaSocios) {
            String estado = s.cEstado == null ? "" : s.cEstado.trim();
            if (!estado.equalsIgnoreCase("CANCELADO") && !estado.equalsIgnoreCase("RECHAZADO")) {
                Toast.makeText(this, "No se puede iniciar un nuevo ciclo: todos los socios deben estar CANCELADOS o RECHAZADOS", Toast.LENGTH_LONG).show();
                return;
            }
        }

        GC.ListaSocios.clear();
        if (lstSocios.getAdapter() != null) {
            lstSocios.getAdapter().notifyDataSetChanged();
        }
        ((TextView) findViewById(R.id.textView102)).setText("0");

        Toast.makeText(this, "Listado de socios eliminado. Nuevo ciclo listo", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

        Intent intent = new Intent(this, grucomsocio.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("socio", GC.ListaSocios.get(i));
        intent.putExtra("tipoactSocio", 1);
        intent.putExtra("listacatalogo", GC.ListaCargosSocios);
        intent.putExtra("nidgrupo", GC.nIdGrupo);
        if (swspagocatorce.isChecked()) {
            intent.putExtra("nProd", "15");
        }else{
            intent.putExtra("nProd", "9");
        }
        startActivity(intent);

    }


    private  class  TaskProgressBar extends AsyncTask<String, Integer, String> {

        @Override
        protected String doInBackground(String... strings) {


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
