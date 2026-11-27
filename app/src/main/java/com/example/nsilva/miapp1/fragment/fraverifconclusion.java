package com.example.nsilva.miapp1.fragment;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsVerificacionCliente;
import com.example.nsilva.miapp1.entidad.clsVerificacionClienteImagenes;
import com.example.nsilva.miapp1.entidad.clsVerificacionReferencia;
import com.example.nsilva.miapp1.entidad.eVerificacionCliente;
import com.example.nsilva.miapp1.entidad.eVerificacionClienteImagenes;
import com.example.nsilva.miapp1.entidad.eVerificacionReferencia;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.score;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import androidx.fragment.app.Fragment;
import retrofit2.Call;
import retrofit2.Callback;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link fraverifconclusion#newInstance} factory method to
 * create an instance of this fragment.
 */
public class fraverifconclusion extends Fragment {

    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    AppDatabas appDatabase;
    ClaseGlobal G;
    int nCodCred;
    List<eVerificacionCliente> oVerificacionCliente;
    List<eVerificacionClienteImagenes> oVerificacionClienteImagenes;
    List<eVerificacionReferencia> oVerificacionReferencia;
    String sDoc;

    Button cmdpuntaje;
    Button cmdfinalizar;
    Switch swresultado;
    TextView txtprestamo;
    TextView txtcuotas;
    TextView txtmontocuota;
    TextView  txtcomentario;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public fraverifconclusion() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment fraverifconclusion.
     */
    // TODO: Rename and change types and number of parameters
    public static fraverifconclusion newInstance(String param1, String param2) {
        fraverifconclusion fragment = new fraverifconclusion();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            nCodCred = getArguments().getInt("ncodcred");
            sDoc = getArguments().getString("sdoc");
            G=(ClaseGlobal) getArguments().getSerializable("claseglobal");

        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view;
        view = inflater.inflate(R.layout.fragment_fraverifconclusion, container, false);

        cmdpuntaje = (Button)  view.findViewById(R.id.cmdpuntaje);

        cmdfinalizar = (Button)  view.findViewById(R.id.cmdfinalizar);
        swresultado = (Switch)  view.findViewById(R.id.swresultado);
        txtprestamo = (TextView)  view.findViewById(R.id.txtprestamo);
        txtcuotas = (TextView)  view.findViewById(R.id.txtcuotas);
        txtmontocuota = (TextView)  view.findViewById(R.id.txtmontocuota);
        txtcomentario= (TextView)  view.findViewById(R.id.txtcomentario);

        cmdpuntaje.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(getContext(), score.class);
                intent.putExtra("DatosGloables", G);
                intent.putExtra("sdoc", sDoc);
                startActivity(intent);


            }
        });

        cmdfinalizar.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                BotonRegistro();

            }
        });

        swresultado.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {

                if (swresultado.isChecked()){
                    swresultado.setText("VERIFICACION CONFORME   ");
                    swresultado.setTextColor(Color.parseColor("#33CC66"));
                }else{
                    swresultado.setText("VERIFICACION RECHAZADA   ");
                    swresultado.setTextColor(Color.parseColor("#E74C3C"));
                }

            }
        });

        //Tamaño de Pantalla Actual
        DisplayMetrics displaymetrics = new DisplayMetrics();
        getActivity().getWindowManager().getDefaultDisplay().getMetrics(displaymetrics);
        int height = displaymetrics.heightPixels;
        int width = displaymetrics.widthPixels;

        //Distribuye columnas
        LinearLayout L1;
        L1=(LinearLayout) view.findViewById(R.id.columprestamo);
        LinearLayout.LayoutParams LP;
        LP=new LinearLayout.LayoutParams(width/3,LinearLayout.LayoutParams.MATCH_PARENT);
        L1.setLayoutParams(LP);

        L1=(LinearLayout) view.findViewById(R.id.columcuotas);
        LP=new LinearLayout.LayoutParams(width/3,LinearLayout.LayoutParams.MATCH_PARENT);
        L1.setLayoutParams(LP);

        RecuperaEvaluacion();

        return view;
    }

    public void RecuperaEvaluacion(){

        appDatabase = AppDatabas.getIntance(getContext());
        oVerificacionCliente=appDatabase.GetVerificacionClienteDAO().ListaVerifiacionClienteItem(nCodCred);
        DecimalFormat D;
        D=new DecimalFormat("######,###.##");
        txtprestamo.setText(D.format(oVerificacionCliente.get(0).nPrestampo));
        txtcuotas.setText(String.valueOf(oVerificacionCliente.get(0).nNumCuotas));
        txtmontocuota.setText(D.format(oVerificacionCliente.get(0).nMontoCuota));
        if(oVerificacionCliente.get(0).cComentarioSustento!=null){
            txtcomentario.setText(oVerificacionCliente.get(0).cComentarioSustento);
        }
        if(oVerificacionCliente.get(0).nResultado==1){
            swresultado.setChecked(true);
        }else{
            swresultado.setChecked(false);
        }

        if(oVerificacionCliente.get(0).nResultado==1){
            cmdfinalizar.setText("Ya Realizó la Verificación");
        }

        if(oVerificacionCliente.get(0).nResultado!=0){
            txtcomentario.setEnabled(false);
            swresultado.setEnabled(false);
            cmdfinalizar.setEnabled(false);
            cmdfinalizar.setText("Verificacion ya REALIZADA");
        }

    }

    public void BotonRegistro(){
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
        builder
                .setTitle("Atencion!!!")
                .setMessage("Se va a Finalizar el Proceso de Verificacion, Desea Continuar?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        return;

                    }
                })
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        RegistraVerificacion();
                        return;

                    }
                })
                .show();


    }

    public void RegistraVerificacion(){

        if(txtcomentario.getText().toString().trim().length()==0){

            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
            builder.setMessage("Debe Registrar el comentario de sustento de la Verificación")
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
            txtcomentario.requestFocus();

            return;

        }

        appDatabase = AppDatabas.getIntance(getContext());
        oVerificacionCliente=appDatabase.GetVerificacionClienteDAO().ListaVerifiacionClienteItem(nCodCred);
        oVerificacionReferencia=appDatabase.GetVerificacionReferenciaDAO().ListaVerifiacionReferenciaItem(nCodCred);

        if(oVerificacionCliente.get(0).nVerifDom==0 && swresultado.isChecked()){
            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
            builder.setMessage("Debe Registrar la Verificacion Domiciliaria")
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
            return;
        }

        if(oVerificacionCliente.get(0).nVerifNeg==0  && swresultado.isChecked()){
            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
            builder.setMessage("Debe Registrar la Verificacion del Negocio")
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
            return;
        }

        // mdipas 2024
        if(oVerificacionCliente.get(0).nVerifCualitativa==0  && swresultado.isChecked()){
            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
            builder.setMessage("Debe Registrar la Verificación del Cualitativa")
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
            return;
        }

        if(oVerificacionCliente.get(0).nVerifReferencia==0  && swresultado.isChecked()){
            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
            builder.setMessage("Debe Registrar la Referencia")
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
            return;
        }
        //

        oVerificacionCliente.get(0).cComentarioSustento=txtcomentario.getText().toString().trim().toUpperCase();
        if(swresultado.isChecked()){
            oVerificacionCliente.get(0).nResultado=1;
        }else{
            oVerificacionCliente.get(0).nResultado=2;
        }

        appDatabase.GetVerificacionClienteDAO().update(oVerificacionCliente.get(0));

        oVerificacionClienteImagenes=appDatabase.GetVerificacionClienteImagenesDAO().ListaVerifiacionClienteimagenesRegistradas(nCodCred);

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=73;
        CC.sToken="";
        CC.sCodUsu=G.GetUser();
        CC.oVerifCliente = new ArrayList<clsVerificacionCliente>();
        CC.oVerifReferencia = new ArrayList<>();

        clsVerificacionCliente oItem=new clsVerificacionCliente();
        oItem.nCodCred=oVerificacionCliente.get(0).nCodCred;
        oItem.cCliente=oVerificacionCliente.get(0).cCliente;
        oItem.cCodActEcon=oVerificacionCliente.get(0).cCodActEcon;
        oItem.cComentarioSustento=oVerificacionCliente.get(0).cComentarioSustento;
        oItem.cDirecDom=oVerificacionCliente.get(0).cDirecDom;
        oItem.cDirecNeg=oVerificacionCliente.get(0).cDirecNeg;
        oItem.cDoc=oVerificacionCliente.get(0).cDoc;
        oItem.cRazonSocial=oVerificacionCliente.get(0).cRazonSocial;
        oItem.cReferenciaDom=oVerificacionCliente.get(0).cReferenciaDom;
        oItem.cReferenciaNeg=oVerificacionCliente.get(0).cReferenciaNeg;
        oItem.cUserSolic=oVerificacionCliente.get(0).cUserSolic;
        oItem.nLatDom=oVerificacionCliente.get(0).nLatDom;
        oItem.nLongDom=oVerificacionCliente.get(0).nLongDom;
        oItem.nLatNeg=oVerificacionCliente.get(0).nLatNeg;
        oItem.nLongNeg=oVerificacionCliente.get(0).nLongNeg;
        oItem.nVerifDom=oVerificacionCliente.get(0).nVerifDom;
        oItem.nVerifNeg=oVerificacionCliente.get(0).nVerifNeg;
        oItem.nResultado=oVerificacionCliente.get(0).nResultado;
        // mdipas 2024
        oItem.nVerifRefe = oVerificacionCliente.get(0).nVerifReferencia;
        oItem.nCumpleConAntNeg = oVerificacionCliente.get(0).nCumpleConAntNeg;
        oItem.nEsPropietario = oVerificacionCliente.get(0).nPropietario;
        oItem.nPoseeEmpleados = oVerificacionCliente.get(0).nPoseeEmpleados;
        oItem.nNroEmpleados = oVerificacionCliente.get(0).nNroEmpleados;
        oItem.nTieneRotuloVisible = oVerificacionCliente.get(0).nRotuloVisible;
        oItem.nNegoCuentaInfra = oVerificacionCliente.get(0).nCuentaNegoInfra;
        oItem.nCuentaPermiOpe = oVerificacionCliente.get(0).nCuentaPermiOpe;
        oItem.nObservaAfluCli = oVerificacionCliente.get(0).nObservaAfluCli;
        oItem.nUbicaFacilAcceso = oVerificacionCliente.get(0).nUbicaFacilAcceso;
        oItem.nTieneBuenaRefeZona = oVerificacionCliente.get(0).nBuenaRefeZona;
        oItem.nTieneProspBuenaActi = oVerificacionCliente.get(0).nTieneBuenaActit;
        oItem.nTieneHoraAtencion = oVerificacionCliente.get(0).nTieneHoraAtencion;
        oItem.cHoraInicio = oVerificacionCliente.get(0).cHoraInicio;
        oItem.cHoraFinal = oVerificacionCliente.get(0).cHoraFinal;
        oItem.nAquilaCasa = oVerificacionCliente.get(0).nAquilaCasa;
        oItem.nTiempoAquila = oVerificacionCliente.get(0).nTiempoAquila;
        oItem.nTieneDependientes = oVerificacionCliente.get(0).nDependientes;
        oItem.nNroDependientes = oVerificacionCliente.get(0).nNroDependientes;
        oItem.nNivelDelincuencia = oVerificacionCliente.get(0).nNivelDelincuencia;
        //

        int i;
        ArrayList<clsVerificacionClienteImagenes> oListaImagenes= new ArrayList<clsVerificacionClienteImagenes>();
        clsVerificacionClienteImagenes oItemImagen;
        for(i=0;i<=oVerificacionClienteImagenes.size()-1;i++){
            oItemImagen= new clsVerificacionClienteImagenes();
            oItemImagen.nID=oVerificacionClienteImagenes.get(i).nID;
            oItemImagen.nCodCred=oVerificacionClienteImagenes.get(i).nCodCred;
            oItemImagen.iImagen=oVerificacionClienteImagenes.get(i).iImagen;
            oItemImagen.cTipo=oVerificacionClienteImagenes.get(i).cTipo;

            oListaImagenes.add(oItemImagen);
        }

        oItem.oImagenes=oListaImagenes;
        CC.oVerifCliente.add(oItem);

        // mdipas 2024
        clsVerificacionReferencia oRefe;
        ArrayList<clsVerificacionReferencia> oVerifReferencia = new ArrayList<>();
        for( i=0;i<=oVerificacionReferencia.size()-1;i++){
            oRefe = new clsVerificacionReferencia();
            oRefe.nCodCred = oVerificacionReferencia.get(i).nCodCred;
            oRefe.cNombres = oVerificacionReferencia.get(i).cNombres;
            oRefe.cTelefono = oVerificacionReferencia.get(i).cTelefono;
            oRefe.nRecomendado = oVerificacionReferencia.get(i).nRecomienda;
            if ( oVerificacionReferencia.get(i).nRecomienda == 1 ) {
                oRefe.cRecomendado = oVerificacionReferencia.get(i).cRecomienda;
            }
            else {
                oRefe.cRecomendado = "";
            }
            oVerifReferencia.add( oRefe );
        }
        CC.oVerifReferencia = oVerifReferencia;
        //

        this.pd = ProgressDialog.show(getContext(), "Procesando", "Espere unos segundos...", true, false);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;
                int i,j;
                int N;

                if (pd != null) {
                    pd.dismiss();
                }

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if(oNegResp.nResultado==0){

                    androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
                    builder.setMessage("Ha Ocurrido un Error en el Proceso Vuelva a Intentar")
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


                    appDatabase = AppDatabas.getIntance(getContext());
                    oVerificacionCliente=appDatabase.GetVerificacionClienteDAO().ListaVerifiacionClienteItem(nCodCred);
                    oVerificacionCliente.get(0).nResultado=0;
                    appDatabase.GetVerificacionClienteDAO().update(oVerificacionCliente.get(0));
                    RecuperaEvaluacion();


                }else{
                    androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
                    builder.setMessage("Proceso de Verificacion Completada Correctamente")
                            .setTitle("Atención!!")
                            .setCancelable(false)
                            .setNeutralButton("Aceptar",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {
                                            RecuperaEvaluacion();
                                        }
                                    });
                    androidx.appcompat.app.AlertDialog alert = builder.create();
                    alert.show();

                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (pd != null) {
                    pd.dismiss();
                }

                appDatabase = AppDatabas.getIntance(getContext());
                oVerificacionCliente=appDatabase.GetVerificacionClienteDAO().ListaVerifiacionClienteItem(nCodCred);
                oVerificacionCliente.get(0).nResultado=0;
                appDatabase.GetVerificacionClienteDAO().update(oVerificacionCliente.get(0));
                RecuperaEvaluacion();

                if (t instanceof IOException){

                    Toast.makeText(getContext(),"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(getContext(),t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

    @Override
    public void onStart() {
        super.onStart();

        RecuperaEvaluacion();
    }

}
