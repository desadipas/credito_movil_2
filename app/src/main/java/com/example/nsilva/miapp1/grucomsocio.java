package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class grucomsocio extends AppCompatActivity {
    public ClaseGlobal G;
    public clsGrupoComunalSocio SC;
    public int nTipoAct;
    public int nIdGrupo;
    public String sProd;
    public ArrayList<CatalogoCodigos> ListaCatalogo;
    private ProgressDialog pd = null;

    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;



    EditText txtDNINomApe;
    TextView lblapellidos,lblNombres,lblMontoAhorro,lblcredito,lblagencia,lblPrestamo,txtcuotas,txtmontocuota,txtfecvenc,lbldiasatraso;
    Spinner cbocargo;
    Button cmdagregar,cmdsoliditud,cmdactualizaevaluacion,cmdsolcred,cmdbuscar;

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
        setContentView(R.layout.activity_grucomsocio);



        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        SC = (clsGrupoComunalSocio)getIntent().getExtras().getSerializable("socio");
        nTipoAct=(int)getIntent().getExtras().getSerializable("tipoactSocio");
        nIdGrupo=(int)getIntent().getExtras().getSerializable("nidgrupo");
        sProd=(String)getIntent().getExtras().getSerializable("nProd");
        ListaCatalogo = (ArrayList<CatalogoCodigos>) getIntent().getExtras().getSerializable("listacatalogo");

        ArrayList<String> ListaCargos;
        int i;

        ListaCargos=new ArrayList<String>();

        for (i=0;i<=ListaCatalogo.size()-1;i++){

            ListaCargos.add(String.format("%-100s", ListaCatalogo.get(i).cDescripcion) + String.valueOf( ListaCatalogo.get(i).cValor));

        }

        cbocargo=(Spinner) findViewById(R.id.cbocargo);
        ArrayAdapter<String> dataAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item,ListaCargos );
        dataAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        cbocargo.setAdapter(dataAdapter);

        ValidaUsuario("2");


        txtDNINomApe=(EditText) findViewById(R.id.txtDNINomApe);
        lblapellidos=(TextView) findViewById(R.id.lblapellidos);
        lblNombres=(TextView) findViewById(R.id.lblNombres);
        lblMontoAhorro=(TextView) findViewById(R.id.lblMontoAhorro);
        lblcredito=(TextView) findViewById(R.id.lblcredito);
        lblagencia=(TextView) findViewById(R.id.lblagencia);
        lblPrestamo=(TextView) findViewById(R.id.lblPrestamo);
        txtcuotas=(TextView) findViewById(R.id.txtcuotas);
        txtmontocuota=(TextView) findViewById(R.id.txtmontocuota);
        txtfecvenc=(TextView) findViewById(R.id.txtfecvenc);
        lbldiasatraso=(TextView) findViewById(R.id.lbldiasatraso);
        cmdagregar=(Button) findViewById(R.id.cmdagregar);
        cmdsolcred=(Button) findViewById(R.id.cmdsolcred);
        cmdbuscar=(Button) findViewById(R.id.cmdbuscar);


        if (nTipoAct==1){
            txtDNINomApe.setText(SC.cDNI);
            lblapellidos.setText(SC.cApellidos);
            lblNombres.setText(SC.cNombres);
            lblMontoAhorro.setText(String.valueOf( SC.nMontoAhorroProgramado));
            lblcredito.setText(String.valueOf( SC.nCodCred));
            lblagencia.setText(String.valueOf( SC.nCodAge));
            lblPrestamo.setText(String.valueOf( SC.nMontoPrestamo));
            txtcuotas.setText( SC.sCuotas);
            txtmontocuota.setText(String.valueOf( SC.nMontoCuota));
            txtfecvenc.setText(String.valueOf(SC.dFecVenc));
            lbldiasatraso.setText(String.valueOf(SC.nDiasAtraso));

            for (i=0;i<cbocargo.getCount();i++){

                if (cbocargo.getItemAtPosition(i).toString().trim().substring(0,50).compareTo(SC.cNomCargo.trim())==0) {
                    cbocargo.setSelection(i);
                    break;
                }
            }

            HabilitaEdicionPantalla(false);

        }else{
            txtDNINomApe.setText("");
            lblapellidos.setText("");
            lblNombres.setText("");
            lblMontoAhorro.setText("0");
            lblcredito.setText("0");
            lblagencia.setText("0");
            lblPrestamo.setText("0");
            txtcuotas.setText( "0");
            txtmontocuota.setText("0");
            txtfecvenc.setText("");
            lbldiasatraso.setText("0");

            HabilitaEdicionPantalla(true);
        }


    }

    public void HabilitaEdicionPantalla(Boolean pbHab){

        txtDNINomApe.setEnabled(pbHab);
        cmdagregar.setEnabled(pbHab);
        //cmdsolcred.setEnabled(!pbHab);
        cmdbuscar.setEnabled(pbHab);

    }

    public void RegistraSocioenBD(View v){


        restService= new RestService();
        CC= new inNegocio();

        CC.sCodUsu=G.sUser;
        CC.nSolicitud=9;
        CC.sToken="";
        CC.oSocio=new clsGrupoComunalSocio();
        CC.oSocio.nIdGrupo=nIdGrupo;
        CC.oSocio.cDNI=txtDNINomApe.getText().toString();
        CC.oSocio.cCodCargo=cbocargo.getSelectedItem().toString().substring(cbocargo.getSelectedItem().toString().length()-15).trim();

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, Response<outNegocio> response) {
                String S;

                S=response.body().sRespuesta;
                oNegResp=response.body();


                if (grucomsocio.this.pd != null) {
                    grucomsocio.this.pd.dismiss();
                }

                Toast.makeText(getApplicationContext(), S, Toast.LENGTH_LONG).show();
                HabilitaEdicionPantalla(false);

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable throwable) {
                String E;
                E=throwable.getMessage();
                Toast.makeText(getApplicationContext(), E, Toast.LENGTH_LONG).show();

            }


        });




    }

    public void LlamaRegistrarSolicitud(View view){

        Intent intent = new Intent(this, solcredpyme.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("vDoc", SC.cDNI);
        intent.putExtra("sProd", sProd);
        intent.putExtra("nAmpliado", "0");

        startActivity(intent);

    }

    public void BuscarPersona(View v){


        restService= new RestService();
        CC= new inNegocio();

        CC.sCodUsu=G.sUser;
        CC.nSolicitud=10;
        CC.sToken="";
        CC.cDoc=txtDNINomApe.getText().toString();
        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, Response<outNegocio> response) {
                String S;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if (oNegResp.nResultado==1){
                    lblNombres.setText(oNegResp.oSocio.cNombres);
                    lblapellidos.setText(oNegResp.oSocio.cApellidos);
                }else{
                    lblNombres.setText("");
                    lblapellidos.setText("");
                }

                if (grucomsocio.this.pd != null) {
                    grucomsocio.this.pd.dismiss();
                }

                Toast.makeText(getApplicationContext(), S, Toast.LENGTH_LONG).show();


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable throwable) {
                String E;
                E=throwable.getMessage();
                Toast.makeText(getApplicationContext(), E, Toast.LENGTH_LONG).show();

            }


        });

    }

}
