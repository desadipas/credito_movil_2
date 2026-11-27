package com.example.nsilva.miapp1.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.clsAdapterSBS;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eSBSHist;

import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link frasbs#newInstance} factory method to
 * create an instance of this fragment.
 */
public class frasbs extends Fragment {

    public ClaseGlobal G;

    AppDatabas appDatabase;
    List<eSBSHist> oListaSBS;

    LinearLayout llBotonera;
    LinearLayout.LayoutParams lp;
    View view;
    private String sDoc;


    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public frasbs() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment frasbs.
     */
    // TODO: Rename and change types and number of parameters
    public static frasbs newInstance(String param1, String param2) {
        frasbs fragment = new frasbs();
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
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        view=inflater.inflate(R.layout.fragment_frasbs, container, false);

        if (getArguments() != null) {
            sDoc = getArguments().getString("sdoc");
            G=(ClaseGlobal) getArguments().getSerializable("claseglobal");
            RecuperaDatos();
        }

        return view;

    }

    public void RecuperaDatos(){

        appDatabase = AppDatabas.getIntance(getContext());
        oListaSBS=appDatabase.GetSBSHistDAO().ListaSBSHistorico(sDoc);

        RecyclerView ListaData = (RecyclerView) view.findViewById(R.id.lstrecord);
        ListaData.setHasFixedSize(true);
        ListaData.setLayoutManager(new LinearLayoutManager(getContext()));
        ListaData.setAdapter(new clsAdapterSBS(oListaSBS));


    }

}
