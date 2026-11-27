package com.example.nsilva.miapp1.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.nsilva.miapp1.BaseActivity;
import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.Login;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.adaptador.clsAdapterEntidadExperian;
import com.example.nsilva.miapp1.adaptador.clsAdapterExperian;
import com.example.nsilva.miapp1.clsCatalogocodigos;
import com.example.nsilva.miapp1.clsCreditosAAprobar;
import com.example.nsilva.miapp1.clsScore;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.model.response.ResponseExperian;
import com.example.nsilva.miapp1.model.response.ResponseHistorial;
import com.example.nsilva.miapp1.model.response.ResponseToken;
import com.example.nsilva.miapp1.model.response.request.DocumentoClienteRequest;
import com.example.nsilva.miapp1.model.response.request.TokenRequest;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.service.APICallback;
import com.example.nsilva.miapp1.service.APICallbackE;
import com.example.nsilva.miapp1.service.BackendExperianEndpoint;

import java.util.ArrayList;
import java.util.Date;

public class ConsultaDocumento extends BaseActivity {
    Button btnBuscar;
    EditText etDni;
    public ClaseGlobal G;
    AppDatabas appDatabase;
    RestService restService;
    BackendExperianEndpoint restServiceEx;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;
    private String cTokenGenerado = "";
    private RecyclerView rvComportamiento;
    private clsAdapterExperian adapter;
    private RecyclerView rvEntidad;
    private clsAdapterEntidadExperian adapterEntidadExperian;
    String sDoc;
    Boolean bConsultaParam;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consulta_documento);
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGlobales");
        sDoc = (String) getIntent().getExtras().getSerializable("sdoc");
        bConsultaParam = (Boolean) getIntent().getExtras().getSerializable("bConsultaParam");

        btnBuscar = findViewById(R.id.btnBuscar);
        etDni = findViewById(R.id.etDni);
        rvComportamiento = findViewById(R.id.rvComportamiento);
        rvEntidad = findViewById(R.id.rvEntidades);

        adapter = new clsAdapterExperian();
        rvComportamiento.setLayoutManager( new LinearLayoutManager(this) );
        rvComportamiento.setAdapter(adapter);

        adapterEntidadExperian = new clsAdapterEntidadExperian();
        rvEntidad.setLayoutManager( new LinearLayoutManager(this) );
        rvEntidad.setAdapter(adapterEntidadExperian);

        if (bConsultaParam){
            etDni.setText(sDoc);
            btnBuscar.setEnabled(false);
            btnBuscar.performClick();
        }

    }

    public boolean validateDocumento() {
        if ( etDni.getText().toString().length() == 0 ) {
            showPopupValidate("Debes ingresar el documento." );
            etDni.requestFocus();
            return false;
        }
        else if ( etDni.getText().toString().length() < 8) {
            showPopupValidate("El documento debe tener 8 dígitos." );
            etDni.requestFocus();
            return false;
        }
        return true;
    }

    public void BuscarDocumento(View v){

        if( btnBuscar.getText().toString().trim().equals( "Nuevo" ) ){
            btnBuscar.setText("Buscar");
            etDni.setText("");
            etDni.setEnabled( true );
            adapter.setList(null);
            adapterEntidadExperian.setList(null);
            return;
        }
        if( !validateDocumento() ){
            return;
        }
        if( btnBuscar.getText().toString().trim().equals( "Buscar" ) ){
            btnBuscar.setText("Nuevo");
            etDni.setEnabled( false );
        }

        appDatabase = AppDatabas.getIntance( ConsultaDocumento.this );
        TokenRequest request = new TokenRequest();
        request.setUsername( appDatabase.GetVarnegocioDAO().getVarnegocio( 18 ).cCodVal );
        request.setPassword( appDatabase.GetVarnegocioDAO().getVarnegocio( 19 ).cCodVal );


        // obtengo el token
        showLoading();
        BackendExperianEndpoint.get().getToken(new APICallbackE<ResponseToken>() {
            @Override
            public void onSuccess(ResponseToken response) {
                hideLoading();
                cTokenGenerado = response.getAccess_token();
                Date expirationDate = new Date( System.currentTimeMillis() + Long.valueOf( response.getExpires_in() ) * 1000 );
                //showPopupValidate(cTokenGenerado);

                // obtengo el historial
                DocumentoClienteRequest request = new DocumentoClienteRequest();
                request.setcTipoDoc("D");
                request.setcNroDocumento( etDni.getText().toString().trim() );
                showLoading();
                BackendExperianEndpoint.get().getHistory(request, cTokenGenerado, new APICallbackE<ResponseHistorial>() {
                    @Override
                    public void onSuccess(ResponseHistorial response) {
                        hideLoading();
                        //showPopupValidate( response.getRespuesta().getInfBas().getActEco() );
                        saveData( response );
                    }

                    @Override
                    public void onFailure(int errorCode, String errorMessage, ResponseExperian errorResponse) {
                        hideLoading();
                        showPopupValidate(errorMessage);
                    }
                });

            }

            @Override
            public void onFailure(int errorCode, String errorMessage, ResponseExperian errorResponse) {
                hideLoading();
                showPopupValidate(errorMessage);
            }
        }, request );
    }

    private void saveData(ResponseHistorial data){
        restService= new RestService();
        CC= new inNegocio();
        appDatabase = AppDatabas.getIntance(this);
        CC.nSolicitud = 105;
        CC.sToken = "";
        CC.sCodUsu = G.sUser.trim();
        CC.oDataExperian = data;
        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                oNegResp = response;
                //Toast.makeText( DetalleRespuestaTasacion.this, response.sRespuesta, Toast.LENGTH_SHORT).show();
                if( response.nResultado == 1 ) {
                    Log.i("Experian",String.valueOf( response.nResultado ));
                    // Obtener la informacion
                    CC.cDoc = data.getRespuesta().getInfBas().getNDoc();
                    CC.nSolicitud = 106;
                    showLoading();
                    restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
                        @Override
                        public void onSuccess(outNegocio response) {
                            hideLoading();
                            if( response.nResultado == 1 ) {
                                Log.i("Experian2",String.valueOf( response.nResultado ));
                                oNegResp = response;
                                setData( response.oCatalogocodigos_2 );
                                if ( response.oCreditosAAprobar != null ){
                                    if (response.oCreditosAAprobar.size() > 0){
                                        setDataEntidad( response.oCreditosAAprobar );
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

                    //
                }
            }

            @Override
            public void onFailure(int errorCode, String errorMessage, outNegocio errorResponse) {
                hideLoading();
                showPopupValidate(errorMessage);
            }
        });

    }

    private void setData( ArrayList<clsCatalogocodigos> data ){
        adapter.setList( data );
    }

    private void setDataEntidad( ArrayList<clsCreditosAAprobar> data ){
        adapterEntidadExperian.setList( data );
    }

    private void getBD(){
        restService= new RestService();
        CC= new inNegocio();
        appDatabase = AppDatabas.getIntance(this);
        CC.sToken = "";
        CC.sCodUsu = G.sUser.trim();
        CC.cDoc = etDni.getText().toString().trim();
        CC.nSolicitud = 106;
        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                if( response.nResultado == 1 ) {
                    Log.i("Experian2",String.valueOf( response.nResultado ));
                    oNegResp = response;
                    setData( response.oCatalogocodigos_2 );
                    if ( response.oCreditosAAprobar != null ){
                        if (response.oCreditosAAprobar.size() > 0){
                            setDataEntidad( response.oCreditosAAprobar );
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

}
