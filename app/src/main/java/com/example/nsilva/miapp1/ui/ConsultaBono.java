package com.example.nsilva.miapp1.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.BaseActivity;
import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.adaptador.clsAdapterConsultaBono;
import com.example.nsilva.miapp1.adaptador.clsAdapterRespuestaTasacion;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsBono;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.service.APICallback;

import java.util.List;

public class ConsultaBono extends BaseActivity {

    public ClaseGlobal G;
    public String vDoc;
    public String sProd;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;

    RecyclerView rvBono;
    Button btnUpdate;
    LinearLayout llyComision;
    TextView tvMontoTotalComision;
    private clsAdapterConsultaBono adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consulta_bono);

        int i;
        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGlobales");
        rvBono = findViewById(R.id.rvBono);
        btnUpdate = findViewById(R.id.btnUpdate);
        llyComision = findViewById(R.id.llyComision);
        tvMontoTotalComision = findViewById(R.id.tvMontoTotalComision);

        adapter= new clsAdapterConsultaBono();
        rvBono.setLayoutManager(new LinearLayoutManager( this ));
        rvBono.setAdapter(adapter);

        btnUpdate.setOnClickListener(v -> {
            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(ConsultaBono.this);
            builder
                    .setTitle("Atencion!!!")
                    .setMessage("Va a Eliminar toda la bandeja para volver a Cargar, si tiene datos que ha registrado SE PERDERAN, Está Seguro que Desea Continuar?")
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setNegativeButton("NO", (dialog, which) -> {
                        return;
                    })
                    .setPositiveButton("SI", (dialog, which) -> {
                        callBonos();
                        return;
                    })
                    .show();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        callBonos();
    }

    private void callBonos() {
        restService= new RestService();
        CC= new inNegocio();
        appDatabase = AppDatabas.getIntance(this);
        CC.nSolicitud = 107;
        CC.sToken = "";
        CC.sCodUsu = G.sUser.trim();
        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                oNegResp = response;
                Toast.makeText( ConsultaBono.this, response.sRespuesta, Toast.LENGTH_SHORT).show();
                if( response.nResultado == 1 ) {
                    cleanData();
                    if( oNegResp.oConsultaBonos != null ){
                        if( oNegResp.oConsultaBonos.size() > 0){
                            setData( oNegResp.oConsultaBonos );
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

    private void cleanData() {
        adapter.setList( null );
        tvMontoTotalComision.setText( "0.00" );
    }

    private void setData( List<clsBono> solicitudesList ){

        adapter.setList( solicitudesList );

        double sumaComision = 0.;

        for (clsBono bono : solicitudesList ){
            sumaComision += bono.nComision;
        }
        tvMontoTotalComision.setText( String.valueOf( sumaComision ) );
    }

}
