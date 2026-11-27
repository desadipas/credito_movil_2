package com.example.nsilva.miapp1.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import retrofit2.Call;
import retrofit2.Callback;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.BaseActivity;
import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.adaptador.clsAdapterExperian;
import com.example.nsilva.miapp1.adaptador.clsAdapterRespuestaTasacion;
import com.example.nsilva.miapp1.adaptador.clsAdapterSolicitudTasaPreferencial;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsTasaPreferencial;
import com.example.nsilva.miapp1.entidad.clsTasacionCliente;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.service.APICallback;
import com.example.nsilva.miapp1.service.BackendExperianEndpoint;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;

public class BandejaTasaPreferencial extends BaseActivity {

    public ClaseGlobal G;
    AppDatabas appDatabase;
    RestService restService;
    BackendExperianEndpoint restServiceEx;
    inNegocio CC;
    outNegocio oNegResp;
    List<clsTasaPreferencial> preferencialList;
    private ProgressDialog pd = null;
    private String cTokenGenerado = "";
    TextView tvCliente;
    TextView tvPrestamo;
    TextView tvProducto;
    TextView tvCuota;
    TextView tvMontoCuota;
    TextView tvTasa;
    LinearLayout llysolicitud;
    private int nCodCred = 0;
    RecyclerView rvsolicitudes;
    Button cmdactualizar;
    private clsAdapterSolicitudTasaPreferencial adapter;
    EditText etFiltroDoc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bandeja_tasa_preferencial);

        int i;
        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGlobales");
        rvsolicitudes = findViewById(R.id.rvBandejaTasaPre);
        cmdactualizar = findViewById(R.id.cmdupdate);
        etFiltroDoc = findViewById(R.id.etFiltroDoc);

        preferencialList = new ArrayList<>();
        adapter = new clsAdapterSolicitudTasaPreferencial();
        rvsolicitudes.setLayoutManager(new LinearLayoutManager( this ));
        rvsolicitudes.setAdapter(adapter);
        adapter.setOnSelectSolicitud(oData -> onClickSelectSolicitud(oData));

        cmdactualizar.setOnClickListener(v -> {

            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(BandejaTasaPreferencial.this);
            builder
                    .setTitle("Atencion!!!")
                    .setMessage("Va a Eliminar toda la bandeja para volver a Cargar, si tiene datos que ha registrado SE PERDERAN, Está Seguro que Desea Continuar?")
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setNegativeButton("NO", (dialog, which) -> {
                        return;

                    })
                    .setPositiveButton("SI", (dialog, which) -> {
                        CallSolicitudes();
                        return;

                    })
                    .show();
        });

        etFiltroDoc.addTextChangedListener(new TextWatcher() {
            public void afterTextChanged(Editable s) {
                filter( s.toString() );
            }
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
        });

        ValidaUsuario("5");

    }

    @Override
    protected void onResume() {
        super.onResume();
        CallSolicitudes();
    }

    private void CallSolicitudes() {
        restService= new RestService();
        CC= new inNegocio();
        appDatabase = AppDatabas.getIntance(this);
        CC.nSolicitud = 110;
        CC.sToken = "";
        CC.sCodUsu = G.sUser.trim();
        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                oNegResp = response;
                Toast.makeText( BandejaTasaPreferencial.this, response.sRespuesta, Toast.LENGTH_SHORT).show();
                if( response.nResultado == 1 ) {
                    if( oNegResp.oTasaPreferencial != null ){
                        if( oNegResp.oTasaPreferencial.size() > 0){
                            preferencialList = oNegResp.oTasaPreferencial;
                            setData( oNegResp.oTasaPreferencial );
                        }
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

    private void onClickSelectSolicitud( clsTasaPreferencial oData ) {
        outNegocio oInfo = new outNegocio();
        oInfo.oTasaPreferencial = new ArrayList<>();
        oInfo.oTasaPreferencial.add( oData );
        Intent intent = new Intent( this, AprobacionTasaPreferencial.class);
        intent.putExtra("DatosGlobales", G);
        intent.putExtra("DatosSolicitud", oInfo );
        startActivity(intent);
    }

    private void setData( List<clsTasaPreferencial> solicitudesList) {
        adapter.setList( solicitudesList );
    }

    void filter(String text){
        List<clsTasaPreferencial> temp = new ArrayList();
        for(clsTasaPreferencial d: preferencialList){
            if( d.cDni.contains(text)){
                temp.add(d);
            }
        }
        adapter.setList(temp);
    }

    public void ValidaUsuario(String psRol) {
        RestService restService;
        inNegocio CC;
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

}
