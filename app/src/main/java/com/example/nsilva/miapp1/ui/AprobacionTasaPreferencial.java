package com.example.nsilva.miapp1.ui;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.BaseActivity;
import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.adaptador.clsAdapterListaArticuloTasacion;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsTasaPreferencial;
import com.example.nsilva.miapp1.entidad.clsTasacionCliente;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.service.APICallback;
import com.example.nsilva.miapp1.solcredpyme;

public class AprobacionTasaPreferencial extends BaseActivity {
    public ClaseGlobal G;
    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;
    Fragment fragment;
    outNegocio oInfo;

    TextView tvMonto;
    TextView tvTasa;
    Button btnQuiero;
    Button btnNoQuiero;
    TextView tvDoc;
    TextView tvNombres;
    TextView tvProducto;
    TextView tvCuotas;
    TextView tvMontoCuota;
    TextView tvNuevaTasa;

    private clsAdapterListaArticuloTasacion adapter;
    private int nNumSolicitud = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aprobacion_tasa_preferencial);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGlobales");
        oNegResp = (outNegocio)getIntent().getExtras().getSerializable("DatosSolicitud");
        nNumSolicitud = oNegResp.oTasaPreferencial.get(0).nNumSolicitud;
        oInfo = new outNegocio();
        oInfo = oNegResp;

        tvMonto = findViewById( R.id.tvMonto );
         tvTasa = findViewById( R.id.tvTasa );
        btnQuiero = findViewById( R.id.btnQuiero );
        btnNoQuiero = findViewById( R.id.btnNoQuiero );
        tvDoc = findViewById( R.id.tvDoc );
         tvNombres = findViewById( R.id.tvNombres );
         tvProducto = findViewById( R.id.tvProducto );
         tvCuotas = findViewById( R.id.tvCuotas );
         tvMontoCuota = findViewById( R.id.tvMontoCuota );
         tvNuevaTasa = findViewById( R.id.tvNuevaTasa );
        setData( oNegResp.oTasaPreferencial.get(0) );
    }

    private void setData( clsTasaPreferencial dato ){
        tvDoc.setText( String.valueOf( dato.cDni ) );
        tvNombres.setText( String.valueOf( dato.cCliente ) );
        tvMonto.setText( String.valueOf( dato.cMonto ) );
        tvProducto.setText( String.valueOf( dato.cProducto ) );
        tvCuotas.setText( String.valueOf( dato.cCuotas ) );
        tvMontoCuota.setText( String.valueOf( dato.cMontoCuota ) );
        tvNuevaTasa.setText( String.valueOf( dato.cNuevaTasa ) );
        tvTasa.setText( String.valueOf( dato.cTasa ) );
    }

    public void NoLoQuiero(View v){

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Registro");
        builder.setCancelable(true);
        builder.setMessage("Se va a Enviar el Rechazo al Sistema, Está seguro que Desea Continuar?")
                .setPositiveButton(android.R.string.ok, (paramDialogInterface, paramInt) -> envioRegistro(3))
                .setNegativeButton(android.R.string.cancel, (paramDialogInterface, paramInt) -> {
                });
        AlertDialog alert = builder.create();
        alert.show();
    }

    private void envioRegistro(int nRespuesta){
        restService= new RestService();
        CC= new inNegocio();
        appDatabase = AppDatabas.getIntance(this);
        CC.nSolicitud = 111;
        CC.sToken = "";
        CC.sCodUsu = G.sUser.trim();
        CC.nCodcred = nNumSolicitud;
        CC.nCodRol = nRespuesta;

        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                oNegResp = response;
                Toast.makeText( AprobacionTasaPreferencial.this, response.sRespuesta, Toast.LENGTH_SHORT).show();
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

    public void LoQuiero(View v){
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Registro");
        builder.setCancelable(true);
        builder.setMessage("Se va a Enviar la Aprobación al Sistema, Está seguro que Desea Continuar?")
                .setPositiveButton(android.R.string.ok, (paramDialogInterface, paramInt) -> envioRegistro(2))
                .setNegativeButton(android.R.string.cancel, (paramDialogInterface, paramInt) -> {
                });
        AlertDialog alert = builder.create();
        alert.show();
    }

    public void CerrarVentana(){
        this.finish();
    }
}
