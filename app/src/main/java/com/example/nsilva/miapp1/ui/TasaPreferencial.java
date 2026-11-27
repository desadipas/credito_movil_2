package com.example.nsilva.miapp1.ui;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.BaseActivity;
import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.ListaMora;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.adaptador.clsAdapterExperian;
import com.example.nsilva.miapp1.clsDatosAprobacion;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsTasacionCliente;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.service.APICallback;
import com.example.nsilva.miapp1.service.BackendExperianEndpoint;

public class TasaPreferencial extends BaseActivity {
    Button btnBuscar,btnAceptar,btnCancelar;
    EditText etDni,etTasa;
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
    TextView tvCliente;
    TextView tvPrestamo;
    TextView tvProducto;
    TextView tvCuota;
    TextView tvMontoCuota;
    TextView tvTasa;
    LinearLayout llysolicitud;
    private int nCodCred = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tasa_preferencial);
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGlobales");
        btnBuscar = findViewById(R.id.btnBuscar);
        etDni = findViewById(R.id.etDni);
        tvCliente = findViewById(R.id.tvCliente);
        tvPrestamo= findViewById(R.id.tvPrestamo);
        tvProducto= findViewById(R.id.tvProducto);
        tvCuota= findViewById(R.id.tvCuota);
        tvMontoCuota= findViewById(R.id.tvMontoCuota);
        tvTasa= findViewById(R.id.tvTasa);
        btnAceptar=findViewById(R.id.btnAceptar);
        btnCancelar=findViewById(R.id.btnCancelar);
        etTasa=findViewById(R.id.etTasa);
        llysolicitud=findViewById(R.id.llysolicitud);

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
            llysolicitud.setVisibility(View.GONE);
            etTasa.setText("");
            return;
        }
        if( !validateDocumento() ){
            return;
        }
        if( btnBuscar.getText().toString().trim().equals( "Buscar" ) ){
            btnBuscar.setText("Nuevo");
            etDni.setEnabled( false );
        }
        restService= new RestService();
        CC= new inNegocio();
        appDatabase = AppDatabas.getIntance(this);
        CC.nSolicitud = 108;
        CC.sToken = "";
        CC.sCodUsu = G.sUser.trim();
        CC.cDoc = etDni.getText().toString().trim();
        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                oNegResp = response;

                if( response.nResultado == 1 ) {
                    //cleanData();
                    if( oNegResp.oDatosAprobacion.nCodCred != null ){
                        if( Integer.valueOf( oNegResp.oDatosAprobacion.nCodCred ) > 0 ){
                            Toast.makeText( TasaPreferencial.this, response.sRespuesta, Toast.LENGTH_SHORT).show();
                            setData( oNegResp.oDatosAprobacion );
                        }
                    }
                    else{
                        Toast.makeText( TasaPreferencial.this, "Cliente no Cuenta con Crédito", Toast.LENGTH_SHORT).show();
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

    private void setData(clsDatosAprobacion data) {
        nCodCred = Integer.valueOf(data.nCodCred);
        llysolicitud.setVisibility(View.VISIBLE);
        tvCliente.setText(data.cApeNom);
        tvPrestamo.setText(data.nPrestamo);
        tvProducto.setText(data.cNomProd);
        tvCuota.setText(data.nCuotas);
        tvMontoCuota.setText(data.nMontoPagoUltimo);
        tvTasa.setText(data.Tasa);
        etTasa.setText("");
        etTasa.requestFocus();
    }

    public void Graba(View v){

        if ( etTasa.getText().toString().length() == 0 ) {
            showPopupValidate("Debes ingresar la nueva tasa." );
            etTasa.requestFocus();
            return;
        }

        if ( Double.valueOf(etTasa.getText().toString()) == 0 ) {
            showPopupValidate("Debes ingresar correctamente la nueva tasa." );
            etTasa.requestFocus();
            return;
        }

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(TasaPreferencial.this);
        builder.setTitle("Solicitud");
        builder.setCancelable(true);
        builder.setMessage("Se va a Enviar la Solicitud al Sistema, Está seguro que Desea Continuar?")
                .setPositiveButton(android.R.string.ok, (paramDialogInterface, paramInt) ->{

                    //CerrarVentana();
                    clsTasacionCliente clsTasacionCliente = new clsTasacionCliente();
                    restService= new RestService();
                    CC= new inNegocio();
                    appDatabase = AppDatabas.getIntance(this);
                    CC.nSolicitud = 109;
                    CC.sToken = "";
                    CC.sCodUsu = G.sUser.trim();

                    clsTasacionCliente.nCodTasacion = nCodCred;
                    clsTasacionCliente.nMontoFinal = Double.valueOf( etTasa.getText().toString().trim() );
                    CC.oTasacionRegistro = clsTasacionCliente;

                    showLoading();
                    restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
                        @Override
                        public void onSuccess(outNegocio response) {
                            hideLoading();
                            oNegResp = response;

                            if( response.nResultado == 1 ) {
                                Toast.makeText( TasaPreferencial.this, response.sRespuesta, Toast.LENGTH_SHORT).show();
                                CerrarVentana();
                            }
                        }

                        @Override
                        public void onFailure(int errorCode, String errorMessage, outNegocio errorResponse) {
                            hideLoading();
                            showPopupValidate(errorMessage);
                        }
                    });



                        })
                .setNegativeButton(android.R.string.cancel, (paramDialogInterface, paramInt) -> {
                });
        AlertDialog alert = builder.create();
        alert.show();

    }

    public void Cancelar(View v){
        CerrarVentana();
    }

    public void CerrarVentana(){
        this.finish();
    }

}
