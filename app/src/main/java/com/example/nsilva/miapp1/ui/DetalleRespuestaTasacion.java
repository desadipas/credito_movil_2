package com.example.nsilva.miapp1.ui;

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
import com.example.nsilva.miapp1.entidad.clsTasacionCliente;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.service.APICallback;
import com.example.nsilva.miapp1.solcredpyme;
import com.example.nsilva.miapp1.solcredpymeexcepcion;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class DetalleRespuestaTasacion extends BaseActivity {

    public ClaseGlobal G;
    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;
    Fragment fragment;
    outNegocio oInfo;

    TextView tvPrestamoFinal;
    TextView tvComentario;
    EditText etComentarioCliente;
    RecyclerView rvArticulos;
    Button btnQuiero;
    Button btnNoQuiero;
    TextView tvDoc;
    TextView tvNombres;
    TextView tvMovil;
    TextView tvDireccion;
    TextView tvCorreo;
    TextView tvMotivo;

    private clsAdapterListaArticuloTasacion adapter;
    private clsTasacionCliente clsTasacionCliente;
    private int nCodTasacion = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_respuesta_tasacion);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGlobales");
        oNegResp = (outNegocio)getIntent().getExtras().getSerializable("DatosSolicitud");
        nCodTasacion = oNegResp.oRespuesTasacionClientes.get(0).nCodTasacion;
        oInfo = new outNegocio();
        oInfo = oNegResp;
        tvPrestamoFinal = findViewById( R.id.tvPrestamoFinal );
        tvComentario = findViewById( R.id.tvComentario );
        etComentarioCliente = findViewById( R.id.etComentarioCliente );
        btnQuiero = findViewById( R.id.btnQuiero );
        btnNoQuiero = findViewById( R.id.btnNoQuiero );
        rvArticulos = findViewById( R.id.rvArticulos );
        tvDoc = findViewById( R.id.tvDoc );
        tvNombres = findViewById( R.id.tvNombres );
        tvMovil = findViewById( R.id.tvMovil );
        tvDireccion = findViewById( R.id.tvDireccion );
        tvCorreo = findViewById( R.id.tvCorreo );
        tvMotivo = findViewById( R.id.tvMotivo );

        adapter = new clsAdapterListaArticuloTasacion();
        rvArticulos.setLayoutManager( new LinearLayoutManager(this) );
        rvArticulos.setAdapter(adapter);
        //adapter.setArticuloList( oNegResp. );
        clsTasacionCliente = new clsTasacionCliente();

        setData( oNegResp.oRespuesTasacionClientes.get(0) );
    }

    private void setData( clsTasacionCliente dato ){

        tvDoc.setText( String.valueOf( dato.cDoc ) );
        tvNombres.setText( String.valueOf( dato.cNombresApellidos ) );
        tvMovil.setText( String.valueOf( dato.cMovil ) );
        tvDireccion.setText( String.valueOf( dato.cDireccion ) );
        tvCorreo.setText( String.valueOf( dato.cCorreo ) );
        tvMotivo.setText( String.valueOf( dato.cMotivoEmpeno ) );

        tvPrestamoFinal.setText( String.valueOf( dato.nMontoFinal ) );
        tvComentario.setText( dato.cComentarioTasacion );
        adapter.setArticuloList( dato.oArticulos );
    }

    public void LoQuiero(View v){
        if ( !validate() ) {
            return;
        }

        restService= new RestService();
        CC= new inNegocio();
        appDatabase = AppDatabas.getIntance(this);
        CC.nSolicitud = 104;
        CC.sToken = "";
        CC.sCodUsu = G.sUser.trim();
        CC.nCodMotivoNoDesembolso = 2;
        clsTasacionCliente.nCodTasacion = nCodTasacion;
        clsTasacionCliente.cComentarioTasacion = etComentarioCliente.getText().toString().trim().toUpperCase();
        CC.oTasacionRegistro = clsTasacionCliente;
        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                oNegResp = response;
                Toast.makeText( DetalleRespuestaTasacion.this, response.sRespuesta, Toast.LENGTH_SHORT).show();
                if( response.nResultado == 1 ) {
                    //CerrarVentana();
                    Intent intent = new Intent( DetalleRespuestaTasacion.this, solcredpyme.class);
                    intent.putExtra("DatosGloables", G);
                    intent.putExtra("sProd", "5");
                    intent.putExtra("sPrestamoParam", tvPrestamoFinal.getText().toString().trim());
                    intent.putExtra("sCuotasParam", "1");
                    intent.putExtra("vDoc", tvDoc.getText().toString().trim());
                    intent.putExtra("DatosSolicitud", oInfo );
                    startActivity(intent);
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

    private boolean validate(){
        if ( etComentarioCliente.getText().length() == 0 ) {
            showPopupValidate("Ingresar Motivo del Empeño.");
            etComentarioCliente.requestFocus();
            return false;
        }
        if ( etComentarioCliente.getText().length() < 5 ) {
            showPopupValidate("Ingresar Motivo del Empeño más Detallado.");
            etComentarioCliente.requestFocus();
            return false;
        }
        return true;
    }

    public void NoLoQuiero(View v){
        if ( !validate() ) {
            return;
        }
        restService= new RestService();
        CC= new inNegocio();
        appDatabase = AppDatabas.getIntance(this);
        CC.nSolicitud = 104;
        CC.sToken = "";
        CC.sCodUsu = G.sUser.trim();
        CC.nCodMotivoNoDesembolso = 3;
        clsTasacionCliente.nCodTasacion = nCodTasacion;
        clsTasacionCliente.cComentarioTasacion = etComentarioCliente.getText().toString().trim().toUpperCase();
        CC.oTasacionRegistro = clsTasacionCliente;
        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                oNegResp = response;
                Toast.makeText( DetalleRespuestaTasacion.this, response.sRespuesta, Toast.LENGTH_SHORT).show();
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
