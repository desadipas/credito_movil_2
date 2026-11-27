package com.example.nsilva.miapp1.ui;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.BaseActivity;
import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.service.APICallback;
import com.example.nsilva.miapp1.service.BackendExperianEndpoint;

public class AprobacionVacaciones extends BaseActivity {
    public ClaseGlobal G;
    AppDatabas appDatabase;
    RestService restService;
    BackendExperianEndpoint restServiceEx;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;
    private String cTokenGenerado = "";
    LinearLayout llysolicitud;

    private int nCod = 0;
    Spinner spGestion;
    TextView tvUsuario, tvNombres,tvFechaInicio,tvDias,tvFechaFin,tvEstado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aprobacion_vacaciones);
        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGlobales");
        oNegResp = (outNegocio)getIntent().getExtras().getSerializable("DatosSolicitud");

        spGestion = findViewById(R.id.spGestion);
        tvUsuario = findViewById(R.id.tvUsuario);
        tvNombres = findViewById(R.id.tvNombres);
        tvFechaInicio = findViewById(R.id.tvFechaInicio);
        tvDias = findViewById(R.id.tvDias);
        tvFechaFin = findViewById(R.id.tvFechaFin);
        tvEstado = findViewById(R.id.tvEstado);

        tvUsuario.setText( oNegResp.oListaSolicitudesVac.get(0).cUser );
        tvNombres.setText( oNegResp.oListaSolicitudesVac.get(0).cNombres );
        tvFechaInicio.setText( oNegResp.oListaSolicitudesVac.get(0).dFechaIniVac );
        tvDias.setText( String.valueOf( oNegResp.oListaSolicitudesVac.get(0).nDiasVaciones ) );
        tvFechaFin.setText( oNegResp.oListaSolicitudesVac.get(0).dFechaFinVac );
        tvEstado.setText( oNegResp.oListaSolicitudesVac.get(0).cEstado );
        nCod = oNegResp.oListaSolicitudesVac.get(0).nCod;
    }

    public void Registrar(View v){
        final AlertDialog.Builder dialog = new AlertDialog.Builder( this );
        dialog.setTitle("Aviso")
                .setMessage("Desea Registar la Gestión: " + spGestion.getSelectedItem().toString())
                .setPositiveButton("Aceptar", (paramDialogInterface, paramInt) -> {
                   setEnviar();
                })
                .setNegativeButton("Cancelar", (paramDialogInterface, paramInt) -> {
                    return;
                });
        dialog.show();
    }

    public void setEnviar(){
        restService= new RestService();
        CC= new inNegocio();
        appDatabase = AppDatabas.getIntance(this);
        CC.nSolicitud = 121;
        CC.sToken = "";
        CC.sCodUsu = G.sUser.trim();
        CC.nCodRol = spGestion.getSelectedItemPosition() == 0 ? 2 : 99;
        CC.nIdGrupo = nCod;

        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                oNegResp = response;
                Toast.makeText( AprobacionVacaciones.this, response.sRespuesta, Toast.LENGTH_SHORT).show();
                if( response.nResultado == 1 ) {
                    CerrarVentana();
                }
            }

            @Override
            public void onFailure(int errorCode, String errorMessage, outNegocio errorResponse) {
                hideLoading();
                showPopupValidate(errorMessage);
            }
        });
    }

    public void CerrarVentana(){
        this.finish();
    }
}
