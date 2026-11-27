package com.example.nsilva.miapp1;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eVerificacionCliente;
import com.example.nsilva.miapp1.fragment.fradatosnegocio;
import com.example.nsilva.miapp1.fragment.fragfotosnegocio;
import com.example.nsilva.miapp1.fragment.fragverificnegocio;
import com.example.nsilva.miapp1.fragment.frarecordcliente;
import com.example.nsilva.miapp1.fragment.frasbs;
import com.example.nsilva.miapp1.fragment.frasbsdet;
import com.example.nsilva.miapp1.fragment.fraverifconclusion;
import com.example.nsilva.miapp1.fragment.fraverifcualitativa;
import com.example.nsilva.miapp1.fragment.fraverificdomicilio;
import com.example.nsilva.miapp1.fragment.fraverifreferencia;
import com.example.nsilva.miapp1.ui.ConsultaDocumento;

import java.util.List;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

public class verificacioncliente extends AppCompatActivity {
    public ClaseGlobal G;

    AppDatabas appDatabase;

    Button cmdnegocio;
    Button cmddomicilio;
    Button cmdfotos;
    Button cmdconclusion;
    Button cmdverificacion;
    Button cmdreferencias;

    Button cmdrecord;
    Button cmdsbs;
    Button cmdsbsdetalle;

    Fragment fragment;
    int nCodCred;
    List<eVerificacionCliente>  oVerificacionCliente;
    String sDoc;

    TextView txtdni;
    TextView txtcelular;
    TextView txtnombres;
    TextView txtusuario;
    TextView txtcodcred;
    TextView txtcomentariocpd;
    Button btn_consultaDoc;
    Button btn_DatosNegocio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verificacioncliente);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        nCodCred = (Integer)getIntent().getExtras().getSerializable("ncodcred");

        cmdnegocio = (Button)  findViewById(R.id.cmdnegocio);
        cmddomicilio = (Button)  findViewById(R.id.cmddomicilio);
        cmdfotos = (Button)  findViewById(R.id.cmdfotos);
        cmdconclusion = (Button)  findViewById(R.id.cmdconclusion);
        cmdrecord = (Button)  findViewById(R.id.cmdrecord);
        cmdsbs = (Button)  findViewById(R.id.cmdsbs);
        cmdsbsdetalle = (Button)  findViewById(R.id.cmdsbsdetalle);
        cmdverificacion = findViewById(R.id.cmdverificacion);
        cmdreferencias = findViewById(R.id.cmdreferencias);
        txtcomentariocpd = findViewById(R.id.txtcomentariocpd);

        txtcelular= (TextView)  findViewById(R.id.txtcelular);
        txtdni = (TextView)  findViewById(R.id.txtdni);
        txtnombres = (TextView)  findViewById(R.id.txtnombres);
        txtusuario = (TextView)  findViewById(R.id.txtusuario);
        txtcodcred = (TextView)  findViewById(R.id.txtcodcred);
        btn_consultaDoc = findViewById(R.id.btn_consultaDoc);
        btn_DatosNegocio = findViewById( R.id.btnDatosNegocio );

        appDatabase = AppDatabas.getIntance(this);
        oVerificacionCliente=appDatabase.GetVerificacionClienteDAO().ListaVerifiacionClienteItem(nCodCred);
        sDoc=oVerificacionCliente.get(0).cDoc;

        txtdni.setText(oVerificacionCliente.get(0).cDoc);
        txtnombres.setText(oVerificacionCliente.get(0).cCliente);
        txtusuario.setText(oVerificacionCliente.get(0).cUserSolic);
        txtcodcred.setText(String.valueOf(nCodCred));
        txtcelular.setText(oVerificacionCliente.get(0).cMovil);
        txtcomentariocpd.setText(oVerificacionCliente.get(0).cComentarioCPD.toUpperCase());


        oVerificacionCliente.get(0).nEstado=1;
        appDatabase.GetVerificacionClienteDAO().LimpiaAtendidos();
        appDatabase.GetVerificacionClienteDAO().update(oVerificacionCliente.get(0));

        txtcelular.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + txtcelular.getText().toString().trim()));
                startActivity(intent);

            }
        });

        cmdnegocio.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                fragment = new fragverificnegocio();
                Bundle args = new Bundle();
                args.putInt("ncodcred", nCodCred);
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

        cmddomicilio.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                fragment = new fraverificdomicilio();
                Bundle args = new Bundle();
                args.putInt("ncodcred", nCodCred);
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

                fragment = new fragfotosnegocio();
                Bundle args = new Bundle();
                args.putInt("ncodcred", nCodCred);
                args.putSerializable("claseglobal", G);
                fragment.setArguments(args);
                insertarfragmento();


            }
        });

        cmdconclusion.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                fragment = new fraverifconclusion();
                Bundle args = new Bundle();
                args.putInt("ncodcred", nCodCred);
                args.putString("sdoc", sDoc);
                args.putSerializable("claseglobal", G);

                fragment.setArguments(args);
                insertarfragmento();


            }
        });

        // mdipas 2024
        cmdverificacion.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                fragment = new fraverifcualitativa();
                Bundle args = new Bundle();
                args.putInt("ncodcred", nCodCred);
                args.putString("sdoc", sDoc);
                args.putSerializable("claseglobal", G);
                args.putInt("nCSolicitud", 0);
                fragment.setArguments(args);
                insertarfragmento();
            }
        });

        cmdreferencias.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                fragment = new fraverifreferencia();
                Bundle args = new Bundle();
                args.putInt("ncodcred", nCodCred);
                args.putString("sdoc", sDoc);
                args.putSerializable("claseglobal", G);
                args.putInt("nCSolicitud", 0);
                fragment.setArguments(args);
                insertarfragmento();
            }
        });

        btn_consultaDoc.setOnClickListener(v -> {
            Intent intent2 = new Intent( this, ConsultaDocumento.class);
            intent2.putExtra("DatosGlobales", G);
            intent2.putExtra("sdoc", sDoc);
            intent2.putExtra("bConsultaParam", true);
            startActivity( intent2 );
        });

        btn_DatosNegocio.setOnClickListener( v -> { // mdipas 06.12.2025
            fragment = new fradatosnegocio();
            Bundle args = new Bundle();
            args.putInt("ncodcred", nCodCred);
            args.putString("sdoc", sDoc);
            args.putSerializable("claseglobal", G);
            args.putInt("nCSolicitud", 0);
            fragment.setArguments(args);
            insertarfragmento();
        });

        fragment = new fragfotosnegocio();
        Bundle args = new Bundle();
        args.putInt("ncodcred", nCodCred);
        args.putSerializable("claseglobal", G);
        fragment.setArguments(args);
        insertarfragmento();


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
        appDatabase.GetVerificacionClienteDAO().LimpiaAtendidos();

    }



}
