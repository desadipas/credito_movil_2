package com.example.nsilva.miapp1.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;

import com.example.nsilva.miapp1.BaseActivity;
import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.adaptador.clsAdapterAsigAsesor;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsAsigAbonAsesorGrupal;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.service.APICallback;
import com.example.nsilva.miapp1.service.BackendExperianEndpoint;

import java.util.ArrayList;
import java.util.List;

public class BandejaAsignarAsesorGrupo extends BaseActivity {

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
    Spinner spAgencia;
    Spinner spGrupo;
    private clsAdapterAsigAsesor adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bandeja_asignar_asesor_grupo);
        int i;
        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGlobales");
        spAgencia = findViewById(R.id.spAgencia);
        spGrupo = findViewById(R.id.spGrupo);
        rvDato = findViewById(R.id.rvDato);

        adapter = new clsAdapterAsigAsesor();
        rvDato.setLayoutManager(new LinearLayoutManager( this ));
        rvDato.setAdapter(adapter);
        adapter.setOnSelectItem(oData -> onClickSelectItem(oData));

        // CargaAgencias();

        spAgencia.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                if( position > 0 ){
                    if( spGrupo.getSelectedItem() != null ){
                        int idAge = Integer.valueOf( spAgencia.getSelectedItem().toString().substring( spAgencia.getSelectedItem().toString().length()-10 ).trim() );
                        int idGrupo = Integer.valueOf( spGrupo.getSelectedItem().toString().substring( spGrupo.getSelectedItem().toString().length()-10 ).trim() );
                        CargaDatos(idAge,idGrupo);
                    }
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        spGrupo.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                if( position >= 0 ){
                    if( spAgencia.getSelectedItem() != null ){
                        int idAge = Integer.valueOf( spAgencia.getSelectedItem().toString().substring( spAgencia.getSelectedItem().toString().length()-10 ).trim() );
                        int idGrupo = Integer.valueOf( spGrupo.getSelectedItem().toString().substring( spGrupo.getSelectedItem().toString().length()-10 ).trim() );
                        CargaDatos(idAge,idGrupo);
                    }
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

    }

    private void onClickSelectItem(clsAsigAbonAsesorGrupal oData) {
        outNegocio oInfo = new outNegocio();
        oInfo.oAsigAbonAsesorGrupal = new ArrayList<>();
        oInfo.oAsigAbonAsesorGrupal.add( oData );
        Intent intent = new Intent( this, AsignarAsesorGrupo.class);
        intent.putExtra("DatosGlobales", G);
        intent.putExtra("DatosSolicitud", oInfo );
        startActivity(intent);
    }

    private void CargaAgencias(){
        restService= new RestService();
        CC= new inNegocio();
        appDatabase = AppDatabas.getIntance(this);
        CC.sToken = "";
        CC.sCodUsu = G.sUser.trim();
        CC.nSolicitud = 42;

        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                if( response.nResultado == 1 ) {
                    oNegResp = response;
                    if( response.ListaAgencias != null ) {
                        try{
                            List<String> ArrDpto;
                            Integer i;
                            ArrDpto= new ArrayList<>();

                            for ( i=0;i <= response.ListaAgencias.size()-1; i++){
                                ArrDpto.add( String.format("%1$-100s",response.ListaAgencias.get(i).cNomAge) +
                                        response.ListaAgencias.get(i).nCodAge);
                            }

                            ArrayAdapter adapter = new ArrayAdapter<>(BandejaAsignarAsesorGrupo.this,
                                    android.R.layout.simple_spinner_dropdown_item, ArrDpto);
                            spAgencia.setAdapter(adapter);

                            CargaGrupos();

                        } catch (Exception e) {
                            Log.e("ERROR", e.getMessage());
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

    private void CargaGrupos(){
        restService= new RestService();
        CC= new inNegocio();
        appDatabase = AppDatabas.getIntance(this);
        CC.sToken = "";
        CC.sCodUsu = G.sUser.trim();
        CC.nSolicitud = 115;

        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                if( response.nResultado == 1 ) {
                    oNegResp = response;
                    if( response.oCatalogocodigos_2 != null ) {
                        try{
                            List<String> ArrDpto;
                            Integer i;
                            ArrDpto= new ArrayList<>();
                            for ( i=0;i <= response.oCatalogocodigos_2.size()-1; i++){
                                ArrDpto.add( String.format("%1$-100s",response.oCatalogocodigos_2.get(i).cDescripcion) +
                                        response.oCatalogocodigos_2.get(i).cValor);
                            }

                            ArrayAdapter adapter = new ArrayAdapter<>(BandejaAsignarAsesorGrupo.this,
                                    android.R.layout.simple_spinner_dropdown_item, ArrDpto);
                            spGrupo.setAdapter(adapter);

                        } catch (Exception e) {
                            Log.e("ERROR", e.getMessage());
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

    private void CargaDatos( int idAge, int idGrupo ){
        //showPopupValidate("OKKKKK CARGA-"  + idAge +"/"+ idGrupo );
        restService= new RestService();
        CC= new inNegocio();
        appDatabase = AppDatabas.getIntance(this);
        CC.sToken = "";
        CC.sCodUsu = G.sUser.trim();
        CC.nSolicitud = 116;
        CC.nCodAge = idAge;
        CC.nIdGrupo = idGrupo;

        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                if( response.nResultado == 1 ) {
                    oNegResp = response;
                    if( response.oAsigAbonAsesorGrupal != null ) {
                        setData( response.oAsigAbonAsesorGrupal );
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

    private void setData( ArrayList<clsAsigAbonAsesorGrupal> data ){
        adapter.setList( data );
    }

    @Override
    protected void onResume(){
        super.onResume();
        CargaAgencias();
    }
}
