package com.example.nsilva.miapp1;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.io.IOException;

import retrofit2.Call;
import retrofit2.Callback;

public class registraasignaasesor extends AppCompatActivity {

    TextView txtagecred;
    TextView txtdoc;
    TextView txtcliente;
    TextView txtPrestamo;
    TextView txtdeudavig;
    TextView txtmontoneto;
    TextView txtdistritoneg;
    TextView txtzonaneg;
    TextView txtdistritodom;
    TextView txtzonadom;
    TextView txtasesoractual;
    Spinner cboasesor;
    Spinner cbodesembolsador;

    dAsignaAsesor A;
    public ClaseGlobal G;

    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registraasignaasesor);

        cboasesor=(Spinner) findViewById(R.id.cboasesor);
        cbodesembolsador=(Spinner) findViewById(R.id.cbodesembolsador);
        txtagecred=(TextView) findViewById(R.id.txtagecred);
        txtdoc=(TextView) findViewById(R.id.txtdoc);
        txtcliente=(TextView) findViewById(R.id.txtcliente);
        txtPrestamo=(TextView) findViewById(R.id.txtPrestamo);
        txtdeudavig=(TextView) findViewById(R.id.txtdeudavig);
        txtmontoneto=(TextView) findViewById(R.id.txtmontoneto);
        txtdistritoneg=(TextView) findViewById(R.id.txtdistritoneg);
        txtzonaneg=(TextView) findViewById(R.id.txtzonaneg);
        txtdistritodom=(TextView) findViewById(R.id.txtdistritodom);
        txtzonadom=(TextView) findViewById(R.id.txtzonadom);
        txtasesoractual=(TextView) findViewById(R.id.txtasesoractual);

         A = new dAsignaAsesor();

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        A = (dAsignaAsesor) getIntent().getExtras().getSerializable("AsignaAsesor");


        ArrayAdapter adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, A.ListaAsesores);
        cboasesor.setAdapter(adapter);

        adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, A.ListaDesembolsadores);
        cbodesembolsador.setAdapter(adapter);


        txtagecred.setText(String.valueOf(A.nCodAge) + "-" + String.valueOf(A.nCodCred));
        txtdoc.setText(A.cDoc);
        txtcliente.setText(A.cCliente);
        txtPrestamo.setText(String.valueOf( A.nPrestamo));
        txtdeudavig.setText(String.valueOf( A.nDeudaVigente));
        txtmontoneto.setText(String.valueOf( A.nMontoNeto));
        txtdistritoneg.setText(A.cDistritoNeg);
        txtzonaneg.setText(A.cDistritoNeg);
        txtdistritodom.setText(A.cDistritoDom);
        txtzonadom.setText(A.cZonaDom);
        txtasesoractual.setText(A.cAsesorActual);


    }

    public void CerrarVentana(){
        this.finish();
    }

    public void EnviaData(){

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);


        restService = new RestService();
        CC = new inNegocio();

        CC.sCodUsu = G.sUser;
        CC.nSolicitud = 36;
        CC.sToken = "";
        CC.AsignaAsesor=A;

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;

                S = response.body().sRespuesta;
                oNegResp = response.body();

                if (registraasignaasesor.this.pd != null) {
                    registraasignaasesor.this.pd.dismiss();
                }
                Toast.makeText(registraasignaasesor.this,oNegResp.sRespuesta,Toast.LENGTH_SHORT).show();

                if (oNegResp.nResultado==1){
                    CerrarVentana();
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){
                    Toast.makeText(registraasignaasesor.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(registraasignaasesor.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(registraasignaasesor.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }

                if (registraasignaasesor.this.pd != null) {
                    registraasignaasesor.this.pd.dismiss();
                }
            }
        });

    }

    public void RegistrarAsignacion(View v){


        A.cCodUsuAsesorNuevo=cboasesor.getSelectedItem().toString().trim();
        A.cCodUsuDesemNuevo=cbodesembolsador.getSelectedItem().toString().trim();

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder
                .setTitle("Atencion!!!")
                .setMessage("Se va a Registrar la Asignacion Asesor :" + A.cCodUsuAsesorNuevo + ", Desembolsador : " + A.cCodUsuDesemNuevo + ", Desea Continuar?")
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
