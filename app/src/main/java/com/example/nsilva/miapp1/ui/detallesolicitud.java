package com.example.nsilva.miapp1.ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.nsilva.miapp1.BaseActivity;
import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsVerificacionClienteImagenes;
import com.example.nsilva.miapp1.entidad.eVerificacionClienteImagenes;
import com.example.nsilva.miapp1.fragment.fragfotosnegocio;
import com.example.nsilva.miapp1.fragment.fraverifcualitativa;
import com.example.nsilva.miapp1.fragment.fraverifreferencia;
import com.example.nsilva.miapp1.outNegocio;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import java.util.ArrayList;
import java.util.List;

public class detallesolicitud extends BaseActivity {
    public ClaseGlobal G;
    outNegocio oNegResp;
    outNegocio oNegRespTemp;
    Fragment fragment;

    Button cmdverificacion;
    Button cmdreferencias;
    TextView txtdni;
    TextView txtnombres;
    TextView txtproductosol;
    TextView txtmontoaprobado;
    TextView txtcuotaaprobada;
    TextView txtmontooriginal;
    TextView txtcuotaoriginal;
    TextView txtestadosol;
    TextView txtusuario;
    TextView txtcomentariocpd;
    Button cmdnegocio;
    Button cmddomicilio;

    AppDatabas appDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detallesolicitud);
        int i;
        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGlobales");
        oNegResp = (outNegocio)getIntent().getExtras().getSerializable("DatosSolicitud");

        List<eVerificacionClienteImagenes> oListaImagenes;
        if(oNegResp!=null) {
            appDatabase = AppDatabas.getIntance(this);

            clsVerificacionClienteImagenes oImagen;
            oListaImagenes = appDatabase.GetVerificacionClienteImagenesDAO().ListaVerifiacionClienteimagenesTodas(oNegResp.oBandejaVerificacion.get(0).nCodCred);
            if (oNegResp.oBandejaVerificacion != null) {
                oNegResp.oBandejaVerificacion.get(0).oImagenes = new ArrayList<>();
                for (i = 0; i <= oListaImagenes.size() - 1; i++) {
                    oImagen = new clsVerificacionClienteImagenes();
                    oImagen.cTipo = oListaImagenes.get(i).cTipo;
                    oImagen.iImagen = oListaImagenes.get(i).iImagen;
                    oImagen.nCodCred = oListaImagenes.get(i).nCodCred;
                    oImagen.nID = oListaImagenes.get(i).nID;

                    oNegResp.oBandejaVerificacion.get(0).oImagenes.add(oImagen);
                }
            }

        }

        cmdverificacion = findViewById(R.id.cmdverificacion);
        cmdreferencias = findViewById(R.id.cmdreferencias);

        txtdni = findViewById(R.id.txtdni);
        txtnombres = findViewById(R.id.txtnombres);
        txtproductosol = findViewById(R.id.txtproductosol);
        txtmontoaprobado = findViewById(R.id.txtmontoaprobado);
        txtcuotaaprobada = findViewById(R.id.txtcuotaaprobada);
        txtmontooriginal = findViewById(R.id.txtmontooriginal);
        txtcuotaoriginal = findViewById(R.id.txtcuotaoriginal);
        txtestadosol = findViewById(R.id.txtestadosol);
        txtusuario = findViewById(R.id.txtusuario);
        txtcomentariocpd = findViewById(R.id.txtcomentariocpd);
        cmdnegocio = findViewById(R.id.cmdnegocio);
        cmddomicilio = findViewById(R.id.cmddomicilio);

        txtdni.setText( oNegResp.oConsultaSolicitudes.get(0).cDoc );
        txtnombres.setText( oNegResp.oConsultaSolicitudes.get(0).cCliente );
        txtproductosol.setText( oNegResp.oConsultaSolicitudes.get(0).cProd );
        txtmontoaprobado.setText( String.valueOf( oNegResp.oConsultaSolicitudes.get(0).nPrestamo ));
        txtcuotaaprobada.setText( String.valueOf(oNegResp.oConsultaSolicitudes.get(0).nCuotas ));
        txtmontooriginal.setText( String.valueOf( oNegResp.oConsultaSolicitudes.get(0).nPrestamoOrig ));
        txtcuotaoriginal.setText( String.valueOf(oNegResp.oConsultaSolicitudes.get(0).nCuotasOrig ));
        txtestadosol.setText( oNegResp.oConsultaSolicitudes.get(0).cEstado );
        txtusuario.setText( oNegResp.oConsultaSolicitudes.get(0).cUsuOrig );
        txtcomentariocpd.setText( oNegResp.oConsultaSolicitudes.get(0).cComentario );

        cmdverificacion.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {


                changeColorButton( cmdverificacion );
                fragment = new fraverifcualitativa();
                Bundle args = new Bundle();
                args.putInt("ncodcred", 0);
                args.putString("sdoc", "");
                args.putSerializable("claseglobal", G);
                args.putInt("nCSolicitud", 1);
                oNegRespTemp=oNegResp;
                oNegRespTemp.oBandejaVerificacion.get(0).oImagenes=null;
                args.putSerializable("oSolicitud", oNegRespTemp);
                fragment.setArguments(args);
                insertarfragmento();
            }
        });

        cmdreferencias.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                changeColorButton( cmdreferencias );
                fragment = new fraverifreferencia();
                Bundle args = new Bundle();
                args.putInt("ncodcred", 0);
                args.putString("sdoc", "");
                args.putSerializable("claseglobal", G);
                args.putInt("nCSolicitud", 1);
                oNegRespTemp=oNegResp;
                oNegRespTemp.oBandejaVerificacion.get(0).oImagenes=null;

                args.putSerializable("oSolicitud", oNegRespTemp);
                fragment.setArguments(args);
                insertarfragmento();
            }
        });

        cmdnegocio.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                changeColorButton( cmdnegocio );
                fragment = new fragfotosnegocio();
                Bundle args = new Bundle();
                args.putInt("ncodcred", 0);
                args.putSerializable("claseglobal", G);
                args.putInt("nCSolicitud", 1);
                oNegRespTemp=oNegResp;
                oNegRespTemp.oBandejaVerificacion.get(0).oImagenes=null;

                args.putSerializable("oSolicitud", oNegRespTemp);
                args.putString("cTipoImagen", "VEN");
                fragment.setArguments(args);
                insertarfragmento();
            }
        });

        cmddomicilio.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                changeColorButton( cmddomicilio );
                fragment = new fragfotosnegocio();
                Bundle args = new Bundle();
                args.putInt("ncodcred", 0);
                args.putSerializable("claseglobal", G);
                args.putInt("nCSolicitud", 1);
                oNegRespTemp=oNegResp;
                oNegRespTemp.oBandejaVerificacion.get(0).oImagenes=null;
                args.putSerializable("oSolicitud", oNegRespTemp);
                args.putString("cTipoImagen", "VED");
                fragment.setArguments(args);
                insertarfragmento();
            }
        });

    }

    private void changeColorButton(Button button){
        cmddomicilio.setTextColor(Color.BLACK);
        cmdnegocio.setTextColor(Color.BLACK);
        cmdreferencias.setTextColor(Color.BLACK);
        cmdverificacion.setTextColor(Color.BLACK);
        button.setTextColor(getResources().getColor( R.color.colorPrimaryDark ) );
    }

    public void insertarfragmento() {

        if (fragment != null) {
            FragmentTransaction transaction = this.getSupportFragmentManager().beginTransaction();
            transaction.replace(R.id.contenido, fragment);
            transaction.addToBackStack(null);
            transaction.commit();

        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }
}
