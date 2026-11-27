package com.example.nsilva.miapp1.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.LinearLayout;

import com.example.nsilva.miapp1.BaseActivity;
import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.adaptador.clsAdapterConsultaVacaciones;
import com.example.nsilva.miapp1.adaptador.clsAdapterSolictudVacaciones;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsSolicitudVacaciones;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.service.APICallback;
import com.example.nsilva.miapp1.service.BackendExperianEndpoint;

import java.util.ArrayList;

public class BandejaConsultaVacaciones extends BaseActivity {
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
    private clsAdapterConsultaVacaciones adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bandeja_consulta_vacaciones);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGlobales");
        rvDato = findViewById(R.id.rvSolicitudes);

        adapter = new clsAdapterConsultaVacaciones();
        rvDato.setLayoutManager(new LinearLayoutManager( this ));
        rvDato.setAdapter(adapter);

    }

    private void cargarDatos() {
        restService= new RestService();
        CC= new inNegocio();
        appDatabase = AppDatabas.getIntance(this);
        CC.sToken = "";
        CC.sCodUsu = G.sUser.trim();
        CC.nCodAge = Integer.valueOf( G.sCodAge );
        CC.nSolicitud = 120;
        CC.nCodRol = 2;

        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                if( response.nResultado == 1 ) {
                    Log.i("ConsultaVacaciones",String.valueOf( response.nResultado ));
                    oNegResp = response;
                    if( response.oListaSolicitudesVac != null ) {
                        setData( response.oListaSolicitudesVac );
                    }
                    else{
                        adapter.setList( null );
                    }
                }
            }

            @Override
            public void onFailure(int errorCode, String errorMessage, outNegocio errorResponse) {
                hideLoading();
                showPopupValidate(errorMessage);
            }
        });
    }

    private void setData( ArrayList<clsSolicitudVacaciones> solicitudesList) {
        adapter.setList( solicitudesList );
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarDatos();
    }

}
