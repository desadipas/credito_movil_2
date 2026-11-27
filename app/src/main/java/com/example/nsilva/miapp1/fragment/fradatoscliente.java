package com.example.nsilva.miapp1.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eAprobacion;
import com.example.nsilva.miapp1.score;
import com.example.nsilva.miapp1.ubicaciongpsmostrar;
import com.example.nsilva.miapp1.ui.ConsultaDocumento;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link fradatoscliente#newInstance} factory method to
 * create an instance of this fragment.
 */
public class fradatoscliente extends Fragment {
    public ClaseGlobal G;
    String sDoc;
    AppDatabas appDatabase;
    View view;

    TextView txtnombres;
    TextView txtdni;
    TextView txtmovil1;
    TextView txtgenero;
    TextView txtestadociv;
    TextView txtcategoria;
    TextView txtasesor;
    TextView txtdistrito;
    TextView txtzona;
    TextView txtdirecdom;
    Button cmdubicDom;
    TextView txtrazonsocial;
    TextView txtventasdiarias;
    TextView txtactividad;
    TextView txtdistritoneg;
    TextView txtzonaneg;
    TextView txtdirecneg;
    Button cmdubicNeg;
    Button cmdpuntaje;
    TextView txtfechacall;
    TextView txtcomentatriocall;
    TextView txtresultado;
    TextView txtusuverif;
    TextView txtcomentatrio;
    List<eAprobacion> oListaAprobacion;
    Button btn_consultaDoc;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public fradatoscliente() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment fradatoscliente.
     */
    // TODO: Rename and change types and number of parameters
    public static fradatoscliente newInstance(String param1, String param2) {
        fradatoscliente fragment = new fradatoscliente();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {


        view=inflater.inflate(R.layout.fragment_fradatoscliente, container, false);

        cmdpuntaje = (Button)  view.findViewById(R.id.cmdpuntaje);
        btn_consultaDoc = view.findViewById(R.id.btn_consultaDoc);

        if (getArguments() != null) {
            sDoc = getArguments().getString("sdoc");
            G=(ClaseGlobal) getArguments().getSerializable("claseglobal");
            CargaDatos();
        }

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


        cmdubicDom.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(getContext(), ubicaciongpsmostrar.class);
                intent.putExtra("DatosGloables", G);
                intent.putExtra("stipomap", "DOM");
                intent.putExtra("sdoc", sDoc);
                startActivity(intent);


            }
        });

        cmdubicNeg.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(getContext(), ubicaciongpsmostrar.class);
                intent.putExtra("DatosGloables", G);
                intent.putExtra("stipomap", "NEG");
                intent.putExtra("sdoc", sDoc);
                startActivity(intent);


            }
        });

        btn_consultaDoc.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), ConsultaDocumento.class);
            intent.putExtra("DatosGlobales", G);
            intent.putExtra("sdoc", sDoc);
            intent.putExtra("bConsultaParam", true);
            startActivity(intent);
        });

        return view;
    }

    public void CargaDatos(){


        txtnombres = (TextView)  view.findViewById(R.id.txtnombres);
        txtdni = (TextView)  view.findViewById(R.id.txtdni);
        txtmovil1 = (TextView)  view.findViewById(R.id.txtmovil1);
        txtgenero = (TextView)  view.findViewById(R.id.txtgenero);
        txtestadociv = (TextView)  view.findViewById(R.id.txtestadociv);
        txtcategoria = (TextView)  view.findViewById(R.id.txtcategoria);
        txtasesor = (TextView)  view.findViewById(R.id.txtasesor);
        txtdistrito = (TextView)  view.findViewById(R.id.txtdistrito);
        txtzona = (TextView)  view.findViewById(R.id.txtzona);
        txtdirecdom = (TextView)  view.findViewById(R.id.txtdirecdom);
        cmdubicDom = (Button)  view.findViewById(R.id.cmdubicDom);
        txtrazonsocial = (TextView)  view.findViewById(R.id.txtrazonsocial);
        txtventasdiarias = (TextView)  view.findViewById(R.id.txtventasdiarias);
        txtactividad = (TextView)  view.findViewById(R.id.txtactividad);
        txtdistritoneg = (TextView)  view.findViewById(R.id.txtdistritoneg);
        txtzonaneg = (TextView)  view.findViewById(R.id.txtzonaneg);
        txtdirecneg = (TextView)  view.findViewById(R.id.txtdirecneg);
        cmdubicNeg = (Button)  view.findViewById(R.id.cmdubicNeg);
        txtfechacall = (TextView)  view.findViewById(R.id.txtfechacall);
        txtcomentatriocall = (TextView)  view.findViewById(R.id.txtcomentatriocall);
        txtresultado = (TextView)  view.findViewById(R.id.txtresultado);
        txtusuverif = (TextView)  view.findViewById(R.id.txtusuverif);
        txtcomentatrio = (TextView)  view.findViewById(R.id.txtcomentatrio);

        cmdubicDom.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {


            }
        });

        cmdubicNeg.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {


            }
        });

        appDatabase = AppDatabas.getIntance(getContext());
        oListaAprobacion=appDatabase.GetAprobacionDAO().ListaAprobacionesXDoc(sDoc);

        txtnombres.setText(oListaAprobacion.get(0).cCliente);
        txtdni.setText(oListaAprobacion.get(0).cDoc);
        txtmovil1.setText(oListaAprobacion.get(0).cMovil1);
        txtgenero.setText(oListaAprobacion.get(0).cGenero);
        txtestadociv.setText(oListaAprobacion.get(0).cEstadoCiv);
        txtcategoria.setText(oListaAprobacion.get(0).cCategoria2);
        txtasesor.setText(oListaAprobacion.get(0).cCodUsuCob);
        txtdistrito.setText(oListaAprobacion.get(0).cDistritoDom);
        txtzona.setText(oListaAprobacion.get(0).cZonaDom);
        txtdirecdom.setText(oListaAprobacion.get(0).cDirecccionDom);
        txtrazonsocial.setText(oListaAprobacion.get(0).cRazonSocial);
        DecimalFormat D=new DecimalFormat("######,###.##");
        txtventasdiarias.setText(D.format(oListaAprobacion.get(0).nVentasDiarias));
        txtactividad.setText(oListaAprobacion.get(0).cActividadEcon);
        txtdistritoneg.setText(oListaAprobacion.get(0).cDistritoNeg);
        txtzonaneg.setText(oListaAprobacion.get(0).cZonaNeg);
        txtdirecneg.setText(oListaAprobacion.get(0).cDireccionNeg);
        SimpleDateFormat F=new SimpleDateFormat("dd/MM/yyyy");
        txtfechacall.setText(F.format(oListaAprobacion.get(0).dFechaCall));
        txtcomentatriocall.setText(oListaAprobacion.get(0).cResultadoCall);
        txtresultado.setText(oListaAprobacion.get(0).cResultadoVerif);
        txtusuverif.setText(oListaAprobacion.get(0).cUsuVerificador);
        txtcomentatrio.setText(oListaAprobacion.get(0).cComentarioSustento);



    }
}
