package com.example.nsilva.miapp1.fragment;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;
import com.example.nsilva.miapp1.entidad.eTarifarioMicro;
import com.example.nsilva.miapp1.entidad.eTarifarioMicroJuniorSemanal;
import com.example.nsilva.miapp1.entidad.eTarifarioMicroSemanal;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.solcredpyme;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link frasimuladorlibre#newInstance} factory method to
 * create an instance of this fragment.
 */
public class frasimuladorlibre extends Fragment {
    ClaseGlobal G;
    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;
    String sDNI;

    EditText txtdni;
    Button cmdbuscar;
    TextView txtcliente;
    TextView txtTipoBancarizado;
    TextView txtCategoria;
    TextView txtresultadoampliacion;
    TextView txtresultadodiario;
    TextView txtresultadosemanal;
    TextView txtresultadosemanaljunior;
    TextView txtaplicadiario;
    TextView txtaplicasempeq;
    TextView txtaplicasemgrande;
    TextView txtaplicaparalelo;

    TextView txtprestamo;
    SeekBar skprestamo;
    TextView txtprestamomin;
    TextView txtprestamomax;
    TextView txtnumcuotas;
    SeekBar sknumcuotas;
    TextView txtcuotasmin;
    TextView txtcuotasmax;
    TextView txtmontocuota;
    TextView txttasa;
    TextView txtinteres;
    TextView txtigv;
    TextView txttotal;
    TextView txtprod;
    TextView txtresultadoparalelo;
    Button cmdloquiere;
    Button cmdnoloquiere;
    Fragment fragment;
    String sTipoPrecalif;
    EditText txttasamanual;
    Spinner cboproductos;
    List<eCatalogocodigos> ListaCat;

    TextView txtaplicacrediplus;
    TextView txtresultadocrediplus;
    Switch swsietedias;
    EditText TxtMontoPres;
    EditText TxtNumCuotas;
    Button cmdcalcular;

    public List<String> Categorias;


    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public frasimuladorlibre() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment frasimuladorlibre.
     */
    // TODO: Rename and change types and number of parameters
    public static frasimuladorlibre newInstance(String param1, String param2) {
        frasimuladorlibre fragment = new frasimuladorlibre();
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
            sDNI= getArguments().getString("sdoc");
            sTipoPrecalif= getArguments().getString("sTipoPrecalif");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view;
        view=inflater.inflate(R.layout.fragment_frasimuladorlibre, container, false);


        txtprod= (TextView)  view.findViewById(R.id.txtprod);
        txtcliente = (TextView)  view.findViewById(R.id.txtcliente);
        txtTipoBancarizado = (TextView)  view.findViewById(R.id.txtTipoBancarizado);
        txtCategoria = (TextView)  view.findViewById(R.id.txtCategoria);
        txtresultadoampliacion = (TextView)  view.findViewById(R.id.txtresultadoampliacion);
        txtresultadodiario = (TextView)  view.findViewById(R.id.txtresultadodiario);
        txtresultadosemanal = (TextView)  view.findViewById(R.id.txtresultadosemanal);
        txtresultadosemanaljunior = (TextView)  view.findViewById(R.id.txtresultadosemanaljunior);
        txtresultadoparalelo= (TextView)  view.findViewById(R.id.txtresultadoparalelo);
        txtaplicadiario = (TextView)  view.findViewById(R.id.txtaplicadiario);
        txtaplicasempeq = (TextView)  view.findViewById(R.id.txtaplicasempeq);
        txtaplicasemgrande = (TextView)  view.findViewById(R.id.txtaplicasemgrande);
        txtaplicaparalelo = (TextView)  view.findViewById(R.id.txtaplicaparalelo);
        txtprestamo = (TextView)  view.findViewById(R.id.txtprestamo);
        skprestamo = (SeekBar)  view.findViewById(R.id.skprestamo);
        txtprestamomin = (TextView)  view.findViewById(R.id.txtprestamomin);
        txtprestamomax = (TextView)  view.findViewById(R.id.txtprestamomax);
        txtnumcuotas = (TextView)  view.findViewById(R.id.txtnumcuotas);
        sknumcuotas = (SeekBar)  view.findViewById(R.id.sknumcuotas);
        txtcuotasmin = (TextView)  view.findViewById(R.id.txtcuotasmin);
        txtcuotasmax = (TextView)  view.findViewById(R.id.txtcuotasmax);
        txtmontocuota = (TextView)  view.findViewById(R.id.txtmontocuota);
        txttasa = (TextView)  view.findViewById(R.id.txttasa);
        txtinteres = (TextView)  view.findViewById(R.id.txtinteres);
        txtigv = (TextView)  view.findViewById(R.id.txtigv);
        txttotal = (TextView)  view.findViewById(R.id.txttotal);
        cmdloquiere = (Button)  view.findViewById(R.id.cmdloquiere);
        cmdnoloquiere = (Button)  view.findViewById(R.id.cmdnoloquiere);
        txttasamanual= (EditText)  view.findViewById(R.id.txttasamanual);
        cboproductos= (Spinner)  view.findViewById(R.id.cboproductos);
        txtaplicacrediplus = (TextView)  view.findViewById(R.id.txtaplicacrediplus);
        txtresultadocrediplus= (TextView)  view.findViewById(R.id.txtresultadocrediplus);
        swsietedias= (Switch)  view.findViewById(R.id.swsietedias);
        TxtMontoPres= (EditText) view.findViewById(R.id.TxtMontoPres);
        TxtNumCuotas= (EditText) view.findViewById(R.id.TxtNumCuotas);
        cmdcalcular = (Button)  view.findViewById(R.id.cmdcalcular);

        txtprod.setTextColor(Color.BLUE);

        appDatabase = AppDatabas.getIntance(getContext());
        ListaCat = appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(1019,"1019");
        List<String> ListaProductos= new ArrayList<String>();
        int i;
        for(i=0;i<=ListaCat.size()-1;i++){
            ListaProductos.add(ListaCat.get(i).cDescripcion);
        }

        ArrayAdapter adapter = new ArrayAdapter<String>(getContext(),
                android.R.layout.simple_spinner_dropdown_item, ListaProductos);
        cboproductos.setAdapter(adapter);


        if (getArguments() != null) {

            G=(ClaseGlobal) getArguments().getSerializable("claseglobal");

        }

        txttasamanual.setText("16.30");

        //RecuperaDatosTarifario();

        cboproductos.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view,
                                       int position, long id) {

                txtprod.setTextColor(Color.DKGRAY);
                txtprod.setText("PRODUCTO DESHABILITADO");

                if(Integer.valueOf(ListaCat.get(cboproductos.getSelectedItemPosition()).cValor)==3){
                    txtprod.setTextColor(Color.BLUE);
                    txtprod.setText("DIARIO");
                }

                if(Integer.valueOf(ListaCat.get(cboproductos.getSelectedItemPosition()).cValor)==6){
                    txtprod.setTextColor(Color.DKGRAY);
                    txtprod.setText("SEMANAL NEG GRANDE");
                }

                if(Integer.valueOf(ListaCat.get(cboproductos.getSelectedItemPosition()).cValor)==7){
                    txtprod.setTextColor(Color.MAGENTA);
                    txtprod.setText("SEMANAL NEG PEQUEÑO");
                }

                if(Integer.valueOf(ListaCat.get(cboproductos.getSelectedItemPosition()).cValor)==8){
                    txtprod.setTextColor(Color.RED);
                    txtprod.setText("CREDITO PARALELO SEMANAL");
                }

                if(Integer.valueOf(ListaCat.get(cboproductos.getSelectedItemPosition()).cValor)==10){
                    txtprod.setTextColor(Color.BLUE);
                    txtprod.setText("CREDIPLUS");
                }

                //RecuperaDatosTarifario();

            }
            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
                // TODO Auto-generated method stub

            }
        });



        RecuperaPreCalif(sDNI);

        cmdcalcular.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v) {
                RecuperaCuotaONLINE();
                return;
            }
        });

        cmdloquiere.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(Integer.valueOf(ListaCat.get(cboproductos.getSelectedItemPosition()).cValor)==3){
                    Intent intent = new Intent(getContext(), solcredpyme.class);
                    intent.putExtra("DatosGloables", G);
                    intent.putExtra("vDoc", sDNI);
                    intent.putExtra("sProd", "3");
                    intent.putExtra("nAmpliado", "0");

                    startActivity(intent);
                }
                if(Integer.valueOf(ListaCat.get(cboproductos.getSelectedItemPosition()).cValor)==7){
                    Intent intent = new Intent(getContext(), solcredpyme.class);
                    intent.putExtra("DatosGloables", G);
                    intent.putExtra("vDoc", sDNI);
                    intent.putExtra("sProd", "7");
                    intent.putExtra("nAmpliado", "0");

                    startActivity(intent);
                }
                if(Integer.valueOf(ListaCat.get(cboproductos.getSelectedItemPosition()).cValor)==6){
                    Intent intent = new Intent(getContext(), solcredpyme.class);
                    intent.putExtra("DatosGloables", G);
                    intent.putExtra("vDoc", sDNI);
                    intent.putExtra("sProd", "6");
                    intent.putExtra("nAmpliado", "0");

                    startActivity(intent);
                }

                if(Integer.valueOf(ListaCat.get(cboproductos.getSelectedItemPosition()).cValor)==8){
                    Intent intent = new Intent(getContext(), solcredpyme.class);
                    intent.putExtra("DatosGloables", G);
                    intent.putExtra("vDoc", sDNI);
                    intent.putExtra("sProd", "8");
                    intent.putExtra("nAmpliado", "0");

                    startActivity(intent);
                }

            }
        });

        cmdnoloquiere.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v) {
                getActivity().finish();
                return;
            }
        });


        return view;

    }

    public void ActualizaCuota(){

        int nRedondedo;



        Double nValorRed;

        nValorRed=Double.valueOf(txtprestamomin.getText().toString().trim());

        nValorRed=Double.valueOf(txtprestamomax.getText().toString().trim());

        Double nMontoCuota;
        Double nTasa;
        Double nPrestamo;
        int nCodAge;
        int nNumCuotas;
        int nProd;
        nCodAge=Integer.valueOf(G.sCodAge);
        nPrestamo=Double.valueOf(txtprestamo.getText().toString().trim());
        if(!isNumeric(txttasamanual.getText().toString().trim())){
            nTasa=0.00;
        }else {
            nTasa = Double.valueOf(txttasamanual.getText().toString().trim());
        }
        if(nTasa==0.00){
            Toast.makeText(getContext(),"No se Pudo encontrar la Tasa para este Crédito",Toast.LENGTH_SHORT).show();
            return;
        }

        nNumCuotas=Integer.valueOf(txtnumcuotas.getText().toString().trim());
        nProd=Integer.valueOf(ListaCat.get(cboproductos.getSelectedItemPosition()).cValor);

        if(nProd==3) {
            nMontoCuota = G.MontoCuota_2(nPrestamo, nNumCuotas, nTasa, 1, "1", nProd, 1);
        }else{
            if(nProd==10) {
                nMontoCuota = G.CuotaPeriodoFijo((nTasa * 1.18), 0.0, 0.0, Double.valueOf(nNumCuotas), nPrestamo, 30);
            }else {

                nMontoCuota = G.CuotaPeriodoFijo((nTasa * 1.18), 0.0, 0.0, Double.valueOf(nNumCuotas), nPrestamo, 7);
            }
        }
        //nMontoCuota=G.MontoCuota_2(nPrestamo,nNumCuotas,nTasa,1,"1",nProd,1 );
        DecimalFormat D=new DecimalFormat("######.##");
        if(nProd==10) {
            txtmontocuota.setText(D.format(nMontoCuota/20));
        }else{
            txtmontocuota.setText(D.format(nMontoCuota));
        }

        txttasa.setText(D.format(nTasa));

        int nNumcuotasCalc;
        Double nPrestamoCal;
        Double nInteresCal;
        nNumcuotasCalc=Integer.valueOf(txtnumcuotas.getText().toString().trim());
        nPrestamoCal=Double.valueOf(txtprestamo.getText().toString().trim());
        nInteresCal=nMontoCuota*nNumcuotasCalc-nPrestamoCal;
        nInteresCal=nInteresCal/(1+G.Igv);
        txtinteres.setText(D.format(nInteresCal));
        txtigv.setText(D.format(nInteresCal*G.Igv));
        txttotal.setText(D.format(nMontoCuota*nNumcuotasCalc));
    }

    public double RecuperaTasa(String psCategoria, Double nPrestamo, int nCodAge){
        Double nTasaComp=0.00;

        if(Integer.valueOf(ListaCat.get(cboproductos.getSelectedItemPosition()).cValor)==6) {
            List<eTarifarioMicroSemanal> oTarifario;
            appDatabase = AppDatabas.getIntance(getContext());
            oTarifario = appDatabase.GetTarifarioMicroSemanalDAO().ListaTarifario(nCodAge, psCategoria, nPrestamo);
            if(oTarifario.size()>0 ){
                nTasaComp=oTarifario.get(0).nTasaComp;
            }else{
                nTasaComp=0.00;
            }

        }else {
            if(Integer.valueOf(ListaCat.get(cboproductos.getSelectedItemPosition()).cValor)==7) {
                List<eTarifarioMicroJuniorSemanal> oTarifario;
                appDatabase = AppDatabas.getIntance(getContext());
                oTarifario = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifario(nCodAge, psCategoria, nPrestamo);
                if(oTarifario.size()>0 ){
                    nTasaComp=oTarifario.get(0).nTasaComp;
                }else{
                    nTasaComp=0.00;
                }

            }else{
                if(Integer.valueOf(ListaCat.get(cboproductos.getSelectedItemPosition()).cValor)==10) {
                    List<eTarifarioMicro> oTarifario;
                    appDatabase = AppDatabas.getIntance(getContext());
                    oTarifario = appDatabase.GetTarifariomicroDAO().ListaTarifarioCrediPlus(nCodAge,  nPrestamo,10);
                    if (oTarifario.size() > 0) {
                        nTasaComp = oTarifario.get(0).nTasaComp;
                    } else {
                        nTasaComp = 0.00;
                    }

                }else {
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

    public void RecuperaPreCalif(String sDoc){

        if(sDoc.trim().length()!=8){
            Toast.makeText(getContext(),"DNI incorrecto",Toast.LENGTH_SHORT).show();
            return;
        }

        restService = new RestService();
        CC = new inNegocio();

        CC.nSolicitud = 81;
        CC.sToken = "";
        CC.sCodUsu = G.sUser;
        CC.cDoc=sDoc;

        this.pd = ProgressDialog.show(getContext(), "Procesando", "Espere unos segundos...", true, false);

        Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                if (pd != null) {
                    pd.dismiss();
                }

                S = response.body().sRespuesta;
                oNegResp = response.body();

                if(oNegResp.oPreCalif!=null){


                    txtcliente.setText(oNegResp.oPreCalif.cCliente);
                    if(oNegResp.oPreCalif.nCantEnt>0){
                        txtTipoBancarizado.setText("Cliente Bancarizado con " + String.valueOf(oNegResp.oPreCalif.nCantEnt) +" Entidades");
                    }else{
                        txtTipoBancarizado.setText("Cliente No Bancarizado, Actualmente no tiene ninguna Entidad");
                    }
                    txtCategoria.setText(oNegResp.oPreCalif.cCalif);


                    txtresultadoampliacion.setText("");
                    txtresultadodiario.setText("Prod. Diario: " + oNegResp.oPreCalif.ResultadoMicro);
                    txtresultadocrediplus.setText("Prod. CrediPlus : " + oNegResp.oPreCalif.ResultadoCrediPlus);
                    txtresultadosemanal.setText("Prod. Semanal Grande: " +oNegResp.oPreCalif.ResultadoSemanal);
                    txtresultadosemanaljunior.setText("Prod. Semanal Pequeño: " +oNegResp.oPreCalif.ResultadoJunior);
                    txtresultadoparalelo.setText("Prod. Credito Paralelo: " +oNegResp.oPreCalif.ResultadoCredParalelo);
                    if(oNegResp.oPreCalif.nRespMicro!=0){
                        txtaplicadiario.setText("NO APLICA");
                    }else{
                        txtaplicadiario.setText("SI APLICA");
                    }
                    if(oNegResp.oPreCalif.nRespCrediPlus!=0){
                        txtaplicacrediplus.setText("NO APLICA");
                    }else{
                        txtaplicacrediplus.setText("SI APLICA");
                    }


                    if(oNegResp.oPreCalif.nRespJunior!=0){
                        txtaplicasempeq.setText("NO APLICA");
                    }else{
                        txtaplicasempeq.setText("SI APLICA");
                    }

                    if(oNegResp.oPreCalif.nRespSemanal!=0){
                        txtaplicasemgrande.setText("NO APLICA");
                    }else{
                        txtaplicasemgrande.setText("SI APLICA");
                    }

                    if(oNegResp.oPreCalif.nRespParalelo!=0){
                        txtaplicaparalelo.setText("NO APLICA");
                    }else{
                        txtaplicaparalelo.setText("SI APLICA");
                    }

                    int DatoEntero;
                    Double nMontoMax;
                    Double nMontoMin;
                    DecimalFormat D=new DecimalFormat("######.##");


                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (pd != null) {
                    pd.dismiss();
                }


            }
        });


    }

    public void RecuperaDatosTarifario(){
        Double nMontoMin;
        Double nMontoMax;

        nMontoMin=300.00;
        nMontoMax=20000.00;
        DecimalFormat D=new DecimalFormat("######.##");
        txtprestamomin.setText(D.format(nMontoMin));
        txtprestamomax.setText(D.format(nMontoMax));
        txtprestamo.setText(D.format(nMontoMax));

        int DatoEntero;

        DatoEntero=Integer.valueOf(nMontoMax.intValue());
        skprestamo.setMax(DatoEntero);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            DatoEntero=Integer.valueOf(nMontoMin.intValue());
            skprestamo.setMin(DatoEntero);
        }

        skprestamo.setProgress(DatoEntero);

        int nCuotasMin;
        int nCuotasMax;
        String sCatForzada;

        nCuotasMin=RecuperaCuotasMin("C",Integer.valueOf(G.sCodAge));
        nCuotasMax=RecuperaCuotasMax("C",Integer.valueOf(G.sCodAge));
        txtcuotasmin.setText(D.format(nCuotasMin));
        txtcuotasmax.setText(D.format(nCuotasMax));

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            sknumcuotas.setMax(nCuotasMax);
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            sknumcuotas.setMin(nCuotasMin);
        }

        sknumcuotas.setProgress(nCuotasMin);
    }

    public double RecuperaMontoMinimo(String psCategoria, int nCodAge){
        double  nValor;
        int nProd;
        nProd=Integer.valueOf(ListaCat.get(cboproductos.getSelectedItemPosition()).cValor);

        if(nProd==6) {
            List<eTarifarioMicro> oTarifario;
            appDatabase = AppDatabas.getIntance(getContext());
            nValor = appDatabase.GetTarifarioMicroSemanalDAO().ListaTarifarioMontoMin(nCodAge, psCategoria);
        }else{
            if(nProd==7) {
                List<eTarifarioMicro> oTarifario;
                appDatabase = AppDatabas.getIntance(getContext());
                nValor = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioMontoMin(nCodAge, psCategoria);

            }else {
                if(nProd==8) {
                    List<eTarifarioMicro> oTarifario;
                    appDatabase = AppDatabas.getIntance(getContext());
                    nValor = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioMontoMin(nCodAge, psCategoria);

                }
                else {
                    if(nProd==10){
                        List<eTarifarioMicro> oTarifario;
                        appDatabase = AppDatabas.getIntance(getContext());
                        nValor = appDatabase.GetTarifariomicroDAO().ListaTarifarioCuotasMinCrediPlus(nCodAge,nProd);

                    }
                    else {
                        List<eTarifarioMicro> oTarifario;
                        appDatabase = AppDatabas.getIntance(getContext());
                        nValor = appDatabase.GetTarifariomicroDAO().ListaTarifarioMontoMin(nCodAge, psCategoria);
                    }
                }
            }
        }

        return nValor;
    }

    public double RecuperaMontoMaximo(String psCategoria,  int nCodAge){
        double  nValor;
        int nProd;
        nProd=Integer.valueOf(ListaCat.get(cboproductos.getSelectedItemPosition()).cValor);

        if(nProd==6) {
            List<eTarifarioMicro> oTarifario;
            appDatabase = AppDatabas.getIntance(getContext());
            nValor = appDatabase.GetTarifarioMicroSemanalDAO().ListaTarifarioMontoMax(nCodAge, psCategoria);

        }else {
            if(nProd==7) {
                List<eTarifarioMicro> oTarifario;
                appDatabase = AppDatabas.getIntance(getContext());
                nValor = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioMontoMax(nCodAge, psCategoria);

            }else {

                if(nProd==8) {
                    List<eTarifarioMicro> oTarifario;
                    appDatabase = AppDatabas.getIntance(getContext());
                    nValor = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioMontoMax(nCodAge, psCategoria);

                }else {
                    if(nProd==10){
                        List<eTarifarioMicro> oTarifario;
                        appDatabase = AppDatabas.getIntance(getContext());
                        nValor = appDatabase.GetTarifariomicroDAO().ListaTarifarioMontoMaxCrediPlus(nCodAge,nProd);

                    }
                    else {

                        List<eTarifarioMicro> oTarifario;
                        appDatabase = AppDatabas.getIntance(getContext());
                        nValor = appDatabase.GetTarifariomicroDAO().ListaTarifarioMontoMax(nCodAge, psCategoria);
                    }
                }
            }
        }
        return nValor;
    }

    public int RecuperaCuotasMin(String psCategoria, int nCodAge){
        int nValor;
        int nProd;
        nProd=Integer.valueOf(ListaCat.get(cboproductos.getSelectedItemPosition()).cValor);

        if(nProd==6) {
            List<eTarifarioMicro> oTarifario;
            appDatabase = AppDatabas.getIntance(getContext());
            nValor = appDatabase.GetTarifarioMicroSemanalDAO().ListaTarifarioCuotasMin(nCodAge, psCategoria);

        }else {
            if(nProd==7) {
                List<eTarifarioMicro> oTarifario;
                appDatabase = AppDatabas.getIntance(getContext());
                nValor = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioCuotasMin(nCodAge, psCategoria);

            }else {
                if(nProd==8) {
                    List<eTarifarioMicro> oTarifario;
                    appDatabase = AppDatabas.getIntance(getContext());
                    nValor = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioCuotasMin(nCodAge, psCategoria);

                }else {
                    if(nProd==10) {
                        List<eTarifarioMicro> oTarifario;
                        appDatabase = AppDatabas.getIntance(getContext());
                        nValor = appDatabase.GetTarifariomicroDAO().ListaTarifarioCuotasMinCrediPlus(nCodAge,nProd);

                    }else {
                        List<eTarifarioMicro> oTarifario;
                        appDatabase = AppDatabas.getIntance(getContext());
                        nValor = appDatabase.GetTarifariomicroDAO().ListaTarifarioCuotasMin(nCodAge, psCategoria);
                    }
                }
            }
        }
        return nValor;
    }

    public int RecuperaCuotasMax(String psCategoria,  int nCodAge){
        int nValor;
        int nProd;
        nProd=Integer.valueOf(ListaCat.get(cboproductos.getSelectedItemPosition()).cValor);

        if(nProd==6) {
            List<eTarifarioMicro> oTarifario;
            appDatabase = AppDatabas.getIntance(getContext());
            nValor = appDatabase.GetTarifarioMicroSemanalDAO().ListaTarifarioCuotasMax(nCodAge, psCategoria);

        }else {
            if(nProd==7) {
                List<eTarifarioMicro> oTarifario;
                appDatabase = AppDatabas.getIntance(getContext());
                nValor = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioCuotasMax(nCodAge, psCategoria);

            }else {
                if(nProd==8) {
                    List<eTarifarioMicro> oTarifario;
                    appDatabase = AppDatabas.getIntance(getContext());
                    nValor = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioCuotasMax(nCodAge, psCategoria);

                }else {
                    if(nProd==10) {
                        List<eTarifarioMicro> oTarifario;
                        appDatabase = AppDatabas.getIntance(getContext());
                        nValor = appDatabase.GetTarifariomicroDAO().ListaTarifarioCuotasMaxCrediPlus(nCodAge,  nProd);
                    }else {
                        List<eTarifarioMicro> oTarifario;
                        appDatabase = AppDatabas.getIntance(getContext());
                        nValor = appDatabase.GetTarifariomicroDAO().ListaTarifarioCuotasMax(nCodAge, psCategoria);
                    }
                }
            }
        }
        return nValor;
    }

    public static boolean isNumeric(String str)
    {
        try
        {
            double d = Double.parseDouble(str);
        }
        catch(NumberFormatException nfe)
        {
            return false;
        }
        return true;
    }

    public void RecuperaCuotaONLINE(){
        inNegocio CC_Pagos;
        String sPrestamo,sProd,sTasa;
        Double nPrestamoMax=0.0,nPrestamoMin=0.0;
        int nCuotasMin=0,nCuotasMax=0;


        restService= new RestService();
        CC_Pagos= new inNegocio();

        CC_Pagos.nSolicitud=133;
        CC_Pagos.sToken="";
        CC_Pagos.cDoc="99999999";
        CC_Pagos.sCodUsu=G.GetUser();
        CC_Pagos.nCodAge=Integer.valueOf(G.sCodAge);

        sProd=ListaCat.get(cboproductos.getSelectedItemPosition()).cValor;
        CC_Pagos.nProd=Integer.valueOf(ListaCat.get(cboproductos.getSelectedItemPosition()).cValor);

        CC_Pagos.cCodCat="C";

        sPrestamo=TxtMontoPres.getText().toString();

        if (isNumeric(sPrestamo)==false){

            AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
            builder.setMessage("Monto de Prestamo Incorrecto")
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
            TxtMontoPres.requestFocus();
            return;
        }
        CC_Pagos.nPrestamo=Double.valueOf(sPrestamo);

        sTasa=txttasamanual.getText().toString().trim();


        List<eTarifarioMicroSemanal> T;
        appDatabase = AppDatabas.getIntance(getContext());
        T = appDatabase.GetTarifarioMicroSemanalDAO().ListaTarifario(Integer.valueOf(G.sCodAge), "N", CC_Pagos.nPrestamo);
        if (T != null) {
            if (T.size() > 0) {
                nPrestamoMax=T.get(0).nPrestamoFin;
                nPrestamoMin=T.get(0).nPretamoIni;
                nCuotasMin=T.get(0).nCuotasMin;
                nCuotasMax=T.get(0).nCuotasMax;
            }
        }

        //***********************
        //Halla la tasa

        if (isNumeric(sTasa)==false){

            AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
            builder.setMessage("Tasa Incorrecta")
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

            return;
        }

        if ( Double.parseDouble(sTasa)<=0){

            AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
            builder.setMessage("Tasa Incorrecta")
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

            return;
        }

        //***********************

        String sCuotas;
        sCuotas=TxtNumCuotas.getText().toString();

        if (isNumeric(sCuotas)==false){

            AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
            builder.setMessage("Numero de Cuotas Incorrecto")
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
            TxtNumCuotas.requestFocus();
            return;
        }

        CC_Pagos.nCuotas=Integer.valueOf( sCuotas);

        //Valida Prestamo Maximo y Minimo
        /*
        if ( CC_Pagos.nPrestamo<nPrestamoMin || CC_Pagos.nPrestamo>nPrestamoMax){

            AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
            builder.setMessage("Prestamo Solo puede estar entre " + String.valueOf(nPrestamoMin) + " y " + String.valueOf(nPrestamoMax))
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

            return;
        }
        */


        //Valida Cuotas Maximo y Minimo
        /*
        if ( CC_Pagos.nCuotas<nCuotasMin || CC_Pagos.nCuotas>nCuotasMax){

            AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
            builder.setMessage("El Numero de Cuotas solo puede estar entre " + String.valueOf(nCuotasMin) + " y " + String.valueOf(nCuotasMax))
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

            return;
        }
    */
        if (swsietedias.isChecked()){
            CC_Pagos.nCampSinInt=1;
        }else{
            CC_Pagos.nCampSinInt=0;
        }

        CC_Pagos.nTasa=Double.valueOf(sTasa);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC_Pagos);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();


                txtmontocuota.setText(oNegResp.sRespuesta);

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
