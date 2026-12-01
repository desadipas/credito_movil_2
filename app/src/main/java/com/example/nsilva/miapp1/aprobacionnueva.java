package com.example.nsilva.miapp1;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eAprobacion;
import com.example.nsilva.miapp1.entidad.eNegocio;
import com.example.nsilva.miapp1.entidad.fraaprobacion;
import com.example.nsilva.miapp1.fragment.fradatoscliente;
import com.example.nsilva.miapp1.fragment.frafotosaprobacion;
import com.example.nsilva.miapp1.fragment.frarecordcliente;
import com.example.nsilva.miapp1.fragment.frasbs;
import com.example.nsilva.miapp1.fragment.frasbsdet;

import java.util.List;

public class aprobacionnueva extends AppCompatActivity {
    AppDatabas appDatabase;
    public ClaseGlobal G;

    String sDoc;
    Button cmdcliente;
    Button cmdfotos;
    Button cmdrecord;
    Button cmdsbs;
    Button cmdsbsdetalle;
    Button cmdaprobacion;
    Button cmdevaluacion;
    TextView txttipocredito;
    Fragment fragment;
    List<eAprobacion> oListaAprobacion;
    outNegocio oNegResp;
    int idSpinnerGrupo = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aprobacionnueva);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        sDoc = (String) getIntent().getExtras().getSerializable("sdoc");
        oNegResp = (outNegocio)getIntent().getExtras().getSerializable("DatosSolicitud");
        idSpinnerGrupo = (int) getIntent().getExtras().getSerializable("nIdGrupo");

        appDatabase = AppDatabas.getIntance(this);
        oListaAprobacion=appDatabase.GetAprobacionDAO().ListaAprobacionesXDoc(sDoc);

        oListaAprobacion.get(0).nEstado=1;
        appDatabase.GetAprobacionDAO().LimpiaAtendidos();
        appDatabase.GetAprobacionDAO().update(oListaAprobacion.get(0));


        cmdcliente = (Button)  findViewById(R.id.cmdcliente);
        cmdfotos = (Button)  findViewById(R.id.cmdfotos);
        cmdrecord = (Button)  findViewById(R.id.cmdrecord);
        cmdsbs = (Button)  findViewById(R.id.cmdsbs);
        cmdsbsdetalle = (Button)  findViewById(R.id.cmdsbsdetalle);
        cmdaprobacion = (Button)  findViewById(R.id.cmdaprobacion);
        cmdevaluacion = (Button)  findViewById(R.id.cmdevaluacion);
        txttipocredito = (TextView)  findViewById(R.id.txttipocredito);

        txttipocredito.setText(oListaAprobacion.get(0).cTipoAprobacion);
        
        cmdcliente.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                fragment = new fradatoscliente();
                Bundle args = new Bundle();
                args.putString("sdoc", sDoc);
                args.putSerializable("claseglobal", G);
                fragment.setArguments(args);
                insertarfragmento();


            }
        });

        cmdfotos.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                fragment = new frafotosaprobacion();
                Bundle args = new Bundle();
                args.putString("sdoc", sDoc);
                args.putSerializable("claseglobal", G);
                fragment.setArguments(args);
                insertarfragmento();


            }
        });

        cmdrecord.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                fragment = new frarecordcliente();
                Bundle args = new Bundle();
                args.putString("sdoc", sDoc);
                args.putSerializable("claseglobal", G);
                fragment.setArguments(args);
                insertarfragmento();


            }
        });

        cmdsbs.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                fragment = new frasbs();
                Bundle args = new Bundle();
                args.putString("sdoc", sDoc);
                args.putSerializable("claseglobal", G);
                fragment.setArguments(args);
                insertarfragmento();


            }
        });


        cmdsbsdetalle.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                fragment = new frasbsdet();
                Bundle args = new Bundle();
                args.putString("sdoc", sDoc);
                args.putSerializable("claseglobal", G);
                fragment.setArguments(args);
                insertarfragmento();


            }
        });

        cmdaprobacion.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                fragment = new fraaprobacion();
                Bundle args = new Bundle();
                args.putString("sdoc", sDoc);
                args.putSerializable("claseglobal", G);
                args.putSerializable("DatosSolicitud",oNegResp);
                fragment.setArguments(args);
                insertarfragmento();


            }
        });

        // EvaluacionNueva es un Activity (no Fragment): se abre encima, en modo solo lectura
        cmdevaluacion.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                AbrirEvaluacion();
            }
        });


        fragment = new fradatoscliente();
        Bundle args = new Bundle();
        args.putString("sdoc", sDoc);
        args.putSerializable("claseglobal", G);
        fragment.setArguments(args);
        insertarfragmento();

    }

    public void AbrirEvaluacion() {

        appDatabase = AppDatabas.getIntance(this);
        List<eNegocio> N = appDatabase.GetNegocioDAO().ListaNegocio(sDoc == null ? "" : sDoc.trim());

        if (N == null || N.size() == 0) {
            new AlertDialog.Builder(this)
                    .setTitle("Atención!!")
                    .setMessage("No hay evaluación registrada en este equipo para el DNI " + sDoc)
                    .setCancelable(false)
                    .setNeutralButton("Aceptar", null)
                    .show();
            return;
        }

        Intent intent = new Intent(this, EvaluacionNueva.class);
        intent.putExtra("bDatosTemporales", false);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("vDoc", sDoc.trim());
        intent.putExtra("bSoloLectura", true);
        startActivity(intent);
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
    public boolean onKeyDown(int keyCode, KeyEvent event) {

        if (keyCode == KeyEvent.KEYCODE_BACK) {

            // put the String to pass back into an Intent and close this activity
            Intent intent = new Intent();
            intent.putExtra("nIdGrupo", idSpinnerGrupo );
            setResult( RESULT_OK, intent );
            this.finish();
            return true;
        }
        // para las demas cosas, se reenvia el evento al listener habitual
        return super.onKeyDown(keyCode, event);
    }

    @Override
    public void onStop() {
        super.onStop();

        appDatabase = AppDatabas.getIntance(this);
        appDatabase.GetAprobacionDAO().LimpiaAtendidos();

    }


}
