package com.example.nsilva.miapp1.fragment;

import android.app.ProgressDialog;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;

import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.Constantes;
import com.example.nsilva.miapp1.EvaluacionNueva;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.adaptador.clsAdapterEntidad;
import com.example.nsilva.miapp1.adaptador.clsAdapterRubro;
import com.example.nsilva.miapp1.clsAdapterListaFotos;
import com.example.nsilva.miapp1.clsProductoServ;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.Rubro;
import com.example.nsilva.miapp1.entidad.dEntidad;
import com.example.nsilva.miapp1.entidad.dFotos;
import com.example.nsilva.miapp1.entidad.dProductosServ;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;
import com.example.nsilva.miapp1.entidad.eNegocio;
import com.example.nsilva.miapp1.entidad.eNegocioEntidades;
import com.example.nsilva.miapp1.entidad.eNegocioImagenes;
import com.example.nsilva.miapp1.entidad.eNegocioRubros;
import com.example.nsilva.miapp1.entidad.ePersona;
import com.example.nsilva.miapp1.entidad.eVerificacionCliente;
import com.example.nsilva.miapp1.entidad.eVerificacionClienteImagenes;
import com.example.nsilva.miapp1.entidad.eZona;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class fradatosnegocio extends Fragment {
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    AppDatabas appDatabase;
    ClaseGlobal G;
    int nCodCred;
    List<eVerificacionCliente> oVerificacionCliente;
    List<eVerificacionClienteImagenes> oVerificacionClienteImagenes;
    String sDoc;
    int nModoCSolicitud = 0;

    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    public static final int REQUEST_OBTENER_UBICACION = 2000;
    public List<String> ArrZonas;
    public List<String> ArrDistritos;
    public List<String> ArrProv;
    public List<String> ArrDpto;
    public List<String> ArrActEcon;
    public List<String> ArrTiposFotos;
    public String psNuevo;
    public String sCodEval;
    public String vDoc;
    public LocationManager locationManager;
    public Double Latitud;
    public Double Longitud;
    private String mDirAbsoluto = null;
    Uri selectedImage;
    ArrayList<dFotos> ListaFotos;
    ArrayList<dProductosServ> ListaProductosServ;
    ArrayList<clsProductoServ> ListaProdServ;
    Spinner cbotipofoto;
    TextView TxtDoc;
    TextView lblCLiente;
    TextView lbllatitud;
    TextView lbllongitud;
    EditText TxtRazonSoc;
    EditText TxtDirNeg;
    EditText txtRef;
    Spinner cbodep;
    Spinner cboprov;
    Spinner cboDist;
    Spinner cboZona;
    Spinner cboActEcon;
    EditText TxtFecNeg;
    EditText TxtNumTrab;
    EditText TxtGastoMenFam;
    EditText TxtGastoMenNeg;
    RecyclerView lsfotos;
    RecyclerView  lsventas;
    EditText txtinventario;
    EditText txtefectivo;
    EditText txtmaqyequip;
    EditText txtmontobueno;
    EditText txtnumdiabueno;
    EditText txtmontonormal;
    EditText txtalquiler;
    EditText txtservicios;
    EditText txtotros;
    EditText txthijos;
    EditText txtalimentacion;
    EditText txttransportefam;
    EditText txtalquilerfam;
    EditText txtserviciosfam;
    EditText txtcomentarios;
    EditText txtotrosingresos;
    EditText txtcomentariosotrosingresos;
    Switch swtrabajoinformal;
    LinearLayout llynroinformales;
    LinearLayout llymontoinformales;
    EditText txtnroinformales;
    EditText txtmontoinformales;
    public boolean bCargaDatos=false;
    public static final int MY_PERMISSIONS_REQUEST_READ_EXTERNAL_STORAGE = 123;

    RecyclerView rvRubros;
    Button btnAgregarRubro;
    clsAdapterRubro adapterRubro;
    EditText etUtilidadBrutaTotal;
    EditText etOtrosIngresos;
    EditText etGasFamOtros;
    EditText etCostOpeTransporte;
    RecyclerView rvFinancieras;
    Button btnAgregarFinancieras;
    clsAdapterEntidad adapterEntidad;
    EditText etDeudasFinTotal;
    EditText etGastosNegocio;
    EditText etGastosTotalFam;
    EditText etUtilidadNetaTotal;
    EditText etEndeudamientoMax;
    TextView tvAsumeCuotaDiaria;
    TextView tvAsumeSemanal;
    TextView tvAsumeCatorcenal;
    TextView tvAsumeMensual;
    ArrayList<dEntidad> ListaEntidades;
    ArrayList<Rubro> ListaNegociosRubro;
    TextView tvEndeudamiento;

    public fradatosnegocio() {
        // Required empty public constructor
    }

    public static fradatosnegocio newInstance(String param1, String param2) {
        fradatosnegocio fragment = new fradatosnegocio();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        if (getArguments() != null) {
            nCodCred = getArguments().getInt("ncodcred");
            sDoc = getArguments().getString("sdoc");
            G=(ClaseGlobal) getArguments().getSerializable("claseglobal");
            nModoCSolicitud = getArguments().getInt("nCSolicitud");
            oNegResp = (outNegocio) getArguments().getSerializable("oSolicitud");
        }
        super.onCreate(savedInstanceState);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view;
        view = inflater.inflate( R.layout.fragment_fradatosnegocio, container, false );

        bCargaDatos=true;

        TxtDoc= view.findViewById(R.id.TxtDoc);
        lblCLiente=view.findViewById(R.id.lblCLiente);
        TxtRazonSoc=view.findViewById(R.id.TxtRazonSoc);
        TxtDirNeg=view.findViewById(R.id.TxtDirNeg);
        txtRef=view.findViewById(R.id.txtRef);
        cbodep=view.findViewById(R.id.cbodep);
        cboprov=view.findViewById(R.id.cboprov);
        cboDist=view.findViewById(R.id.cboDist);
        cboZona=view.findViewById(R.id.cboZona);
        cboActEcon=view.findViewById(R.id.cboActEcon);
        TxtFecNeg=view.findViewById(R.id.TxtFecNeg);
        txtefectivo=view.findViewById(R.id.txtefectivo);
        txtinventario=view.findViewById(R.id.txtinventario);
        txtmaqyequip=view.findViewById(R.id.txtmaqyequip);
        txtmontobueno=view.findViewById(R.id.txtmontobueno);
        txtnumdiabueno=view.findViewById(R.id.txtnumdiabueno);
        txtmontonormal=view.findViewById(R.id.txtmontonormal);
        txtalquiler=view.findViewById(R.id.txtalquiler);
        txtservicios=view.findViewById(R.id.txtservicios);
        txtotros=view.findViewById(R.id.txtotros);
        txthijos=view.findViewById(R.id.txthijos);
        txtalimentacion=view.findViewById(R.id.txtalimentacion);
        txttransportefam=view.findViewById(R.id.txttransportefam);
        txtalquilerfam=view.findViewById(R.id.txtalquilerfam);
        txtserviciosfam=view.findViewById(R.id.txtserviciosfam);
        txtcomentarios=view.findViewById(R.id.txtcomentarios);
        lbllongitud=view.findViewById(R.id.lbllongitud);
        lbllatitud=view.findViewById(R.id.lbllatitud);
        txtotrosingresos = view.findViewById(R.id.txtotrosingresos);
        txtcomentariosotrosingresos = view.findViewById(R.id.txtcomentariosotrosingresos);
        swtrabajoinformal = view.findViewById( R.id.swtrabajoinformal );
        llynroinformales = view.findViewById( R.id.llynroinformales );
        llymontoinformales = view.findViewById( R.id.llymontoinformales );
        txtnroinformales = view.findViewById( R.id.txtnroinformales );
        txtmontoinformales = view.findViewById( R.id.txtmontoinformales );

        rvRubros = view.findViewById(R.id.rvRubros);
        btnAgregarRubro = view.findViewById( R.id.btnAgregarRubro );
        etUtilidadBrutaTotal = view.findViewById(R.id.etUtilidadBrutaTotal);
        etOtrosIngresos = view.findViewById(R.id.etOtrosIngresos);
        etGasFamOtros = view.findViewById(R.id.etGasFamOtros);
        etCostOpeTransporte = view.findViewById(R.id.etCostOpeTransporte);
        rvFinancieras = view.findViewById(R.id.rvFinancieras);
        btnAgregarFinancieras = view.findViewById( R.id.btnAgregarFinancieras );
        etDeudasFinTotal = view.findViewById(R.id.etDeudasFin);
        etGastosNegocio = view.findViewById(R.id.etGastosNegocio);
        etGastosTotalFam = view.findViewById(R.id.etGastosFam);
        etUtilidadNetaTotal = view.findViewById(R.id.etUtilidadNetaTotal);
        etEndeudamientoMax = view.findViewById(R.id.etEndeudamientoMax);
        tvAsumeCuotaDiaria = view.findViewById(R.id.tvAsumeCuotaDiaria);
        tvAsumeSemanal = view.findViewById(R.id.tvAsumeSemanal);
        tvAsumeCatorcenal = view.findViewById(R.id.tvAsumeCatorcenal);
        tvAsumeMensual = view.findViewById(R.id.tvAsumeMensual);
        tvEndeudamiento = view.findViewById(R.id.tvEndeudamiento);

        appDatabase = AppDatabas.getIntance( getContext() );
        double porc = Double.parseDouble( appDatabase.GetVarnegocioDAO().getVarnegocio( Constantes.VARNEGOCIO_PORC_ENDEUDAMIENTO_MAX ).cCodVal );
        tvEndeudamiento.setText( "Endeudamiento Máximo " + porc + "% :" );

        ListaNegociosRubro = new ArrayList<>();
        adapterRubro = new clsAdapterRubro( ListaNegociosRubro, new clsAdapterRubro.OnRubroAction() {
            @Override
            public void onEdit(Rubro rubro, int position) {
                mostrarDialogoView(rubro, position);
            }
            @Override
            public void onDelete(int position) {
            }
        },data -> Log.d("RV", "Rubros actuales: " + data.size())
                ,false
        );
        rvRubros.setLayoutManager(new LinearLayoutManager(getContext()));
        rvRubros.setAdapter(adapterRubro);


        ListaEntidades = new ArrayList<>();
        List<dEntidad> entidad = new ArrayList<>();
        adapterEntidad = new clsAdapterEntidad(entidad, new clsAdapterEntidad.OnEntidadAction() {
            @Override
            public void onEdit(dEntidad entidad, int position) {

            }

            @Override
            public void onDelete(int position) {
            }
        },data -> Log.d("RV", "Entidades actuales: " + data.size())
        );
        rvFinancieras.setLayoutManager(new LinearLayoutManager(getContext()));
        rvFinancieras.setAdapter(adapterEntidad);

        RecuperaDatoCliente( sDoc );

        return view;
    }

    public void RecuperaDatoCliente( String cDoc ) {
        String sCodZona;
        appDatabase = AppDatabas.getIntance( getContext() );

        TxtDoc.setText( cDoc );
        List<ePersona> P;
        P = appDatabase.GetPersonaDAO().ListaPersona( cDoc.trim() );
        List<eNegocio> N;
        N = appDatabase.GetNegocioDAO().ListaNegocio( cDoc.trim() );

        HabilitaPantalla(false );

        if (P != null) {
            if (P.size() > 0) {

                lblCLiente.setText("Cliente : " + P.get(0).cNombres + " " + P.get(0).cApellidos);

                if (N.size()>0) {

                    TxtRazonSoc.setText(N.get(0).cRazonSocial);
                    TxtDirNeg.setText(N.get(0).cDirecNeg);
                    txtRef.setText(N.get(0).cRefDirecNeg);

                    CargaActividadEconomica();

                    sCodZona = N.get(0).cCodZona.substring(0, 2) + "0000000000";

                    cbodep.setOnItemSelectedListener(null);
                    CargaDepartamentos();
                    ArrayAdapter adapter = new ArrayAdapter<>( getContext(),
                            android.R.layout.simple_spinner_dropdown_item, ArrDpto);
                    cbodep.setAdapter(adapter);
                    int i;
                    for (i = 0; i < cbodep.getCount(); i++) {

                        if (cbodep.getItemAtPosition(i).toString().substring(cbodep.getItemAtPosition(i).toString().length() - 15).trim().compareTo(sCodZona) == 0) {
                            cbodep.setSelection(i);
                            break;
                        }
                    }


                    sCodZona = N.get(0).cCodZona.substring(0, 4) + "00000000";
                    cboprov.setOnItemSelectedListener(null);
                    CargaProvincias(sCodZona);
                    adapter = new ArrayAdapter<>( getContext(),
                            android.R.layout.simple_spinner_dropdown_item, ArrProv);
                    cboprov.setAdapter(adapter);
                    for (i = 0; i < cboprov.getCount(); i++) {

                        if (cboprov.getItemAtPosition(i).toString().substring(cboprov.getItemAtPosition(i).toString().length() - 15).trim().compareTo(sCodZona) == 0) {
                            cboprov.setSelection(i);
                            break;
                        }
                    }


                    sCodZona = N.get(0).cCodZona.substring(0, 6) + "000000";
                    cboDist.setOnItemSelectedListener(null);
                    CargaDistritos(sCodZona);
                    adapter = new ArrayAdapter<>( getContext(),
                            android.R.layout.simple_spinner_dropdown_item, ArrDistritos);
                    cboDist.setAdapter(adapter);
                    for (i = 0; i < cboDist.getCount(); i++) {

                        if (cboDist.getItemAtPosition(i).toString().substring(cboDist.getItemAtPosition(i).toString().length() - 15).trim().compareTo(sCodZona) == 0) {
                            cboDist.setSelection(i);
                            break;
                        }
                    }

                    sCodZona = N.get(0).cCodZona;
                    cboZona.setOnItemSelectedListener(null);
                    CargaZonas(sCodZona);
                    adapter = new ArrayAdapter<>( getContext(),
                            android.R.layout.simple_spinner_dropdown_item, ArrZonas);
                    cboZona.setAdapter(adapter);
                    for (i = 0; i < cboZona.getCount(); i++) {

                        if (cboZona.getItemAtPosition(i).toString().substring(cboZona.getItemAtPosition(i).toString().length() - 15).trim().compareTo(sCodZona) == 0) {
                            cboZona.setSelection(i);
                            break;
                        }
                    }

                    for (i = 0; i < cboActEcon.getCount(); i++) {

                        if (cboActEcon.getItemAtPosition(i).toString().substring(cboActEcon.getItemAtPosition(i).toString().length() - 15).trim().compareTo(N.get(0).cCodActEcon) == 0) {
                            cboActEcon.setSelection(i);
                            break;
                        }
                    }

                    SimpleDateFormat FM;
                    FM = new SimpleDateFormat("dd/MM/yyyy");
                    TxtFecNeg.setText(FM.format(N.get(0).dFechaIniNeg));

                    txtefectivo.setText(String.valueOf(N.get(0).nCajaEfectivo));
                    txtinventario.setText(String.valueOf(N.get(0).nMontoInventario));
                    txtmaqyequip.setText(String.valueOf(N.get(0).nMaquinYEquipos));
                    txtalquiler.setText(String.valueOf(N.get(0).nGastoAlquiler));
                    txtservicios.setText(String.valueOf(N.get(0).nMontoServicios));
                    txtotros.setText(String.valueOf(N.get(0).nOtros));
                    txthijos.setText(String.valueOf(N.get(0).nNumHijos));
                    txtalimentacion.setText(String.valueOf(N.get(0).nGasFamAlimentac));
                    txttransportefam.setText(String.valueOf(N.get(0).nGasFamTransporte));
                    txtalquilerfam.setText(String.valueOf(N.get(0).nGasFamAlquiler));
                    txtserviciosfam.setText(String.valueOf(N.get(0).nGasFamServicios));
                    txtcomentarios.setText(String.valueOf(N.get(0).cComentarios));
                    txtmontobueno.setText(String.valueOf(N.get(0).nMontoDBueno));
                    txtnumdiabueno.setText(String.valueOf(N.get(0).nNroDBuenoSeman));
                    txtmontonormal.setText(String.valueOf(N.get(0).nMontoDiaNormal));
                    txtcomentariosotrosingresos.setText(String.valueOf(N.get(0).cComentariosOtrosIngresos));
                    txtotrosingresos.setText(String.valueOf(N.get(0).nOtrosIngresos));
                    //lbllatitud.setText(String.valueOf(N.get(0).nLatitud));
                    //lbllongitud.setText(String.valueOf(N.get(0).nLongitud));
                    txtnroinformales.setText(String.valueOf(N.get(0).nNroInformales));
                    txtmontoinformales.setText(String.valueOf(N.get(0).nMontoInformales));
                    swtrabajoinformal.setChecked( getChecked( N.get(0).nTrabajaConInformales ) );
                    //cbodep.setOnItemSelectedListener(this);
                    //cboprov.setOnItemSelectedListener(this);
                    //cboDist.setOnItemSelectedListener(this);

                    // mdipas diciembre

                    etGasFamOtros.setText( String.valueOf(N.get(0).nGasFamOtros));
                    etCostOpeTransporte.setText( String.valueOf(N.get(0).nCosOpeTransp));
                    etUtilidadBrutaTotal.setText( String.valueOf(N.get(0).nUtilidadBrutaTotal));
                    etGastosNegocio.setText( String.valueOf(N.get(0).nGastosNegocio));
                    etGastosTotalFam.setText( String.valueOf(N.get(0).nGastosTotalFam));
                    etDeudasFinTotal.setText( String.valueOf(N.get(0).nDeudasFinancieras));
                    etUtilidadNetaTotal.setText( String.valueOf(N.get(0).nUtilidadNetaTotal));
                    etEndeudamientoMax.setText( String.valueOf(N.get(0).nEndeudamientoMax));
                    tvAsumeCuotaDiaria.setText( String.valueOf(N.get(0).nAsumeCuotaDiaria));
                    tvAsumeSemanal.setText( String.valueOf(N.get(0).nAsumeSemanal));
                    tvAsumeCatorcenal.setText( String.valueOf(N.get(0).nAsumeCatorcenal));
                    tvAsumeMensual.setText( String.valueOf(N.get(0).nAsumeMensual));

                    List<eNegocioRubros> lista;
                    lista = appDatabase.GetNegociosRubrosDAO().ListaNegocioRubroEval( N.get(0).nCodEval );
                    ListaNegociosRubro = new ArrayList<>();
                    Rubro rubro;
                    for (i = 0; i <= lista.size() - 1; i++) {
                        rubro = new Rubro( lista.get(i).nombre, lista.get(i).ventaDiariaDN, lista.get(i).ventaDiariaDB, lista.get(i).ventaSemanalDN,
                                lista.get(i).ventaSemanalDB,
                                lista.get(i).ventaMensualDN,
                                lista.get(i).ventaMensualDB,
                                lista.get(i).CostoPorcDN,
                                lista.get(i).CostoPorcDB,
                                lista.get(i).CostoDN,
                                lista.get(i).CostoDB,
                                lista.get(i).UtilidadPorcDN,
                                lista.get(i).UtilidadPorcDB,
                                lista.get(i).UtilidadDN,
                                lista.get(i).UtilidadDB,
                                lista.get(i).totalVentaMensual, lista.get(i).totalUtilidadMensual );
                        ListaNegociosRubro.add(rubro);
                    }
                    adapterRubro.addAll( ListaNegociosRubro );
                    rvRubros.scrollToPosition( adapterRubro.getItemCount() - 1);

                    List<eNegocioEntidades> listaE;
                    listaE = appDatabase.GetNegociosEntidadesDAO().ListaNegocioEntidadEval( N.get(0).nCodEval );
                    ListaEntidades = new ArrayList<>();
                    dEntidad entidadBD;
                    for (i = 0; i <= listaE.size() - 1; i++) {
                        entidadBD = new dEntidad( listaE.get(i).nombre, listaE.get(i).deuda );
                        ListaEntidades.add( entidadBD );
                    }
                    adapterEntidad.addAll( ListaEntidades );
                    rvFinancieras.scrollToPosition( adapterEntidad.getItemCount() - 1);
                    // end

                }

            }
        }
    }

    public void CargaDepartamentos(){

        try {

            appDatabase = AppDatabas.getIntance( getContext() );

            List<eZona> ListaDpto;
            ListaDpto=appDatabase.GetZonaDAO().ListaDepartamentos();

            Integer i;
            ArrDpto= new ArrayList<>();
            for (i=0;i<=ListaDpto.size()-1;i++){

                ArrDpto.add( String.format("%1$-100s",ListaDpto.get(i).cNomZona) +  ListaDpto.get(i).cCodZona);
            }

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    public void CargaProvincias(String psCodDep){



        try {

            appDatabase = AppDatabas.getIntance( getContext() );

            List<eZona> ListaDpto;
            ListaDpto=appDatabase.GetZonaDAO().ListaProvincias(psCodDep);
            ArrProv=new ArrayList<>();
            Integer i;
            for (i=0;i<=ListaDpto.size()-1;i++){

                ArrProv.add( String.format("%1$-100s",ListaDpto.get(i).cNomZona) +  ListaDpto.get(i).cCodZona);
            }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    public void CargaDistritos(String psCodProv){



        try {

            appDatabase = AppDatabas.getIntance( getContext() );

            List<eZona> ListaDpto;
            ListaDpto=appDatabase.GetZonaDAO().ListaDistritos(psCodProv);
            ArrDistritos=new ArrayList<>();
            Integer i;
            for (i=0;i<=ListaDpto.size()-1;i++){

                ArrDistritos.add( String.format("%1$-100s",ListaDpto.get(i).cNomZona) +  ListaDpto.get(i).cCodZona);
            }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    public void CargaZonas(String psCodZonas){

        try {

            appDatabase = AppDatabas.getIntance( getContext() );

            List<eZona> ListaDpto;
            ListaDpto=appDatabase.GetZonaDAO().ListaZonas(psCodZonas);
            ArrZonas=new ArrayList<>();
            Integer i;
            for (i=0;i<=ListaDpto.size()-1;i++){

                ArrZonas.add( String.format("%1$-100s",ListaDpto.get(i).cNomZona) +  ListaDpto.get(i).cCodZona);
            }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }



    }

    private boolean getChecked( int valor ){
        return valor == 1 ? true : false;
    }

    public void HabilitaPantalla(Boolean b){

        TxtDoc.setEnabled(b);
        lblCLiente.setEnabled(b);
        TxtRazonSoc.setEnabled(b);
        TxtDirNeg.setEnabled(b);
        cboDist.setEnabled(b);
        cboprov.setEnabled(b);
        cbodep.setEnabled(b);
        cboZona.setEnabled(b);
        cboActEcon.setEnabled(b);
        TxtFecNeg.setEnabled(b);
        txtefectivo.setEnabled(b);
        txtinventario.setEnabled(b);
        txtmaqyequip.setEnabled(b);
        txtmontobueno.setEnabled(b);
        txtnumdiabueno.setEnabled(b);
        txtmontonormal.setEnabled(b);
        txtalquiler.setEnabled(b);
        txtservicios.setEnabled(b);
        txtotros.setEnabled(b);
        txthijos.setEnabled(b);
        txtalimentacion.setEnabled(b);
        txttransportefam.setEnabled(b);
        txtalquilerfam.setEnabled(b);
        txtserviciosfam.setEnabled(b);
        txtcomentarios.setEnabled(b);
        txtRef.setEnabled(b);
        txtotrosingresos.setEnabled(b);
        txtcomentariosotrosingresos.setEnabled(b);
        swtrabajoinformal.setEnabled(b);
        txtnroinformales.setEnabled(b);
        txtmontoinformales.setEnabled(b);
        etGasFamOtros.setEnabled(b);
        etCostOpeTransporte.setEnabled(b);
    }

    public void CargaActividadEconomica(){

        appDatabase = AppDatabas.getIntance( getContext() );
        List<eCatalogocodigos> Cat;
        Cat=appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(1004,"1004");
        ArrActEcon=new ArrayList<>();

        Integer i;
        for (i=0;i<=Cat.size()-1;i++){
            ArrActEcon.add(String.format("%1$-100s",Cat.get(i).cDescripcion)+Cat.get(i).cValor);
        }

        ArrayAdapter adapter = new ArrayAdapter<>( getContext(), android.R.layout.simple_spinner_dropdown_item, ArrActEcon);
        cboActEcon.setAdapter(adapter);

    }

    @Override
    public void onStart() {
        super.onStart();
    }

    private void mostrarDialogoEditarEntidad(dEntidad entidad, int position) {
        View view = LayoutInflater.from(getContext()).inflate( R.layout.dialog_add_financiera, null);
        EditText etNombreFin  = view.findViewById(R.id.etNombreFin);
        EditText etDeudaFin = view.findViewById(R.id.etDeudaFin);
        // precargar datos
        etNombreFin.setText( String.valueOf( entidad.nombre));
        etDeudaFin.setText(String.valueOf( entidad.deuda ));
        AlertDialog dialog = new AlertDialog.Builder(getContext())
                .setTitle("Entidad Registrada")
                .setView(view)
                .setNegativeButton("ACEPTAR", null)
                .create();
        dialog.setOnShowListener(d -> {
        });
        dialog.show();
    }
    private double parseDoubleSafe(EditText et) {
        try {
            String v = et.getText().toString().trim();
            if (v.isEmpty()) return 0;
            return Double.parseDouble(v);
        } catch (Exception e) {
            return 0;
        }
    }

    private void mostrarDialogoView(Rubro rubro, int position) {

        View view = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_rubro, null);

        EditText etNombre   = view.findViewById(R.id.etNombreRubro);
        EditText etVentaNormal = view.findViewById(R.id.etVentaNormal);
        EditText etPorcUtilidadDN = view.findViewById(R.id.etPorcUtilidadDN);
        TextView tvVentaSemanalDN = view.findViewById(R.id.tvVentaSemanalDN);
        TextView tvVentaMensualDN = view.findViewById(R.id.tvVentaMensualDN);
        TextView tvCostoPorcDN = view.findViewById(R.id.tvCostoPorcDN);
        TextView tvCostoDN = view.findViewById(R.id.tvCostoDN);
        TextView tvUtilidadDN = view.findViewById(R.id.tvUtilidadDN);
        EditText etVentaBueno = view.findViewById(R.id.etVentaBueno);
        EditText etPorcUtilidadDB = view.findViewById(R.id.etPorcUtilidadDB);
        TextView tvVentaSemanalDB = view.findViewById(R.id.tvVentaSemanalDB);
        TextView tvVentaMensualDB = view.findViewById(R.id.tvVentaMensualDB);
        TextView tvCostoPorcDB = view.findViewById(R.id.tvCostoPorcDB);
        TextView tvCostoDB = view.findViewById(R.id.tvCostoDB);
        TextView tvUtilidadDB = view.findViewById(R.id.tvUtilidadDB);
        TextView tvTotalUtilidadMensual = view.findViewById(R.id.tvTotalUtilidadMensual);
        TextView tvTotalVentasMensual = view.findViewById( R.id.tvTotalVentasMensual );

        // precargar datos
        etNombre.setText(String.valueOf(rubro.nombre));
        etVentaNormal.setText(String.valueOf(rubro.ventaDiariaDN));
        etVentaBueno.setText( String.valueOf( rubro.ventaDiariaDB ) );
        etPorcUtilidadDB.setText( String.valueOf(rubro.UtilidadPorcDB));
        etPorcUtilidadDN.setText( String.valueOf(rubro.UtilidadPorcDN));

        tvVentaSemanalDN.setText(String.valueOf(rubro.ventaSemanalDN));
        tvVentaMensualDN.setText(String.valueOf(rubro.ventaMensualDN));
        tvCostoPorcDN.setText(String.valueOf(rubro.CostoPorcDN  + "%" ));
        tvCostoDN.setText(String.valueOf(rubro.CostoDN));
        tvUtilidadDN.setText(String.valueOf(rubro.UtilidadDN));
        tvVentaSemanalDB.setText(String.valueOf(rubro.ventaSemanalDB));
        tvVentaMensualDB.setText(String.valueOf(rubro.ventaMensualDB));
        tvCostoPorcDB.setText(String.valueOf(rubro.CostoPorcDB  + "%"));
        tvCostoDB.setText(String.valueOf(rubro.CostoDB));
        tvUtilidadDB.setText(String.valueOf(rubro.UtilidadDB));
        tvTotalUtilidadMensual.setText(String.valueOf(rubro.totalUtilidadMensual));
        tvTotalVentasMensual.setText(String.valueOf(rubro.totalVentaMensual));

        AlertDialog dialog = new AlertDialog.Builder(getContext() )
                .setTitle("Editar Rubro")
                .setView(view)
                .setNegativeButton("ACEPTAR", null)
                .create();
        dialog.show();
    }

}
