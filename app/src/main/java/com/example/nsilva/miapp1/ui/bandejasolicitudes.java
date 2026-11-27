package com.example.nsilva.miapp1.ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.example.nsilva.miapp1.BaseActivity;
import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.adaptador.clsAdapterListaSolicitudes;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsVerificacionCliente;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.model.response.clsConsultaSolicitudes;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.service.APICallback;

import java.util.ArrayList;
import java.util.List;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class bandejasolicitudes extends BaseActivity {
    public ClaseGlobal G;
    public String sTasa;
    public String sPrestamo;
    public String sCuotas;
    public String sFecPriPago;
    public String vDoc;
    public String sProd;
    public String sComentarioExcepcion;
    public int nAmpliado;
    public int nIDGrupo;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;


    RecyclerView rvsolicitudes;
    Button cmdactualizar;
    private clsAdapterListaSolicitudes adapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bandejasolicitudes);
        int i;
        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGlobales");
        rvsolicitudes = findViewById(R.id.rvsolicitudes);
        cmdactualizar = findViewById(R.id.cmdupdate);

        adapter= new clsAdapterListaSolicitudes();
        rvsolicitudes.setLayoutManager(new LinearLayoutManager( this ));
        rvsolicitudes.setAdapter(adapter);
        adapter.setOnSelectSolicitud(new clsAdapterListaSolicitudes.OnSelectSolicitud() {
            @Override
            public void onSelectSolicitud(clsConsultaSolicitudes oData) {
                onClickSelectSolicitud(oData);
            }
        });

        CallSolicitudes();

        cmdactualizar.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(bandejasolicitudes.this);
                builder
                        .setTitle("Atencion!!!")
                        .setMessage("Va a Eliminar toda la bandeja para volver a Cargar, si tiene datos que ha registrado SE PERDERAN, Está Seguro que Desea Continuar?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                return;

                            }
                        })
                        .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                //appDatabase = AppDatabas.getIntance(bandejasolicitudes.this);
                                //appDatabase.GetVerificacionClienteDAO().TruncateTable();
                                CallSolicitudes();
                                return;

                            }
                        })
                        .show();


            }
        });

    }



    private void CallSolicitudes() {
        restService= new RestService();
        CC= new inNegocio();
        //Recupera creditos que ya estan guardados
        appDatabase = AppDatabas.getIntance(this);
        CC.nSolicitud = 101;
        CC.sToken = "";
        CC.sCodUsu = G.sUser.trim();
        //this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);
        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                oNegResp = response;
                Toast.makeText( bandejasolicitudes.this, response.sRespuesta, Toast.LENGTH_SHORT).show();
                if( response.nResultado == 1 ) {
                    //RegistraSolicitudOffLine(true);
                    if( oNegResp.oConsultaSolicitudes != null ){
                        if( oNegResp.oConsultaSolicitudes.size() > 0){
                            setData( oNegResp.oConsultaSolicitudes );
                        }
                    }
                }
            }

            @Override
            public void onFailure(int errorCode, String errorMessage, outNegocio errorResponse) {
                //RegistraSolicitudOffLine(false);
                hideLoading();
                showPopupValidate(errorMessage);
            }
        });

    }

    private void setData( List<clsConsultaSolicitudes> solicitudesList) {
        adapter.setList(solicitudesList);
    }

    private void onClickSelectSolicitud( clsConsultaSolicitudes oData ) {
        outNegocio oInfo = new outNegocio();
        oInfo.oConsultaSolicitudes = new ArrayList<>();
        oInfo.oBandejaVerificacion = new ArrayList<>();
        clsVerificacionCliente oVerificacion = new clsVerificacionCliente();
        int j;
        if( oNegResp.oBandejaVerificacion != null ) if (oNegResp.oBandejaVerificacion.size() > 0)
            for (j = 0; j <= oNegResp.oBandejaVerificacion.size() - 1; j++)
                if (oNegResp.oBandejaVerificacion.get(j).nCodCred == oData.nCodCred)
                    oVerificacion = oNegResp.oBandejaVerificacion.get(j);

        oInfo.oConsultaSolicitudes.add( oData );
        oInfo.oBandejaVerificacion.add( oVerificacion ) ;

        Intent intent = new Intent( this, detallesolicitud.class);
        intent.putExtra("DatosGlobales", G);
        intent.putExtra("DatosSolicitud", oInfo );
        startActivity(intent);
    }


}
