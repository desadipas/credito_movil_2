package com.example.nsilva.miapp1.entidad;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.example.nsilva.miapp1.AprobacionCredito;
import com.example.nsilva.miapp1.CambiaTipoAmpliado;
import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.Persona;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.clsAprobacionRegistro;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.model.response.clsConsultaSolicitudes;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.service.APICallback;
import com.example.nsilva.miapp1.solcredpyme;
import com.example.nsilva.miapp1.ui.detallesolicitud;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link fraaprobacion#newInstance} factory method to
 * create an instance of this fragment.
 */
public class fraaprobacion extends Fragment {

    private ProgressDialog pd = null;


    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;

    public ClaseGlobal G;

    AppDatabas appDatabase;
    List<eAprobacion> oListaAprobacion;

    LinearLayout llBotonera;
    LinearLayout.LayoutParams lp;
    View view;
    private String sDoc="";


    TextView txtprestamo;
    TextView txtnumcuotas2;
    TextView txtmontocuota;
    TextView txttasa;
    TextView txtprestamoanterior;
    TextView txttipoplazo;
    TextView txtmontocuotaant;
    TextView txtpagopromedio;
    TextView txtregconexcepcion;
    TextView txtpolexceptuados;
    TextView txtampliacion;
    TextView txtsaldoactual;
    TextView txtnetoaentregar;
    TextView txtdesembanco;

    Switch swresultado;
    Switch swsietedias;

    EditText txtcomentario;
    Button cmdresultado;


    TextView txtverif;
    Button cmdenviaverif;
    Button btnVerificacion;
    Spinner cbogestor;

    EditText TxtMontoPres;
    EditText TxtNumCuotas;
    TextView LblMontoCuota;
    Button cmdcalcular;
    Button cmdoperespeciales;

    outNegocio oNegRespVerfi;
    outNegocio oNegRespVerif;

    public List<String> ArrGestor;
    int nCodCred;


    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public fraaprobacion() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment fraaprobacion.
     */
    // TODO: Rename and change types and number of parameters
    public static fraaprobacion newInstance(String param1, String param2) {
        fraaprobacion fragment = new fraaprobacion();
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
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public void onStart() {
        super.onStart();

        RecuperaDatosIndividuales();
    }

    public void RecuperaDatosIndividuales(){

        if(sDoc.trim().length()==0){
            return;
        }

        restService= new RestService();
        CC= new inNegocio();

        //Recupera creditos que ya estan guardados
        appDatabase = AppDatabas.getIntance(getContext());
        List<eAprobacion> oBDAprobaciones;
        oBDAprobaciones=appDatabase.GetAprobacionDAO().ListaAprobaciones();
        int i;
        CC.oBandejaAprobacion=new ArrayList<clsAprobacionNueva>();
        clsAprobacionNueva oAprobacion;
        for(i=0;i<=oBDAprobaciones.size()-1;i++){
            oAprobacion= new clsAprobacionNueva();
            oAprobacion.ncodcred =oBDAprobaciones.get(i).ncodcred;
            CC.oBandejaAprobacion.add(oAprobacion);
        }

        CC.nSolicitud=140;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();
        CC.cDoc=sDoc;

        this.pd = ProgressDialog.show(getContext(), "Procesando", "Espere unos segundos...", true, false);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                if (pd != null) {
                    pd.dismiss();
                }

                S=response.body().sRespuesta;
                oNegResp=response.body();

                int j;
                int k;

                if (oNegResp.nResultado==1) {

                    appDatabase = AppDatabas.getIntance(getContext());
                    eGestoresCobranza oGestoresCobranza;


                    if(oNegResp.oAprobaciones!=null){
                        if(oNegResp.oAprobaciones.size()>0){
                            appDatabase = AppDatabas.getIntance(getContext());
                            eAprobacion oAprobacion;

                            for(j=0;j<=oNegResp.oAprobaciones.size()-1;j++){
                                oAprobacion= new eAprobacion();
                                oAprobacion.cActividadEcon=oNegResp.oAprobaciones.get(j).cActividadEcon;
                                oAprobacion.cCategoria2=oNegResp.oAprobaciones.get(j).cCategoria2;
                                oAprobacion.cCliente=oNegResp.oAprobaciones.get(j).cCliente;
                                oAprobacion.ccodusu=oNegResp.oAprobaciones.get(j).ccodusu;
                                oAprobacion.cCodUsuCob=oNegResp.oAprobaciones.get(j).cCodUsuCob;
                                oAprobacion.cComentarioSustento=oNegResp.oAprobaciones.get(j).cComentarioSustento;
                                oAprobacion.cDirecccionDom=oNegResp.oAprobaciones.get(j).cDirecccionDom;
                                oAprobacion.cDireccionNeg=oNegResp.oAprobaciones.get(j).cDireccionNeg;
                                oAprobacion.cDistritoDom=oNegResp.oAprobaciones.get(j).cDistritoDom;
                                oAprobacion.cDoc=oNegResp.oAprobaciones.get(j).cDoc;
                                oAprobacion.cDistritoNeg=oNegResp.oAprobaciones.get(j).cDistritoNeg;
                                oAprobacion.cEstadoCiv=oNegResp.oAprobaciones.get(j).cEstadoCiv;
                                oAprobacion.cGenero=oNegResp.oAprobaciones.get(j).cGenero;
                                oAprobacion.cMovil1=oNegResp.oAprobaciones.get(j).cMovil1;
                                oAprobacion.cRazonSocial=oNegResp.oAprobaciones.get(j).cRazonSocial;
                                oAprobacion.cResultadoCall=oNegResp.oAprobaciones.get(j).cResultadoCall;
                                oAprobacion.cResultadoVerif=oNegResp.oAprobaciones.get(j).cResultadoVerif;
                                oAprobacion.cUsuVerificador=oNegResp.oAprobaciones.get(j).cUsuVerificador;
                                oAprobacion.cTipoAprobacion=oNegResp.oAprobaciones.get(j).cTipoAprobacion;
                                oAprobacion.cZonaDom=oNegResp.oAprobaciones.get(j).cZonaDom;
                                oAprobacion.cZonaNeg=oNegResp.oAprobaciones.get(j).cZonaNeg;
                                oAprobacion.dFecha=oNegResp.oAprobaciones.get(j).dFecha;
                                oAprobacion.dFechaCall=oNegResp.oAprobaciones.get(j).dFechaCall;
                                oAprobacion.ncodcred=oNegResp.oAprobaciones.get(j).ncodcred;
                                oAprobacion.nCuotas=oNegResp.oAprobaciones.get(j).nCuotas;
                                oAprobacion.nLatitud=oNegResp.oAprobaciones.get(j).nLatitud;
                                oAprobacion.nLongitud=oNegResp.oAprobaciones.get(j).nLongitud;
                                oAprobacion.nLatNeg=oNegResp.oAprobaciones.get(j).nLatNeg;
                                oAprobacion.nLongNeg=oNegResp.oAprobaciones.get(j).nLongNeg;
                                oAprobacion.nMontoCuota=oNegResp.oAprobaciones.get(j).nMontoCuota;
                                oAprobacion.nPrestamo=oNegResp.oAprobaciones.get(j).nPrestamo;
                                oAprobacion.nSaldoAmpliado=oNegResp.oAprobaciones.get(j).nSaldoAmpliado;
                                oAprobacion.cDesembolsoBanco=oNegResp.oAprobaciones.get(j).cDesembolsoBanco;

                                oAprobacion.nPrestamoMaximo=oNegResp.oAprobaciones.get(j).nPrestamoMaximo;
                                oAprobacion.nTasaAsignada=oNegResp.oAprobaciones.get(j).nTasaAsignada;
                                oAprobacion.nVentasDiarias=oNegResp.oAprobaciones.get(j).nVentasDiarias;
                                oAprobacion.nPagoPromedio=oNegResp.oAprobaciones.get(j).nPagoPromedio;
                                oAprobacion.nMontoCuotaAnt=oNegResp.oAprobaciones.get(j).nMontoCuotaAnt;
                                oAprobacion.nPrestamoAnt=oNegResp.oAprobaciones.get(j).nPrestamoAnt;
                                oAprobacion.nProd=oNegResp.oAprobaciones.get(j).nProd;
                                oAprobacion.nCodAge=oNegResp.oAprobaciones.get(j).nCodAge;
                                oAprobacion.cProducto=oNegResp.oAprobaciones.get(j).cProducto;
                                oAprobacion.nVerificacion=oNegResp.oAprobaciones.get(j).nVerificacion;
                                oAprobacion.nCampCuotasSinInt=oNegResp.oAprobaciones.get(j).nCampCuotasSinInt;

                                appDatabase.GetAprobacionDAO().DeleteDocumento(sDoc);
                                appDatabase.GetAprobacionDAO().insert(oAprobacion);

                            }

                            RecuperaDatos();

                        }
                    }

                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                if (pd != null) {
                    pd.dismiss();
                }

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
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        int i;
        view=inflater.inflate(R.layout.fragment_fraaprobacion, container, false);
        txtprestamo= (TextView) view.findViewById(R.id.txtprestamo );
        txtampliacion=(TextView) view.findViewById(R.id.txtampliacion );
        txtdesembanco=(TextView) view.findViewById(R.id.txtdesembanco );
        txtsaldoactual=(TextView) view.findViewById(R.id.txtsaldoactual );
        txtnetoaentregar=(TextView) view.findViewById(R.id.txtnetoaentregar );
        txtnumcuotas2= (TextView) view.findViewById(R.id.txtnumcuotas2 );
        txtmontocuota= (TextView) view.findViewById(R.id.txtmontocuota );
        txttasa= (TextView) view.findViewById(R.id.txttasa);
        txtprestamoanterior= (TextView) view.findViewById(R.id.txtprestamoanterior);
        txttipoplazo= (TextView) view.findViewById(R.id.txttipoplazo);
        txtmontocuotaant= (TextView) view.findViewById(R.id.txtmontocuotaant);
        txtpagopromedio= (TextView) view.findViewById(R.id.txtpagopromedio);
        swresultado= (Switch) view.findViewById(R.id.swresultado);
        txtcomentario= (EditText) view.findViewById(R.id.txtcomentario);
        TxtNumCuotas= (EditText) view.findViewById(R.id.TxtNumCuotas);
        TxtMontoPres= (EditText) view.findViewById(R.id.TxtMontoPres);
        cmdresultado= (Button) view.findViewById(R.id.cmdresultado);
        LblMontoCuota= (TextView) view.findViewById(R.id.LblMontoCuota);
        cmdcalcular= (Button) view.findViewById(R.id.cmdcalcular);

        txtverif= (TextView) view.findViewById(R.id.txtverif);
        cmdenviaverif= (Button) view.findViewById(R.id.cmdenviaverif);
        txtregconexcepcion= (TextView) view.findViewById(R.id.txtregconexcepcion);
        txtpolexceptuados= (TextView) view.findViewById(R.id.txtpolexceptuados);
        btnVerificacion = view.findViewById(R.id.btnVerificacion);
        cbogestor= (Spinner) view.findViewById(R.id.cbogestor);
        swsietedias=(Switch) view.findViewById(R.id.swsietedias);
        cmdoperespeciales=(Button) view.findViewById(R.id.cmdoperespeciales);

        if (getArguments() != null) {
            sDoc = getArguments().getString("sdoc");
            G=(ClaseGlobal) getArguments().getSerializable("claseglobal");
            oNegRespVerfi = (outNegocio) getArguments().getSerializable("DatosSolicitud");
            List<eVerificacionClienteImagenes> oListaImagenes;
            if(oNegRespVerfi!=null) {
                appDatabase = AppDatabas.getIntance(getContext());
                oListaAprobacion = appDatabase.GetAprobacionDAO().ListaAprobacionesXDoc(sDoc);
                clsVerificacionClienteImagenes oImagen;
                oListaImagenes = appDatabase.GetVerificacionClienteImagenesDAO().ListaVerifiacionClienteimagenesTodas(oListaAprobacion.get(0).ncodcred);
                if(oNegRespVerfi.oBandejaVerificacion!=null) {
                    oNegRespVerfi.oBandejaVerificacion.get(0).oImagenes = new ArrayList<>();
                    for (i = 0; i <= oListaImagenes.size() - 1; i++) {
                        oImagen = new clsVerificacionClienteImagenes();
                        oImagen.cTipo = oListaImagenes.get(i).cTipo;
                        oImagen.iImagen = oListaImagenes.get(i).iImagen;
                        oImagen.nCodCred = oListaImagenes.get(i).nCodCred;
                        oImagen.nID = oListaImagenes.get(i).nID;

                        oNegRespVerfi.oBandejaVerificacion.get(0).oImagenes.add(oImagen);
                    }
                }
            }
            RecuperaDatos();
        }

        cmdenviaverif.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                EnviarAVerificacion();

            }
        });

        cmdresultado.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                BotonEnviar();

            }
        });

        cmdcalcular.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                RecuperaCuotaONLINE();

            }
        });

        cmdoperespeciales.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(getContext(), CambiaTipoAmpliado.class);
                intent.putExtra("DatosGloables", G);
                intent.putExtra("sCodCred",String.valueOf(nCodCred));

                startActivity(intent);

            }
        });



        swresultado.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {

                if (swresultado.isChecked()){
                    swresultado.setText("CREDITO APROBADO  ");
                    swresultado.setTextColor(Color.parseColor("#33CC66"));
                }else{
                    swresultado.setText("CREDITO RECHAZADO  ");
                    swresultado.setTextColor(Color.parseColor("#E74C3C"));
                }

            }
        });

        btnVerificacion.setOnClickListener(view -> {

            oNegRespVerfi.oBandejaVerificacion.get(0).oImagenes=null;

            Intent intent = new Intent( getContext(), detallesolicitud.class);
            intent.putExtra("DatosGlobales", G);
            intent.putExtra("DatosSolicitud", oNegRespVerfi );
            startActivity(intent);
        });



        return view;

    }

    public void RecuperaDatos(){

        appDatabase = AppDatabas.getIntance(getContext());
        oListaAprobacion=appDatabase.GetAprobacionDAO().ListaAprobacionesXDoc(sDoc);

        if(oListaAprobacion.size()==0){
            return;
        }


        nCodCred=oListaAprobacion.get(0).ncodcred;

        Double nMontoMin;
        Double nMontoMax;
        nMontoMin=RecuperaMontoMinimo(oListaAprobacion.get(0).cCategoria2,oListaAprobacion.get(0).nCodAge);
        nMontoMax=RecuperaMontoMaximo(oListaAprobacion.get(0).cCategoria2,oListaAprobacion.get(0).nCodAge);
        DecimalFormat D=new DecimalFormat("###,###.##");


        int nCuotasMin;
        int nCuotasMax;
        nCuotasMin=RecuperaCuotasMin(oListaAprobacion.get(0).cCategoria2,oListaAprobacion.get(0).nCodAge);
        nCuotasMax=RecuperaCuotasMax(oListaAprobacion.get(0).cCategoria2,oListaAprobacion.get(0).nCodAge);


        txtprestamo.setText(String.valueOf(oListaAprobacion.get(0).nPrestamo));
        TxtMontoPres.setText(String.valueOf(oListaAprobacion.get(0).nPrestamo));
        txtsaldoactual.setText(String.valueOf(oListaAprobacion.get(0).nSaldoAmpliado));
        if(oListaAprobacion.get(0).nSaldoAmpliado==null){
            oListaAprobacion.get(0).nSaldoAmpliado=0.0;
        }
        txtnetoaentregar.setText(String.valueOf(oListaAprobacion.get(0).nPrestamo - oListaAprobacion.get(0).nSaldoAmpliado));
        txtampliacion.setText(String.valueOf(oListaAprobacion.get(0).cTipoAprobacion));
        txtdesembanco.setText(String.valueOf(oListaAprobacion.get(0).cDesembolsoBanco));

        txtnumcuotas2= (TextView) view.findViewById(R.id.txtnumcuotas2 );
        txtnumcuotas2.setText(String.valueOf(oListaAprobacion.get(0).nCuotas));;
        TxtNumCuotas.setText(String.valueOf(oListaAprobacion.get(0).nCuotas));

        txtmontocuota.setText(String.valueOf(oListaAprobacion.get(0).nMontoCuota));
        LblMontoCuota.setText(String.valueOf(oListaAprobacion.get(0).nMontoCuota));
        txttasa.setText(String.valueOf(oListaAprobacion.get(0).nTasaAsignada));
        txtprestamoanterior.setText(String.valueOf(oListaAprobacion.get(0).nPrestamoAnt));
        txttipoplazo.setText(String.valueOf(oListaAprobacion.get(0).cProducto));
        txtmontocuotaant.setText(String.valueOf(oListaAprobacion.get(0).nMontoCuotaAnt));
        txtpagopromedio.setText(String.valueOf(oListaAprobacion.get(0).nPagoPromedio));

        if(oListaAprobacion.get(0).nCampCuotasSinInt==1){
            swsietedias.setChecked(true);
        }else{
            swsietedias.setChecked(false);
        }

        if(oListaAprobacion.get(0).nExcepcion==1){
            txtregconexcepcion.setText("SI");
        }else{
            txtregconexcepcion.setText("NO");
        }

        if(oListaAprobacion.get(0).nExcepcion==1){
            txtpolexceptuados.setText(oListaAprobacion.get(0).cComentarioExcepcion);
        }else{
            txtpolexceptuados.setText("");
        }

        if(oListaAprobacion.get(0).nResultado!=1){
            swresultado.setChecked(false);
            swresultado.setText("CREDITO RECHAZADO  ");
            swresultado.setTextColor(Color.parseColor("#E74C3C"));
        }else{
            swresultado.setChecked(true);
            swresultado.setText("CREDITO APROBADO  ");
            swresultado.setTextColor(Color.parseColor("#33CC66"));
        }

        txtcomentario.setText(oListaAprobacion.get(0).cComentario);

        if(oListaAprobacion.get(0).nVerificacion==0){
            txtverif.setText("NO");
            cmdenviaverif.setVisibility(View.VISIBLE);
        }else{
            txtverif.setText("SI");
            cmdenviaverif.setVisibility(View.GONE);
        }

        if(oListaAprobacion.get(0).nResultado!=0){
            cmdenviaverif.setEnabled(false);
            txtcomentario.setEnabled(false);
            cmdresultado.setEnabled(false);
            cmdresultado.setText("REGISTRO FINALIZADO");
        }

        if(oListaAprobacion.get(0).nCampCuotasSinInt==1){
            swsietedias.setChecked(true);
        }else{
            swsietedias.setChecked(false);
        }

        CargaGestores();
        ArrayAdapter adapterGen = new ArrayAdapter<String>(getContext(),
                android.R.layout.simple_spinner_dropdown_item, ArrGestor);
        cbogestor.setAdapter(adapterGen);

    }

    public void CargaGestores(){

        appDatabase = AppDatabas.getIntance(getContext());

        List<eGestoresCobranza> ListaCat;
        ListaCat=appDatabase.GetGestoresCobranzaDAO().ListaGestoresCobranza();

        ArrGestor=new ArrayList<>();

        Integer i;
        for (i=0;i<=ListaCat.size()-1;i++){

            ArrGestor.add(String.format("%1$-100s",ListaCat.get(i).cCodUsu));
        }



    }

    public double RecuperaTasa(String psCategoria, Double nPrestamo, int nCodAge){
        Double nTasaComp=0.00;

        if(oListaAprobacion.get(0).nProd==6) {
            List<eTarifarioMicroSemanal> oTarifario;
            appDatabase = AppDatabas.getIntance(getContext());
            oTarifario = appDatabase.GetTarifarioMicroSemanalDAO().ListaTarifario(nCodAge, psCategoria, nPrestamo);
            if(oTarifario.size()>0 ){
                nTasaComp=oTarifario.get(0).nTasaComp;
            }else{
                nTasaComp=0.00;
            }

        }else {
            if(oListaAprobacion.get(0).nProd==7 || oListaAprobacion.get(0).nProd==8 ) {
                List<eTarifarioMicroJuniorSemanal> oTarifario;
                appDatabase = AppDatabas.getIntance(getContext());
                oTarifario = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifario(nCodAge, psCategoria, nPrestamo);
                if(oTarifario.size()>0 ){
                    nTasaComp=oTarifario.get(0).nTasaComp;
                }else{
                    nTasaComp=0.00;
                }

            }else {

                if (oListaAprobacion.get(0).nProd == 10) {
                    List<eTarifarioMicro> oTarifario;
                    appDatabase = AppDatabas.getIntance(getContext());
                    oTarifario = appDatabase.GetTarifariomicroDAO().ListaTarifarioCrediPlus(nCodAge, nPrestamo);
                    if (oTarifario.size() > 0) {
                        nTasaComp = oTarifario.get(0).nTasaComp;
                    } else {
                        nTasaComp = 0.00;
                    }

                } else {
                    List<eTarifarioMicro> oTarifario;
                    appDatabase = AppDatabas.getIntance(getContext());
                    oTarifario = appDatabase.GetTarifariomicroDAO().ListaTarifario(nCodAge, psCategoria, nPrestamo);
                    if (oTarifario.size() > 0) {
                        nTasaComp = oTarifario.get(0).nTasaComp;
                    } else {
                        nTasaComp = 0.00;
                    }
                }
            }
        }

        return  nTasaComp;
    }

    public double RecuperaMontoMinimo(String psCategoria, int nCodAge){
        double  nValor;

        if(oListaAprobacion.get(0).nProd==6) {
            List<eTarifarioMicro> oTarifario;
            appDatabase = AppDatabas.getIntance(getContext());
            nValor = appDatabase.GetTarifarioMicroSemanalDAO().ListaTarifarioMontoMin(nCodAge, psCategoria);
        }else{
            if(oListaAprobacion.get(0).nProd==7 || oListaAprobacion.get(0).nProd==8 ) {
                List<eTarifarioMicro> oTarifario;
                appDatabase = AppDatabas.getIntance(getContext());
                nValor = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioMontoMin(nCodAge, psCategoria);

            }else {
                if(oListaAprobacion.get(0).nProd==10) {
                    List<eTarifarioMicro> oTarifario;
                    appDatabase = AppDatabas.getIntance(getContext());
                    nValor = appDatabase.GetTarifariomicroDAO().ListaTarifarioMontoMinCrediPlus(nCodAge,10);

                }else {
                    List<eTarifarioMicro> oTarifario;
                    appDatabase = AppDatabas.getIntance(getContext());
                    nValor = appDatabase.GetTarifariomicroDAO().ListaTarifarioMontoMin(nCodAge, psCategoria);
                }
            }
        }
        return nValor;
    }

    public double RecuperaMontoMaximo(String psCategoria,  int nCodAge){
        double  nValor;

        if(oListaAprobacion.get(0).nProd==6) {
            List<eTarifarioMicro> oTarifario;
            appDatabase = AppDatabas.getIntance(getContext());
            nValor = appDatabase.GetTarifarioMicroSemanalDAO().ListaTarifarioMontoMax(nCodAge, psCategoria);

        }else {

            if(oListaAprobacion.get(0).nProd==7 || oListaAprobacion.get(0).nProd==8 ) {

                List<eTarifarioMicro> oTarifario;
                appDatabase = AppDatabas.getIntance(getContext());
                nValor = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioMontoMax(nCodAge, psCategoria);


            }else {

                if(oListaAprobacion.get(0).nProd==10) {
                    List<eTarifarioMicro> oTarifario;
                    appDatabase = AppDatabas.getIntance(getContext());
                    nValor = appDatabase.GetTarifariomicroDAO().ListaTarifarioMontoMaxCrediPlus(nCodAge,10);
                }
                else {
                    List<eTarifarioMicro> oTarifario;
                    appDatabase = AppDatabas.getIntance(getContext());
                    nValor = appDatabase.GetTarifariomicroDAO().ListaTarifarioMontoMax(nCodAge, psCategoria);
                }
            }
        }
        return nValor;
    }

    public int RecuperaCuotasMin(String psCategoria, int nCodAge){
        int nValor;

        if(oListaAprobacion.get(0).nProd==6) {
            List<eTarifarioMicro> oTarifario;
            appDatabase = AppDatabas.getIntance(getContext());
            nValor = appDatabase.GetTarifarioMicroSemanalDAO().ListaTarifarioCuotasMin(nCodAge, psCategoria);

        }else {

            if(oListaAprobacion.get(0).nProd==7 || oListaAprobacion.get(0).nProd==8) {
                List<eTarifarioMicro> oTarifario;
                appDatabase = AppDatabas.getIntance(getContext());
                nValor = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioCuotasMin(nCodAge, psCategoria);

            }else {
                if(oListaAprobacion.get(0).nProd==10) {
                    List<eTarifarioMicro> oTarifario;
                    appDatabase = AppDatabas.getIntance(getContext());
                    nValor = appDatabase.GetTarifariomicroDAO().ListaTarifarioCuotasMinCrediPlus(nCodAge, 10);

                }else {
                    List<eTarifarioMicro> oTarifario;
                    appDatabase = AppDatabas.getIntance(getContext());
                    nValor = appDatabase.GetTarifariomicroDAO().ListaTarifarioCuotasMin(nCodAge, psCategoria);
                }
            }
        }
        return nValor;
    }

    public void CierraAprobacion(){
        appDatabase = AppDatabas.getIntance(getContext());
        oListaAprobacion=appDatabase.GetAprobacionDAO().ListaAprobacionesXDoc(sDoc);
        oListaAprobacion.get(0).cComentario=txtcomentario.getText().toString().trim();
        if(swresultado.isChecked()){
            oListaAprobacion.get(0).nResultado=1;
        }else{
            oListaAprobacion.get(0).nResultado=2;
        }

        appDatabase.GetAprobacionDAO().update(oListaAprobacion.get(0));
        appDatabase.GetAprobacionDAO().delete(oListaAprobacion.get(0));

    }

    public int RecuperaCuotasMax(String psCategoria,  int nCodAge){
        int nValor;

        if(oListaAprobacion.get(0).nProd==6) {
            List<eTarifarioMicro> oTarifario;
            appDatabase = AppDatabas.getIntance(getContext());
            nValor = appDatabase.GetTarifarioMicroSemanalDAO().ListaTarifarioCuotasMax(nCodAge, psCategoria);

        }else {

            if(oListaAprobacion.get(0).nProd==7 || oListaAprobacion.get(0).nProd==8 ) {

                List<eTarifarioMicro> oTarifario;
                appDatabase = AppDatabas.getIntance(getContext());
                nValor = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioCuotasMax(nCodAge, psCategoria);

            } else {
                if(oListaAprobacion.get(0).nProd==10) {
                    List<eTarifarioMicro> oTarifario;
                    appDatabase = AppDatabas.getIntance(getContext());
                    nValor = appDatabase.GetTarifariomicroDAO().ListaTarifarioCuotasMaxCrediPlus(nCodAge, 10);

                }else {
                    List<eTarifarioMicro> oTarifario;
                    appDatabase = AppDatabas.getIntance(getContext());
                    nValor = appDatabase.GetTarifariomicroDAO().ListaTarifarioCuotasMax(nCodAge, psCategoria);
                }
            }
        }
        return nValor;
    }

    public void BotonEnviar(){

        if(!ValidaDatos()){
            return;
        }

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
        builder.setMessage("Se va a Enviar el Resultado al Sistsema, Está seguro que Desea Continuar?")
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface paramDialogInterface, int paramInt) {

                        if(swresultado.isChecked()){
                            EjecutaAprobacion();
                        }else{
                            EjecutaRechazo();
                        }

                    }
                })
                .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface paramDialogInterface, int paramInt) {

                }
        });

        AlertDialog alert = builder.create();
        alert.show();


    }

    public void EnviarAVerificacion(){
        appDatabase = AppDatabas.getIntance(getContext());
        oListaAprobacion=appDatabase.GetAprobacionDAO().ListaAprobacionesXDoc(sDoc);

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=82;
        CC.sToken="";
        CC.sCodUsu=G.GetUser();
        CC.nCodcred=oListaAprobacion.get(0).ncodcred;

        this.pd = ProgressDialog.show(getContext(), "Procesando", "Espere unos segundos...", true, false);


        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                if (pd != null) {
                    pd.dismiss();
                }

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if(oNegResp.nResultado==1){

                    txtverif.setText("SI");
                    cmdenviaverif.setVisibility(View.GONE);
                    appDatabase = AppDatabas.getIntance(getContext());
                    appDatabase.GetAprobacionDAO().ActualizaVerificacion(1,sDoc);


                    AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                    builder.setMessage(S)
                            .setTitle("Atención!!")
                            .setCancelable(false)
                            .setNeutralButton("Aceptar",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {

                                        }
                                    });
                    AlertDialog alert = builder.create();
                    alert.show();


                }else{

                    AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                    builder.setMessage(S)
                            .setTitle("Atención!!")
                            .setCancelable(false)
                            .setNeutralButton("Aceptar",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {
                                            dialog.cancel();
                                        }
                                    });
                    AlertDialog alert = builder.create();
                    alert.show();

                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                if (pd != null) {
                    pd.dismiss();
                }

                if (t instanceof IOException){

                    Toast.makeText(getContext(),"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(getContext(),t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(getContext(),"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }


            }


        });


    }

    public boolean ValidaDatos(){

        if(ArrGestor.size()==0) {
            AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
            builder.setMessage("No Existen Gestores de Cobranza ara Asignar")
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();

            cbogestor.requestFocus();
            return  false;
        }


        return  true;
    }

    public void EjecutaAprobacion(){



        appDatabase = AppDatabas.getIntance(getContext());
        oListaAprobacion=appDatabase.GetAprobacionDAO().ListaAprobacionesXDoc(sDoc);

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=62;
        CC.sToken="";
        CC.sCodUsu=G.GetUser();
        CC.oAprobacion=new clsAprobacionRegistro();
        CC.oAprobacion.psCodage=String.valueOf(oListaAprobacion.get(0).nCodAge);
        CC.oAprobacion.psCodCred=String.valueOf(oListaAprobacion.get(0).ncodcred);;
        CC.oAprobacion.psComentario=txtcomentario.getText().toString().trim();
        CC.oAprobacion.psPrestamo=TxtMontoPres.getText().toString().trim();
        CC.oAprobacion.psCuotas=TxtNumCuotas.getText().toString().trim();
        CC.oAprobacion.psMontoCuota=txtmontocuota.getText().toString().trim();
        CC.oAprobacion.psCodUsu=G.GetUser();
        CC.oAprobacion.pnCodTamNeg="2";
        CC.oAprobacion.cCodusuCob=cbogestor.getSelectedItem().toString().trim();

        if (swsietedias.isChecked()){
            CC.nCampSinInt=1;
        }else{
            CC.nCampSinInt=0;
        }

        this.pd = ProgressDialog.show(getContext(), "Procesando", "Espere unos segundos...", true, false);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                if (pd != null) {
                    pd.dismiss();
                }

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if(oNegResp.nResultado==1){
                    CierraAprobacion();
                    txtcomentario.setEnabled(false);
                    cmdresultado.setEnabled(false);
                    AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                    builder.setMessage(S)
                            .setTitle("Atención!!")
                            .setCancelable(false)
                            .setNeutralButton("Aceptar",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {
                                            RecuperaDatos();
                                        }
                                    });
                    AlertDialog alert = builder.create();
                    alert.show();


                }else{

                    AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                    builder.setMessage(S)
                            .setTitle("Atención!!")
                            .setCancelable(false)
                            .setNeutralButton("Aceptar",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {
                                            dialog.cancel();
                                        }
                                    });
                    AlertDialog alert = builder.create();
                    alert.show();

                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                if (pd != null) {
                    pd.dismiss();
                }

                if (t instanceof IOException){

                    Toast.makeText(getContext(),"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(getContext(),t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(getContext(),"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }


            }


        });


    }

    public void EjecutaRechazo(){

        appDatabase = AppDatabas.getIntance(getContext());
        oListaAprobacion=appDatabase.GetAprobacionDAO().ListaAprobacionesXDoc(sDoc);

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=63;
        CC.sToken="";
        CC.sCodUsu=G.GetUser();
        CC.nCodAge=oListaAprobacion.get(0).nCodAge;
        CC.nCodcred=oListaAprobacion.get(0).ncodcred;
        this.pd = ProgressDialog.show(getContext(), "Procesando", "Espere unos segundos...", true, false);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                if (pd != null) {
                    pd.dismiss();
                }


                S=response.body().sRespuesta;
                oNegResp=response.body();

                if(oNegResp.nResultado==1){

                    CierraAprobacion();

                    AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                    builder.setMessage(S)
                            .setTitle("Atención!!")
                            .setCancelable(false)
                            .setNeutralButton("Aceptar",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {
                                            RecuperaDatos();
                                        }
                                    });
                    AlertDialog alert = builder.create();
                    alert.show();


                }else{

                    AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                    builder.setMessage(S)
                            .setTitle("Atención!!")
                            .setCancelable(false)
                            .setNeutralButton("Aceptar",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {
                                            dialog.cancel();
                                        }
                                    });
                    AlertDialog alert = builder.create();
                    alert.show();

                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                if (pd != null) {
                    pd.dismiss();
                }

                if (t instanceof IOException){

                    Toast.makeText(getContext(),"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(getContext(),t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(getContext(),"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }


            }

        });

    }

    public void RecuperaCuotaONLINE(){

        appDatabase = AppDatabas.getIntance(getContext());
        oListaAprobacion=appDatabase.GetAprobacionDAO().ListaAprobacionesXDoc(sDoc);

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=43;
        CC.sToken="";
        CC.cDoc=sDoc;
        CC.sCodUsu=G.GetUser();
        CC.nCodAge=Integer.valueOf(G.sCodAge);


        CC.nProd=oListaAprobacion.get(0).nProd;

        CC.cCodCat="C";

        EditText txtData = (EditText) view.findViewById(R.id.TxtMontoPres);
        CC.nPrestamo=Double.valueOf(txtData.getText().toString());

        //***********************

        txtData = (EditText) view.findViewById(R.id.TxtNumCuotas);

        CC.nCuotas=Integer.valueOf( txtData.getText().toString());


        if (swsietedias.isChecked()){
            CC.nCampSinInt=1;
        }else{
            CC.nCampSinInt=0;
        }

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                LblMontoCuota.setText(oNegResp.sRespuesta);
                txttasa.setText(String.valueOf(oNegResp.nTasaComp));

                txtprestamo.setText(TxtMontoPres.getText().toString());
                txtnumcuotas2.setText(TxtNumCuotas.getText().toString());

                if(G.isNumeric(LblMontoCuota.getText().toString())){
                    txtmontocuota.setText(oNegResp.sRespuesta);
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){
                    Toast.makeText(getContext(),"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(getContext(),t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(getContext(),"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }

            }
        });

    }


}
