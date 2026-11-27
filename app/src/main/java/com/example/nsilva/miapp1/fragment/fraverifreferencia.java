package com.example.nsilva.miapp1.fragment;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Switch;

import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.adaptador.clsAdapterListaReferencia;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsVerificacionClienteImagenes;
import com.example.nsilva.miapp1.entidad.eVerificacionCliente;
import com.example.nsilva.miapp1.entidad.eVerificacionClienteImagenes;
import com.example.nsilva.miapp1.entidad.eVerificacionReferencia;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;

import java.util.ArrayList;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class fraverifreferencia extends Fragment {
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    AppDatabas appDatabase;
    ClaseGlobal G;
    int nCodCred;
    List<eVerificacionCliente> oVerificacionCliente;
    List<eVerificacionClienteImagenes> oVerificacionClienteImagenes;
    List<eVerificacionReferencia> eVerificacionReferenciaList;
    String sDoc;
    int nModoCSolicitud = 0;

    Switch swrecomienda;
    EditText txtnombres;
    EditText txttelefono;
    EditText txtrecomendacion;
    Button cmdresultado;
    Button cmdagregarreferencia;
    RecyclerView lstreferencias;
    View view;
    LinearLayout llyrecomienda;
    LinearLayout llyingresodatos;
    LinearLayout llbotonregistro;

    private clsAdapterListaReferencia adapter;

    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public fraverifreferencia() {
        // Required empty public constructor
    }

    public static fraverifreferencia newInstance(String param1, String param2) {
        fraverifreferencia fragment = new fraverifreferencia();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            nCodCred = getArguments().getInt("ncodcred");
            sDoc = getArguments().getString("sdoc");
            G=(ClaseGlobal) getArguments().getSerializable("claseglobal");
            nModoCSolicitud = getArguments().getInt("nCSolicitud");
            oNegResp = (outNegocio) getArguments().getSerializable("oSolicitud");

            List<eVerificacionClienteImagenes> oListaImagenes;
            int i;
            if(oNegResp!=null) {
                appDatabase = AppDatabas.getIntance(getContext());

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
        }
        eVerificacionReferenciaList = new ArrayList<>();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.fragment_fraverifreferencia, container, false);

        swrecomienda = view.findViewById(R.id.swrecomienda);
        txtnombres = view.findViewById(R.id.txtnombres);
        txttelefono = view.findViewById(R.id.txttelefono);
        txtrecomendacion = view.findViewById(R.id.txtrecomienda);
        cmdresultado = view.findViewById(R.id.cmdresultado);
        cmdagregarreferencia = view.findViewById(R.id.cmdagregarreferencia);
        lstreferencias = view.findViewById(R.id.rvreferencia);
        llyrecomienda = view.findViewById(R.id.llyrecomienda);
        llbotonregistro = view.findViewById(R.id.llbotonregistro);
        llyingresodatos = view.findViewById( R.id.llyingresodatos);

        adapter= new clsAdapterListaReferencia();
        lstreferencias.setLayoutManager(new LinearLayoutManager(getContext() ));
        lstreferencias.setAdapter(adapter);
        adapter.setOnEliminarJoya(new clsAdapterListaReferencia.OnEliminarReferencia() {
            @Override
            public void onEliminarReferencia( eVerificacionReferencia refeDTO) {
                onClickEliminarRefe(refeDTO);
            }
        });

        cmdagregarreferencia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AgregarReferencia();
            }
        });

        swrecomienda.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if( isChecked ){
                    llyrecomienda.setVisibility(View.VISIBLE);
                    txtrecomendacion.requestFocus();
                }
                else {
                    llyrecomienda.setVisibility(View.GONE);
                }
            }
        });

        cmdresultado.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
                builder
                        .setTitle("Atencion!!!")
                        .setMessage("Se va a Registrar las Referencias, Desea Continuar?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                return;

                            }
                        })
                        .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                BotonRegistraReferencia();
                                return;

                            }
                        })
                        .show();

            }
        });

        RecuperaEvaluacion();
        return view;
    }

    private void onClickEliminarRefe( eVerificacionReferencia delete ){
        if( nModoCSolicitud == 1 ){
            return;
        }
        int i;
        for( i=0;i<=eVerificacionReferenciaList.size()-1; i++){
            if ( eVerificacionReferenciaList.get(i).nID == delete.nID ){
                appDatabase.GetVerificacionReferenciaDAO().delete( eVerificacionReferenciaList.get(i) );
                eVerificacionReferenciaList.remove(i);
            }
        }
        adapter.setReferenciaList( eVerificacionReferenciaList );
    }

    private void RecuperaEvaluacion(){
        if( nModoCSolicitud == 1 ){
            int j;
            List<eVerificacionReferencia> odata = new ArrayList<>();
            eVerificacionReferencia dto;
            if ( oNegResp.oBandejaVerificacion.get(0).oReferencias != null ){
                for (j = 0; j <= oNegResp.oBandejaVerificacion.get(0).oReferencias.size() - 1; j++){
                    dto = new eVerificacionReferencia();
                    dto.nCodCred = oNegResp.oBandejaVerificacion.get(0).oReferencias.get(j).nCodCred;
                    dto.cNombres = oNegResp.oBandejaVerificacion.get(0).oReferencias.get(j).cNombres;
                    dto.cTelefono = oNegResp.oBandejaVerificacion.get(0).oReferencias.get(j).cTelefono;
                    dto.nRecomienda = oNegResp.oBandejaVerificacion.get(0).oReferencias.get(j).nRecomendado;
                    dto.cRecomienda = oNegResp.oBandejaVerificacion.get(0).oReferencias.get(j).cRecomendado;
                    odata.add( dto );
                }
            }
            adapter.setReferenciaList( odata );
            habilitarControles(false);
            llbotonregistro.setVisibility( View.GONE );
        }
        else {
            appDatabase = AppDatabas.getIntance(getContext());
            oVerificacionCliente=appDatabase.GetVerificacionClienteDAO().ListaVerifiacionClienteItem(nCodCred);
            eVerificacionReferenciaList = appDatabase.GetVerificacionReferenciaDAO().ListaVerifiacionReferenciaItem(nCodCred);

            if( oVerificacionCliente.get(0).nVerifReferencia!=0 ){
                cmdresultado.setText("Ya se Ingreso");
                adapter.setReferenciaList( eVerificacionReferenciaList );
                habilitarControles(false);
            }
            else{
                if ( eVerificacionReferenciaList.size()>0) {
                    adapter.setReferenciaList(eVerificacionReferenciaList);
                }
            }
        }


    }

    private void habilitarControles(boolean b) {
        //llbotonregistro.setVisibility( View.GONE );
        llyingresodatos.setVisibility( View.GONE );

        ViewGroup.LayoutParams params=lstreferencias.getLayoutParams();
        params.height=-1;
        lstreferencias.setLayoutParams(params);
        cmdresultado.setEnabled(b);
    }

    private void AgregarReferencia() {
        if(!ValidaDatos()){
            return;
        }
        //eVerificacionReferencia = new ArrayList<>();
        eVerificacionReferencia oReferencia;
        oReferencia = new eVerificacionReferencia();
        oReferencia.nCodCred=nCodCred;
        oReferencia.cNombres= txtnombres.getText().toString().toUpperCase();
        oReferencia.cTelefono = txttelefono.getText().toString();
        oReferencia.nRecomienda = swrecomienda.isChecked() ? 1 : 0;
        oReferencia.cRecomienda = swrecomienda.isChecked() ? txtrecomendacion.getText().toString().toUpperCase() : "";

        appDatabase.GetVerificacionReferenciaDAO().insert(oReferencia);

        eVerificacionReferenciaList = new ArrayList<>();

        //eVerificacionReferenciaList = appDatabase.GetVerificacionReferenciaDAO().ListaVerifiacionReferencia();
        eVerificacionReferenciaList = appDatabase.GetVerificacionReferenciaDAO().ListaVerifiacionReferenciaItem(nCodCred);

        //eVerificacionReferenciaList.add( oReferencia );

        adapter.setReferenciaList( eVerificacionReferenciaList );
        Limpiar();
        txtnombres.requestFocus();
    }

    public boolean ValidaDatos(){
        if ( txtnombres.getEditableText().toString().trim().equals("") ) {
            showAlerta("Ingresar el Nombre.");
            txtnombres.requestFocus();
            return false;
        }
        if ( !txttelefono.getEditableText().toString().trim().equals("") ) {
            if ( txttelefono.getText().toString().length() <= 0 ){
                showAlerta("Ingresar el Nro de Contacto Correcto.");
                txttelefono.requestFocus();
                return false;
            }
        }
        else{
            showAlerta("Ingresar el Nro de Contacto.");
            txttelefono.requestFocus();
            return false;
        }
        if( swrecomienda.isChecked() ){
            if ( txtrecomendacion.getEditableText().toString().trim().equals("") ) {
                showAlerta("Ingresar la Recomendación.");
                txtrecomendacion.requestFocus();
                return false;
            }
        }
        return true;
    }

    private void showAlerta(String mensaje){
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
        builder.setMessage(mensaje)
                .setTitle("Atención!!")
                .setCancelable(false)
                .setNeutralButton("Aceptar",
                        new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                dialog.cancel();
                            }
                        });
        androidx.appcompat.app.AlertDialog alert = builder.create();
        alert.show();
    }

    private void Limpiar(){
        txttelefono.setText("");
        txtnombres.setText("");
        swrecomienda.setChecked(false);
        txtrecomendacion.setText("");
    }

    private void BotonRegistraReferencia(){
        if( eVerificacionReferenciaList.size() <= 0 ){
            showAlerta("No Existen Referencias.");
            return;
        }

        //appDatabase.GetVerificacionReferenciaDAO().insertList(eVerificacionReferenciaList);

        eVerificacionCliente oVerificacionClienteItem;
        oVerificacionCliente = appDatabase.GetVerificacionClienteDAO().ListaVerifiacionClienteItem(nCodCred);
        oVerificacionClienteItem=oVerificacionCliente.get(0);
        oVerificacionClienteItem.nCodCred=nCodCred;
        oVerificacionClienteItem.nVerifReferencia = 1;
        appDatabase.GetVerificacionClienteDAO().update(oVerificacionClienteItem);
        cmdresultado.setText("Ya se Ingreso");
        cmdresultado.setEnabled(false);
        habilitarControles(false);
    }

    @Override
    public void onStart() {
        super.onStart();
        RecuperaEvaluacion();
    }
}
