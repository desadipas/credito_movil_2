package com.example.nsilva.miapp1.ui;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import com.example.nsilva.miapp1.BaseActivity;
import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsTasacionCliente;
import com.example.nsilva.miapp1.entidad.eUsuario;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.service.APICallback;
import com.example.nsilva.miapp1.ui.component.DatePickerFragment;

import java.util.ArrayList;
import java.util.List;

public class SolicitudVacaciones extends BaseActivity {

    public ClaseGlobal G;
    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    Button btnFecha;
    TextView tvFechaInicio,tvApellidos,tvNombres;
    EditText edtNroVacaciones;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_solicitud_vacaciones);

        int i;
        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGlobales");
        appDatabase = AppDatabas.getIntance(this);

        btnFecha = findViewById( R.id.btnFecha );
        tvFechaInicio = findViewById( R.id.tvFechaInicio );
        edtNroVacaciones = findViewById(R.id.edtNroVacaciones);
        tvApellidos = findViewById( R.id.tvApellidos );
        tvNombres = findViewById( R.id.tvNombres );

        List<eUsuario> U;
        U = appDatabase.GetUsuarioDAO().LIstaUsuario(G.sUser);
        if ( U.size()>0 ){
            tvNombres.setText( U.get(0).cNombres.toUpperCase() );
        }

        btnFecha.setOnClickListener(v -> {
            DatePickerFragment newFragment = DatePickerFragment.newInstance((datePicker, year, month, day) -> {
                // +1 because January is zero
                final String selectedDate = day + " / " + (month+1) + " / " + year;
                tvFechaInicio.setText(selectedDate);
            });
            newFragment.show( getSupportFragmentManager(), "datePicker");

        });

    }

    public void Registrar(View view){
        if ( !ValidaDatos() ){
            return;
        }
        restService= new RestService();
        CC= new inNegocio();
        //Recupera creditos que ya estan guardados
        appDatabase = AppDatabas.getIntance(this);
        CC.nSolicitud = 119;
        CC.sToken = tvFechaInicio.getText().toString().trim();
        CC.sCodUsu = G.sUser.trim();
        CC.nCodRol = Integer.valueOf( edtNroVacaciones.getText().toString().trim() );

        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                oNegResp = response;
                Toast.makeText( SolicitudVacaciones.this, response.sRespuesta, Toast.LENGTH_SHORT).show();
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

    public Boolean ValidaDatos(){
        if ( tvFechaInicio.getText().length() == 0 ) {
            showPopupValidate("Ingresar la Fecha de Inicio.");
            return  false;
        }
        if ( edtNroVacaciones.getText().length() == 0 ) {
            showPopupValidate("Ingresar el Número de Días.");
            edtNroVacaciones.requestFocus();
            return false;
        }
        if ( Integer.valueOf( edtNroVacaciones.getText().toString().trim() ) < 7 ){
            showPopupValidate("Ingresar el Número de Días Correcto.");
            edtNroVacaciones.setText("7");
            edtNroVacaciones.requestFocus();
            return false;
        }
        return true;
    }

    public void Cancelar( View view ){
        LimpiaPantalla();
        CerrarVentana();
    }

    public void CerrarVentana(){
        this.finish();
    }

    private void LimpiaPantalla() {
        tvFechaInicio.setText("");
        edtNroVacaciones.setText("");
    }
}
