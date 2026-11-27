package com.example.nsilva.miapp1.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import retrofit2.Call;
import retrofit2.Callback;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.BaseActivity;
import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.clsAdapterBandejaAsignar;
import com.example.nsilva.miapp1.dAsignaAsesor;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.service.BackendExperianEndpoint;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AsignarAsesorGrupo extends BaseActivity {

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
    Button btnAsignar;
    TextView tvDni;
    TextView tvNombre;
    TextView tvCredito;
    TextView tvPrestamo;
    TextView tvDeuda;
    TextView tvDistritoNeg;
    TextView tvZonaNeg;
    TextView tvDistritoDom;
    TextView tvZonaDom;
    TextView tvPrecionNeto;
    dAsignaAsesor A;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asignar_asesor_grupo);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGlobales");
        oNegResp = (outNegocio)getIntent().getExtras().getSerializable("DatosSolicitud");

        tvDni = findViewById(R.id.tvDni);
        tvNombre = findViewById(R.id.tvNombre);
        tvCredito = findViewById(R.id.tvCredito);
        tvPrestamo = findViewById(R.id.tvPrestamo);
        tvDeuda = findViewById(R.id.tvDeuda);
        tvDistritoNeg = findViewById(R.id.tvDistritoNeg);
        tvZonaNeg = findViewById(R.id.tvZonaNeg);
        tvDistritoDom = findViewById(R.id.tvDistritoDom);
        tvZonaDom = findViewById(R.id.tvZonaDom);
        tvPrecionNeto = findViewById(R.id.tvPrecionNeto);
        btnAsignar = findViewById(R.id.btnAsignar);
        spAsesor = findViewById(R.id.spAsesor);
        spDesembolsador = findViewById(R.id.spDesembolsador);

        A = new dAsignaAsesor();
        A.nCodCred = oNegResp.oAsigAbonAsesorGrupal.get(0).nCodCred;

        tvDni.setText( oNegResp.oAsigAbonAsesorGrupal.get(0).cDoc );
        tvNombre.setText( oNegResp.oAsigAbonAsesorGrupal.get(0).cCliente );
        tvCredito.setText( String.valueOf(oNegResp.oAsigAbonAsesorGrupal.get(0).nCodCred ));
        tvPrestamo.setText( String.valueOf( oNegResp.oAsigAbonAsesorGrupal.get(0).nPrestamo ) );
        tvDeuda.setText( String.valueOf( oNegResp.oAsigAbonAsesorGrupal.get(0).nDeudaVigente ) );
        tvDistritoNeg.setText( oNegResp.oAsigAbonAsesorGrupal.get(0).cDistritoNeg );
        tvZonaNeg.setText( oNegResp.oAsigAbonAsesorGrupal.get(0).cZonaNeg );
        tvDistritoDom.setText( oNegResp.oAsigAbonAsesorGrupal.get(0).cDistritoDom );
        tvZonaDom.setText( oNegResp.oAsigAbonAsesorGrupal.get(0).cZonaDom );
        tvPrecionNeto.setText( String.valueOf( oNegResp.oAsigAbonAsesorGrupal.get(0).nPrestamoNeto ) );

        CargaBandeja( oNegResp.oAsigAbonAsesorGrupal.get(0).nCodAge );

    }

    public void CargaBandeja( int idAge ) {

        restService = new RestService();
        CC = new inNegocio();

        CC.sCodUsu = G.sUser;
        CC.nSolicitud = 116;
        CC.nCodAge = idAge;
        CC.nIdGrupo = 0;

        showLoading();
        Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                hideLoading();
                oNegResp = response.body();

                if (oNegResp.ListaDesembolsadoresAbonar == null){
                    oNegResp.ListaDesembolsadoresAbonar = new ArrayList<>();
                }
                if (oNegResp.oUsuarios == null){
                    oNegResp.oUsuarios = new ArrayList<>();
                }

                List<String> ArrDpto;
                Integer i;
                ArrDpto = new ArrayList<>();
                for ( i=0;i <= oNegResp.ListaDesembolsadoresAbonar.size()-1; i++){
                    ArrDpto.add( String.format("%1$-100s",oNegResp.ListaDesembolsadoresAbonar.get(i)) + oNegResp.ListaDesembolsadoresAbonar.get(i));
                }
                ArrayAdapter adapter = new ArrayAdapter<>(AsignarAsesorGrupo.this, android.R.layout.simple_spinner_dropdown_item, ArrDpto);
                spDesembolsador.setAdapter(adapter);

                ArrDpto = new ArrayList<>();
                for ( i=0;i <= oNegResp.oUsuarios.size()-1; i++){
                    ArrDpto.add( String.format("%1$-100s",oNegResp.oUsuarios.get(i)) + oNegResp.oUsuarios.get(i));
                }
                ArrayAdapter adapter2 = new ArrayAdapter<>(AsignarAsesorGrupo.this, android.R.layout.simple_spinner_dropdown_item, ArrDpto);
                spAsesor.setAdapter(adapter2);

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                hideLoading();
                if (t instanceof IOException){
                    Toast.makeText(AsignarAsesorGrupo.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(AsignarAsesorGrupo.this,t.getMessage(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(AsignarAsesorGrupo.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }
            }
        });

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
        CC.AsignaAsesor = A;

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;

                S = response.body().sRespuesta;
                oNegResp = response.body();

                if (AsignarAsesorGrupo.this.pd != null) {
                    AsignarAsesorGrupo.this.pd.dismiss();
                }
                Toast.makeText(AsignarAsesorGrupo.this,oNegResp.sRespuesta,Toast.LENGTH_SHORT).show();
                if (oNegResp.nResultado==1){
                    CerrarVentana();
                }
            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){
                    Toast.makeText(AsignarAsesorGrupo.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(AsignarAsesorGrupo.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(AsignarAsesorGrupo.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }

                if (AsignarAsesorGrupo.this.pd != null) {
                    AsignarAsesorGrupo.this.pd.dismiss();
                }
            }
        });

    }

    public void RegistrarAsignacion(View v){

        A.cCodUsuAsesorNuevo = spAsesor.getSelectedItem().toString().substring( spAsesor.getSelectedItem().toString().length()-15 ).trim();
        A.cCodUsuDesemNuevo = spDesembolsador.getSelectedItem().toString().substring( spDesembolsador.getSelectedItem().toString().length()-15 ).trim();

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder
                .setTitle("Atencion!!!")
                .setMessage("Se va a Registrar la Asignacion Asesor : " + A.cCodUsuAsesorNuevo + ", Desembolsador : " + A.cCodUsuDesemNuevo + ", Desea Continuar?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("SI", (dialog, which) -> EnviaData())
                .setNegativeButton("No", null)
                .show();

    }

}
