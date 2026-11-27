package com.example.nsilva.miapp1.fragment;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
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

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.clsAdapterListaproductos;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eTarifarioMicro;
import com.example.nsilva.miapp1.entidad.eTarifarioMicroJuniorSemanal;
import com.example.nsilva.miapp1.entidad.eTarifarioMicroSemanal;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.solcredpyme;

import java.text.DateFormat;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link fraprecalif#newInstance} factory method to
 * create an instance of this fragment.
 */
public class fraprecalif extends Fragment {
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
    TextView txtresultadocrediplus;
    TextView txtresultadosemanal;
    TextView txtresultadosemanaljunior;
    TextView txtaplicadiario;
    Switch swaplicadiario;
    TextView txtaplicasempeq;
    Switch swaplicasempeq;
    TextView txtaplicasemgrande;
    Switch swaplicasemgrande;
    TextView txtaplicaparalelo;
    Switch swaplicaparalelo;
    TextView txtaplicacrediplus;
    Switch swaplicacrediplus;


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
    Spinner cbocategorias;
    Fragment fragment;
    String sTipoPrecalif;
    RecyclerView lstproductos;

    public List<String> Categorias;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public fraprecalif() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment fraprecalif.
     */
    // TODO: Rename and change types and number of parameters
    public static fraprecalif newInstance(String param1, String param2) {
        fraprecalif fragment = new fraprecalif();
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
        view=inflater.inflate(R.layout.fragment_fraprecalif, container, false);

        cbocategorias= (Spinner)  view.findViewById(R.id.cbocategorias);
        //txtdni = (EditText)  view.findViewById(R.id.txtdni);
        //cmdbuscar = (Button)  view.findViewById(R.id.cmdbuscar);

        txtprod= (TextView)  view.findViewById(R.id.txtprod);
        txtcliente = (TextView)  view.findViewById(R.id.txtcliente);
        txtTipoBancarizado = (TextView)  view.findViewById(R.id.txtTipoBancarizado);
        txtCategoria = (TextView)  view.findViewById(R.id.txtCategoria);
        txtresultadoampliacion = (TextView)  view.findViewById(R.id.txtresultadoampliacion);
        txtresultadodiario = (TextView)  view.findViewById(R.id.txtresultadodiario);
        txtresultadocrediplus= (TextView)  view.findViewById(R.id.txtresultadocrediplus);
        txtresultadosemanal = (TextView)  view.findViewById(R.id.txtresultadosemanal);
        txtresultadosemanaljunior = (TextView)  view.findViewById(R.id.txtresultadosemanaljunior);
        txtresultadoparalelo= (TextView)  view.findViewById(R.id.txtresultadoparalelo);
        txtaplicadiario = (TextView)  view.findViewById(R.id.txtaplicadiario);
        swaplicadiario = (Switch)  view.findViewById(R.id.swaplicadiario);
        txtaplicasempeq = (TextView)  view.findViewById(R.id.txtaplicasempeq);
        swaplicasempeq = (Switch)  view.findViewById(R.id.swaplicasempeq);
        txtaplicasemgrande = (TextView)  view.findViewById(R.id.txtaplicasemgrande);
        swaplicasemgrande = (Switch)  view.findViewById(R.id.swaplicasemgrande);
        txtaplicaparalelo = (TextView)  view.findViewById(R.id.txtaplicaparalelo);
        swaplicaparalelo = (Switch)  view.findViewById(R.id.swaplicaparalelo);
        txtaplicacrediplus = (TextView)  view.findViewById(R.id.txtaplicacrediplus);
        swaplicacrediplus = (Switch)  view.findViewById(R.id.swaplicacrediplus);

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
        lstproductos= (RecyclerView)  view.findViewById(R.id.lstproductos);


        txtprod.setTextColor(Color.BLUE);

        if(sTipoPrecalif.compareTo("P")==0){
            cbocategorias.setEnabled(false);
        }

        appDatabase = AppDatabas.getIntance(getContext());
        List<eTarifarioMicro> ListaCat;
        ListaCat = appDatabase.GetTarifariomicroDAO().ListaTarifarioCategorias();
        int i;

        Categorias=new ArrayList<>();

        for(i=0;i<=ListaCat.size()-1;i++){

            if (!Categorias.contains(ListaCat.get(i).cCodCat)){
                    Categorias.add(ListaCat.get(i).cCodCat);
            }

        }

        ArrayAdapter adapter;
        adapter = new ArrayAdapter<String>(getContext(),
                android.R.layout.simple_spinner_dropdown_item, Categorias);
        cbocategorias.setAdapter(adapter);

        if (getArguments() != null) {

            G=(ClaseGlobal) getArguments().getSerializable("claseglobal");

        }

        cbocategorias.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view,
                                       int position, long id) {
                RecuperaDatosTarifario();
            }
            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
                // TODO Auto-generated method stub

            }
        });

        swaplicadiario.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(swaplicadiario.isChecked()){
                    txtprod.setTextColor(Color.BLUE);
                    txtprod.setText("DIARIO");
                    swaplicasemgrande.setChecked(false);
                    swaplicasempeq.setChecked(false);
                    swaplicaparalelo.setChecked(false);
                    swaplicacrediplus.setChecked(false);

                }else{
                    swaplicasemgrande.setChecked(true);
                    swaplicasempeq.setChecked(false);
                    swaplicaparalelo.setChecked(false);
                    swaplicacrediplus.setChecked(false);
                }
                RecuperaDatosTarifario();
            }
        });


        swaplicacrediplus.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(swaplicacrediplus.isChecked()){
                    txtprod.setTextColor(Color.BLUE);
                    txtprod.setText("CREDIPLUS");
                    swaplicadiario.setChecked(false);
                    swaplicasemgrande.setChecked(false);
                    swaplicasempeq.setChecked(false);
                    swaplicaparalelo.setChecked(false);

                }else{
                    swaplicasemgrande.setChecked(true);
                    swaplicasempeq.setChecked(false);
                    swaplicaparalelo.setChecked(false);
                    swaplicadiario.setChecked(false);
                }
                RecuperaDatosTarifario();
            }
        });

        swaplicasemgrande.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(swaplicasemgrande.isChecked()){
                    txtprod.setTextColor(Color.DKGRAY);
                    txtprod.setText("SEMANAL NEG GRANDE");
                    swaplicadiario.setChecked(false);
                    swaplicasempeq.setChecked(false);
                    swaplicaparalelo.setChecked(false);
                    swaplicacrediplus.setChecked(false);
                }else{
                    swaplicadiario.setChecked(true);
                    swaplicasempeq.setChecked(false);
                    swaplicaparalelo.setChecked(false);
                    swaplicacrediplus.setChecked(false);
                }
                RecuperaDatosTarifario();
            }
        });

        swaplicasempeq.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(swaplicasempeq.isChecked()){
                    txtprod.setTextColor(Color.MAGENTA);
                    txtprod.setText("SEMANAL NEG PEQUEÑO");
                    swaplicadiario.setChecked(false);
                    swaplicasemgrande.setChecked(false);
                    swaplicaparalelo.setChecked(false);
                    swaplicacrediplus.setChecked(false);
                }else{
                    swaplicadiario.setChecked(true);
                    swaplicasemgrande.setChecked(false);
                    swaplicaparalelo.setChecked(false);
                    swaplicacrediplus.setChecked(false);
                }
                RecuperaDatosTarifario();

            }
        });

        swaplicaparalelo.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(swaplicaparalelo.isChecked()){
                    txtprod.setTextColor(Color.RED);
                    txtprod.setText("CREDITO PARALELO SEMANAL");
                    swaplicadiario.setChecked(false);
                    swaplicasemgrande.setChecked(false);
                    swaplicasempeq.setChecked(false);
                    swaplicacrediplus.setChecked(false);
                }else{
                    swaplicadiario.setChecked(true);
                    swaplicasemgrande.setChecked(false);
                    swaplicasempeq.setChecked(false);
                    swaplicacrediplus.setChecked(false);
                }
                RecuperaDatosTarifario();

            }
        });


        RecuperaDatosTarifario();

        skprestamo.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            int progressChangedValue = 0;

            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int nRedondedo;
                nRedondedo=(((progress-100)/100)+1)*100;
                progress=nRedondedo;

                Double nValorRed;

                nValorRed=Double.valueOf(txtprestamomin.getText().toString().trim());
                if(nRedondedo < nValorRed.intValue() ){
                    progress=Integer.valueOf(txtprestamomin.getText().toString().trim());
                }

                nValorRed=Double.valueOf(txtprestamomax.getText().toString().trim());
                if(nRedondedo > nValorRed.intValue()){
                    progress=Integer.valueOf(txtprestamomax.getText().toString().trim());
                }


                progressChangedValue = progress;
                txtprestamo.setText(String.valueOf(progressChangedValue));
                Double nMontoCuota;
                Double nTasa;
                Double nPrestamo;
                int nCodAge;
                int nNumCuotas;
                int nProd;
                nCodAge=Integer.valueOf(G.sCodAge);
                nPrestamo=Double.valueOf(txtprestamo.getText().toString().trim());
                nTasa=RecuperaTasa(cbocategorias.getSelectedItem().toString(),nPrestamo,nCodAge);
                if(nTasa==0.00){
                    Toast.makeText(getContext(),"No se Pudo encontrar la Tasa para este Crédito",Toast.LENGTH_SHORT).show();
                    return;
                }

                nNumCuotas=Integer.valueOf(txtnumcuotas.getText().toString().trim());
                if(swaplicadiario.isChecked()){
                    nProd=3;
                }else{
                    if(swaplicasemgrande.isChecked()){
                        nProd=6;
                    }else{
                        if(swaplicacrediplus.isChecked()){
                            nProd = 10;
                        }else {
                            nProd = 7;
                        }
                    }
                }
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

            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            public void onStopTrackingTouch(SeekBar seekBar) {
                txtprestamo.setText(String.valueOf(progressChangedValue));

            }
        });

        sknumcuotas.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            int progressChangedValue = 0;

            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int nRedondedo;
                int nProd;

                if(progress>Integer.valueOf(txtcuotasmax.getText().toString().trim())){
                    progress=Integer.valueOf(txtcuotasmax.getText().toString().trim());

                }

                if(swaplicadiario.isChecked()){
                    nProd=3;
                }else{
                    if(swaplicasemgrande.isChecked()){
                        nProd=6;
                    }else{
                        if(swaplicacrediplus.isChecked()){
                            nProd = 10;
                        }else {
                            nProd = 7;
                        }
                    }
                }

                if(nProd==3){
                    nRedondedo=(((progress-5)/5)+1)*5;
                    progress=nRedondedo;
                }

                progressChangedValue = progress;
                txtnumcuotas.setText(String.valueOf(progressChangedValue));
                Double nMontoCuota;
                Double nTasa;
                Double nPrestamo;
                int nCodAge;
                int nNumCuotas;

                nCodAge=Integer.valueOf(G.sCodAge);
                nPrestamo=Double.valueOf(txtprestamo.getText().toString().trim());
                nTasa=RecuperaTasa(cbocategorias.getSelectedItem().toString(),nPrestamo,nCodAge);
                if(nTasa==0.00){
                    Toast.makeText(getContext(),"No se Pudo encontrar la Tasa para este Crédito",Toast.LENGTH_SHORT).show();
                    return;
                }

                nNumCuotas=Integer.valueOf(txtnumcuotas.getText().toString().trim());
                if(nProd==3) {
                    nMontoCuota = G.MontoCuota_2(nPrestamo, nNumCuotas, nTasa, 1, "1", nProd, 1);
                }else{
                    if(nProd==10) {
                        nMontoCuota = G.CuotaPeriodoFijo((nTasa * 1.18), 0.0, 0.0, Double.valueOf(nNumCuotas), nPrestamo, 30);
                    }else {
                        nMontoCuota = G.CuotaPeriodoFijo((nTasa * 1.18), 0.0, 0.0, Double.valueOf(nNumCuotas), nPrestamo, 7);
                    }
                }

                DecimalFormat D=new DecimalFormat("######.##");
                DecimalFormat D2=new DecimalFormat("######.##");
                Double nInteres;
                Double nIgv;
                Double nPrestamoDato;
                nPrestamoDato= Double.valueOf(txtprestamo.getText().toString().trim());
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

            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            public void onStopTrackingTouch(SeekBar seekBar) {
                txtnumcuotas.setText(String.valueOf(progressChangedValue));

            }
        });

        RecuperaPreCalif(sDNI);

        cmdloquiere.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(swaplicadiario.isChecked()){
                    Intent intent = new Intent(getContext(), solcredpyme.class);
                    intent.putExtra("DatosGloables", G);
                    intent.putExtra("vDoc", sDNI);
                    intent.putExtra("sProd", "3");
                    intent.putExtra("nAmpliado", "0");

                    startActivity(intent);
                }
                if(swaplicacrediplus.isChecked()){
                    Intent intent = new Intent(getContext(), solcredpyme.class);
                    intent.putExtra("DatosGloables", G);
                    intent.putExtra("vDoc", sDNI);
                    intent.putExtra("sProd", "10");
                    intent.putExtra("nAmpliado", "0");

                    startActivity(intent);
                }

                if(swaplicasempeq.isChecked()){
                    Intent intent = new Intent(getContext(), solcredpyme.class);
                    intent.putExtra("DatosGloables", G);
                    intent.putExtra("vDoc", sDNI);
                    intent.putExtra("sProd", "7");
                    intent.putExtra("nAmpliado", "0");

                    startActivity(intent);
                }
                if(swaplicasemgrande.isChecked()){
                    Intent intent = new Intent(getContext(), solcredpyme.class);
                    intent.putExtra("DatosGloables", G);
                    intent.putExtra("vDoc", sDNI);
                    intent.putExtra("sProd", "6");
                    intent.putExtra("nAmpliado", "0");

                    startActivity(intent);
                }

                if(swaplicaparalelo.isChecked()){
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

    public double RecuperaTasa(String psCategoria, Double nPrestamo, int nCodAge){
        Double nTasaComp=0.00;

        if(swaplicasemgrande.isChecked()) {
            List<eTarifarioMicroSemanal> oTarifario;
            appDatabase = AppDatabas.getIntance(getContext());
            oTarifario = appDatabase.GetTarifarioMicroSemanalDAO().ListaTarifario(nCodAge, psCategoria, nPrestamo);
            if(oTarifario.size()>0 ){
                nTasaComp=oTarifario.get(0).nTasaComp;
            }else{
                nTasaComp=0.00;
            }

        }else {
            if(swaplicasempeq.isChecked()) {
                List<eTarifarioMicroJuniorSemanal> oTarifario;
                appDatabase = AppDatabas.getIntance(getContext());
                oTarifario = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifario(nCodAge, psCategoria, nPrestamo);
                if(oTarifario.size()>0 ){
                    nTasaComp=oTarifario.get(0).nTasaComp;
                }else{
                    nTasaComp=0.00;
                }

            }else{
                if(swaplicacrediplus.isChecked()) {
                    List<eTarifarioMicro> oTarifario;
                    appDatabase = AppDatabas.getIntance(getContext());
                    oTarifario = appDatabase.GetTarifariomicroDAO().ListaTarifarioCrediPlus(nCodAge,  nPrestamo);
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

                    int i;
                    for(i=0;i<=Categorias.size()-1;i++){
                        if(Categorias.get(i).trim().compareTo(oNegResp.oPreCalif.cCalif)==0){
                            cbocategorias.setSelection(i);
                            break;
                        }
                    }

                    txtresultadoampliacion.setText("");
                    txtresultadodiario.setText("Prod. Diario : " + oNegResp.oPreCalif.ResultadoMicro);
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

                    appDatabase = AppDatabas.getIntance(getContext());
                    if(swaplicadiario.isChecked()){

                        nMontoMax = appDatabase.GetTarifariomicroDAO().ListaTarifarioMontoMax(Integer.valueOf(G.sCodAge),txtCategoria.getText().toString());
                        if(nMontoMax==null){
                            Toast.makeText(getContext(),"La Categoria del Cliente No Permite darle un prestamo",Toast.LENGTH_SHORT).show();
                            nMontoMax=800.00;
                        }
                        nMontoMin= appDatabase.GetTarifariomicroDAO().ListaTarifarioMontoMin(Integer.valueOf(G.sCodAge),txtCategoria.getText().toString());
                        if(nMontoMin==null){
                            Toast.makeText(getContext(),"La Categoria del Cliente No Permite darle un prestamo",Toast.LENGTH_SHORT).show();
                            nMontoMin=500.00;
                        }
                        DatoEntero=Integer.valueOf(nMontoMax.intValue());
                        skprestamo.setMax(DatoEntero);

                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            DatoEntero=Integer.valueOf(nMontoMin.intValue());
                            skprestamo.setMin(DatoEntero);
                        }

                        txtprestamomin.setText(D.format(nMontoMin));
                        txtprestamomax.setText(D.format(nMontoMax));


                        int nCuotasMin;
                        int nCuotasMax;
                        nCuotasMax = appDatabase.GetTarifariomicroDAO().ListaTarifarioCuotasMax(Integer.valueOf(G.sCodAge),txtCategoria.getText().toString());
                        nCuotasMin= appDatabase.GetTarifariomicroDAO().ListaTarifarioCuotasMin(Integer.valueOf(G.sCodAge),txtCategoria.getText().toString());
                        txtcuotasmin.setText(D.format(nCuotasMin));
                        txtcuotasmax.setText(D.format(nCuotasMax));

                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            sknumcuotas.setMax(nCuotasMax);
                        }

                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            sknumcuotas.setMin(nCuotasMin);
                        }
                        DatoEntero=Integer.valueOf(nMontoMax.intValue());
                        skprestamo.setProgress(DatoEntero);
                        sknumcuotas.setProgress(nCuotasMax);

                    }

                    if(swaplicasemgrande.isChecked()){

                        nMontoMax = appDatabase.GetTarifarioMicroSemanalDAO().ListaTarifarioMontoMax(Integer.valueOf(G.sCodAge),txtCategoria.getText().toString());
                        if(nMontoMax==null){
                            Toast.makeText(getContext(),"La Categoria del Cliente No Permite darle un prestamo",Toast.LENGTH_SHORT).show();
                            nMontoMax=0.0;
                        }

                        nMontoMin= appDatabase.GetTarifarioMicroSemanalDAO().ListaTarifarioMontoMin(Integer.valueOf(G.sCodAge),txtCategoria.getText().toString());
                        if(nMontoMin==null){
                            Toast.makeText(getContext(),"La Categoria del Cliente No Permite darle un prestamo",Toast.LENGTH_SHORT).show();
                            nMontoMin=0.0;
                        }

                        DatoEntero=Integer.valueOf(nMontoMax.intValue());
                        skprestamo.setMax(DatoEntero);

                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            DatoEntero=Integer.valueOf(nMontoMin.intValue());
                            skprestamo.setMin(DatoEntero);
                        }
                        txtprestamomin.setText(D.format(nMontoMin));
                        txtprestamomax.setText(D.format(nMontoMax));

                        int nCuotasMin;
                        int nCuotasMax;

                        nCuotasMax = appDatabase.GetTarifarioMicroSemanalDAO().ListaTarifarioCuotasMax(Integer.valueOf(G.sCodAge),txtCategoria.getText().toString());
                        nCuotasMin= appDatabase.GetTarifarioMicroSemanalDAO().ListaTarifarioCuotasMin(Integer.valueOf(G.sCodAge),txtCategoria.getText().toString());
                        txtcuotasmin.setText(D.format(nCuotasMin));
                        txtcuotasmax.setText(D.format(nCuotasMax));

                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            sknumcuotas.setMax(nCuotasMax);
                        }

                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            sknumcuotas.setMin(nCuotasMin);
                        }
                        DatoEntero=Integer.valueOf(nMontoMax.intValue());
                        skprestamo.setProgress(DatoEntero);
                        sknumcuotas.setProgress(nCuotasMax);

                    }

                    if(swaplicasempeq.isChecked()){

                        nMontoMax = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioMontoMax(Integer.valueOf(G.sCodAge),txtCategoria.getText().toString());
                        if(nMontoMax==null){
                            Toast.makeText(getContext(),"La Categoria del Cliente No Permite darle un prestamo",Toast.LENGTH_SHORT).show();
                            nMontoMax=0.0;
                        }

                        nMontoMin= appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioMontoMin(Integer.valueOf(G.sCodAge),txtCategoria.getText().toString());
                        if(nMontoMin==null){
                            Toast.makeText(getContext(),"La Categoria del Cliente No Permite darle un prestamo",Toast.LENGTH_SHORT).show();
                            nMontoMin=0.0;
                        }

                        DatoEntero=Integer.valueOf(nMontoMax.intValue());
                        skprestamo.setMax(DatoEntero);

                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            DatoEntero=Integer.valueOf(nMontoMin.intValue());
                            skprestamo.setMin(DatoEntero);
                        }
                        txtprestamomin.setText(D.format(nMontoMin));
                        txtprestamomax.setText(D.format(nMontoMax));

                        int nCuotasMin;
                        int nCuotasMax;
                        nCuotasMax = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioCuotasMax(Integer.valueOf(G.sCodAge),txtCategoria.getText().toString());
                        nCuotasMin= appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioCuotasMin(Integer.valueOf(G.sCodAge),txtCategoria.getText().toString());
                        txtcuotasmin.setText(D.format(nCuotasMin));
                        txtcuotasmax.setText(D.format(nCuotasMax));

                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            sknumcuotas.setMax(nCuotasMax);
                        }

                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            sknumcuotas.setMin(nCuotasMin);
                        }
                        DatoEntero=Integer.valueOf(nMontoMax.intValue());
                        skprestamo.setProgress(DatoEntero);
                        sknumcuotas.setProgress(nCuotasMax);

                    }

                    if(swaplicaparalelo.isChecked()){

                        nMontoMax = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioMontoMax(Integer.valueOf(G.sCodAge),txtCategoria.getText().toString());
                        if(nMontoMax==null){
                            Toast.makeText(getContext(),"La Categoria del Cliente No Permite darle un prestamo",Toast.LENGTH_SHORT).show();
                            nMontoMax=0.0;
                        }

                        nMontoMin= appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioMontoMin(Integer.valueOf(G.sCodAge),txtCategoria.getText().toString());
                        if(nMontoMin==null){
                            Toast.makeText(getContext(),"La Categoria del Cliente No Permite darle un prestamo",Toast.LENGTH_SHORT).show();
                            nMontoMin=0.0;
                        }

                        DatoEntero=Integer.valueOf(nMontoMax.intValue());
                        skprestamo.setMax(DatoEntero);

                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            DatoEntero=Integer.valueOf(nMontoMin.intValue());
                            skprestamo.setMin(DatoEntero);
                        }
                        txtprestamomin.setText(D.format(nMontoMin));
                        txtprestamomax.setText(D.format(nMontoMax));

                        int nCuotasMin;
                        int nCuotasMax;
                        nCuotasMax = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioCuotasMax(Integer.valueOf(G.sCodAge),txtCategoria.getText().toString());
                        nCuotasMin= appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifarioCuotasMin(Integer.valueOf(G.sCodAge),txtCategoria.getText().toString());
                        txtcuotasmin.setText(D.format(nCuotasMin));
                        txtcuotasmax.setText(D.format(nCuotasMax));

                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            sknumcuotas.setMax(nCuotasMax);
                        }

                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            sknumcuotas.setMin(nCuotasMin);
                        }
                        DatoEntero=Integer.valueOf(nMontoMax.intValue());
                        skprestamo.setProgress(DatoEntero);
                        sknumcuotas.setProgress(nCuotasMax);

                    }
                    if(oNegResp.oProductos != null) {
                        if (oNegResp.oProductos.size() > 0) {
                            lstproductos.setHasFixedSize(true);
                            lstproductos.setLayoutManager(new LinearLayoutManager(getContext()));
                            lstproductos.setAdapter(new clsAdapterListaproductos(oNegResp.oProductos));
                        }
                    }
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
        String sCategoria;
        if(cbocategorias.getSelectedItem()==null){
            Toast.makeText(getContext(),"No se Encontraron Categorias",Toast.LENGTH_SHORT).show();
            return;
        }
        sCategoria=cbocategorias.getSelectedItem().toString();
        //txtCategoria.getText().toString().trim()
        nMontoMin=RecuperaMontoMinimo(sCategoria,Integer.valueOf(G.sCodAge));
        nMontoMax=RecuperaMontoMaximo(sCategoria,Integer.valueOf(G.sCodAge));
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
        nCuotasMin=RecuperaCuotasMin(sCategoria,Integer.valueOf(G.sCodAge));
        nCuotasMax=RecuperaCuotasMax(sCategoria,Integer.valueOf(G.sCodAge));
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
        if(swaplicadiario.isChecked()){
            nProd=3;
        }else{
            if(swaplicasemgrande.isChecked()){
                nProd=6;
            }else{
                if(swaplicaparalelo.isChecked()) {
                    nProd = 8;
                }else {
                    if(swaplicacrediplus.isChecked()) {
                        nProd = 10;
                    }else {
                        nProd = 7;
                    }
                }
            }
        }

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
                    if(nProd==10) {
                        List<eTarifarioMicro> oTarifario;
                        appDatabase = AppDatabas.getIntance(getContext());
                        nValor = appDatabase.GetTarifariomicroDAO().ListaTarifarioMontoMinCrediPlus(nCodAge, nProd);
                    }else {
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
        if(swaplicadiario.isChecked()){
            nProd=3;
        }else{
            if(swaplicasemgrande.isChecked()){
                nProd=6;
            }else{
                if(swaplicaparalelo.isChecked()) {
                    nProd = 8;
                }else {
                    if(swaplicacrediplus.isChecked()) {
                        nProd = 10;
                    }else {
                        nProd = 7;
                    }

                }
            }
        }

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
        if(swaplicadiario.isChecked()){
            nProd=3;
        }else{
            if(swaplicasemgrande.isChecked()){
                nProd=6;
            }else{
                if(swaplicaparalelo.isChecked()) {
                    nProd = 8;
                }else {
                    if(swaplicacrediplus.isChecked()) {
                        nProd = 10;
                    }else {
                        nProd = 7;
                    }

                }
            }
        }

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
        if(swaplicadiario.isChecked()){
            nProd=3;
        }else{
            if(swaplicasemgrande.isChecked()){
                nProd=6;
            }else{
                if(swaplicaparalelo.isChecked()) {
                    nProd = 8;
                }else {
                    if(swaplicacrediplus.isChecked()) {
                        nProd = 10;
                    }else {
                        nProd = 7;
                    }

                }
            }
        }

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


}
