package com.example.nsilva.miapp1.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import retrofit2.Call;
import retrofit2.Callback;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.BaseActivity;
import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.dAbonoDesemb;
import com.example.nsilva.miapp1.dAsignaAsesor;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.service.BackendExperianEndpoint;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AbonarCreditoGrupo extends BaseActivity {

    public ClaseGlobal G;
    AppDatabas appDatabase;
    RestService restService;
    BackendExperianEndpoint restServiceEx;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;
    private String cTokenGenerado = "";
    LinearLayout llysolicitud;
    private int nCodCred = 0;
    RecyclerView rvDato;
    Spinner spAsesor;
    Spinner spDesembolsador;
    Button btnAbonar;
    TextView tvDni;
    TextView tvNombre;
    TextView tvCredito;
    TextView tvPrestamo;
    TextView tvDeuda;
    EditText etMontoAbonar;
    TextView tvPrecionNeto;
    dAsignaAsesor A;
    ArrayList<dAbonoDesemb> ListaAbonos;
    private String cDesembolsador = "";
    TextView tvDesembolso;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_abonar_credito_grupo);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGlobales");
        oNegResp = (outNegocio)getIntent().getExtras().getSerializable("DatosSolicitud");
        cDesembolsador = intent.getStringExtra("desembolsa");

        tvDni = findViewById(R.id.tvDni);
        tvNombre = findViewById(R.id.tvNombre);
        tvCredito = findViewById(R.id.tvCredito);
        tvPrestamo = findViewById(R.id.tvPrestamo);
        tvDeuda = findViewById(R.id.tvDeuda);
        tvPrecionNeto = findViewById(R.id.tvPrecionNeto);
        btnAbonar = findViewById(R.id.btnAbonar);
        etMontoAbonar = findViewById(R.id.etMontoAbonar);
        tvDesembolso = findViewById(R.id.tvDesembolso);

        A = new dAsignaAsesor();
        A.nCodCred = oNegResp.oAsigAbonAsesorGrupal.get(0).nCodCred;

        tvDni.setText( oNegResp.oAsigAbonAsesorGrupal.get(0).cDoc );
        tvNombre.setText( oNegResp.oAsigAbonAsesorGrupal.get(0).cCliente );
        tvCredito.setText( String.valueOf(oNegResp.oAsigAbonAsesorGrupal.get(0).nCodCred ));
        tvPrestamo.setText( String.valueOf( oNegResp.oAsigAbonAsesorGrupal.get(0).nPrestamo ) );
        tvDeuda.setText( String.valueOf( oNegResp.oAsigAbonAsesorGrupal.get(0).nDeudaVigente ) );
        tvPrecionNeto.setText( String.valueOf( oNegResp.oAsigAbonAsesorGrupal.get(0).nPrestamoNeto ) );
        tvDesembolso.setText( cDesembolsador.toUpperCase() );
        etMontoAbonar.setText( String.valueOf( oNegResp.oAsigAbonAsesorGrupal.get(0).nPrestamoNeto ) );
        ListaAbonos = new ArrayList<>();
    }

    public void RegistrarAbono(View v){

        if ( !etMontoAbonar.getEditableText().toString().trim().equals("") ) {
            if ( Double.valueOf( etMontoAbonar.getText().toString().trim() ) <= 0 ){
                showPopupValidate("Ingresar el Monto Neto a Abonar mayor a 0.");
                etMontoAbonar.requestFocus();
                return;
            }
        }
        else{
            showPopupValidate("Ingresar el Monto Neto a Abonar.");
            etMontoAbonar.requestFocus();
            return;
        }

        dAbonoDesemb data = new dAbonoDesemb();
        data.nAbonar = 1;
        data.nCodCred = A.nCodCred;
        data.nMontoNeto = Double.parseDouble( etMontoAbonar.getText().toString() );
        ListaAbonos.add( data );

        EnviaData( ListaAbonos );
    }

    public void EnviaData( ArrayList<dAbonoDesemb> data ){

        restService = new RestService();
        CC = new inNegocio();
        CC.sCodUsu = cDesembolsador;
        CC.nSolicitud = 38;
        CC.sToken = "";
        CC.ListaAbonos = data;

        showLoading();
        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                hideLoading();
                String S;

                S = response.body().sRespuesta;
                oNegResp = response.body();
                Toast.makeText(AbonarCreditoGrupo.this,oNegResp.sRespuesta,Toast.LENGTH_SHORT).show();

                if (oNegResp.nResultado==1){
                    CerrarVentana();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                hideLoading();
                if (t instanceof IOException){
                    Toast.makeText(AbonarCreditoGrupo.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(AbonarCreditoGrupo.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(AbonarCreditoGrupo.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

    public void CerrarVentana(){
        this.finish();
    }

}
