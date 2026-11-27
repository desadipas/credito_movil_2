package com.example.nsilva.miapp1.fragment;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.fragment.app.Fragment;

import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsVerificacionClienteImagenes;
import com.example.nsilva.miapp1.entidad.eVerificacionCliente;
import com.example.nsilva.miapp1.entidad.eVerificacionClienteImagenes;
import com.example.nsilva.miapp1.entidad.eVerificacionReferencia;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.ui.detallesolicitud;
import com.example.nsilva.miapp1.ui.verfoto;
import com.example.nsilva.miapp1.utils.Utilidades;
import com.example.nsilva.miapp1.verFotoRotate;
import com.github.chrisbanes.photoview.PhotoView;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link fragfotosnegocio#newInstance} factory method to
 * create an instance of this fragment.
 */
public class fragfotosnegocio extends Fragment {

    public ClaseGlobal G;

    AppDatabas appDatabase;
    List<eVerificacionCliente> oVerificacionCliente;
    List<eVerificacionClienteImagenes> oVerificacionClienteImagenes;

    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    LinearLayout llBotonera;
    LinearLayout.LayoutParams lp;
    View view;
    private int nCodCred;
    int nModoCSolicitud = 0;  // mdipas 2024
    String cTipoImagen = "";  // mdipas 2024

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;


    public fragfotosnegocio() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment fragfotosnegocio.
     */
    // TODO: Rename and change types and number of parameters
    public static fragfotosnegocio newInstance(String param1, String param2) {
        fragfotosnegocio fragment = new fragfotosnegocio();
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

        view=inflater.inflate(R.layout.fragment_fragfotosnegocio, container, false);

        llBotonera = view.findViewById(R.id.lytimagenes);  // mdipas 2024

        if (getArguments() != null) {
            nCodCred = getArguments().getInt("ncodcred");
            G=(ClaseGlobal) getArguments().getSerializable("claseglobal");

            // mdipas 2024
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

            cTipoImagen = getArguments().getString("cTipoImagen");
            //
            RecuperaFotos();
        }



        return view;
    }

    public Bitmap StringToBitMap(String encodedString){
        try{
            byte [] encodeByte= Base64.decode(encodedString, Base64.DEFAULT);
            Bitmap bitmap= BitmapFactory.decodeByteArray(encodeByte, 0, encodeByte.length);
            return bitmap;
        }catch(Exception e){
            e.getMessage();
            return null;
        }
    }

    public void RecuperaFotos(){

        appDatabase = AppDatabas.getIntance(getContext());
        // mdipas 2024
        eVerificacionClienteImagenes dto;
        int j;
        oVerificacionClienteImagenes = new ArrayList<>();
        if( nModoCSolicitud == 1 ){
            if ( oNegResp.oBandejaVerificacion.get(0).oImagenes != null ){
                for (j = 0; j <= oNegResp.oBandejaVerificacion.get(0).oImagenes.size() - 1; j++){
                    if( oNegResp.oBandejaVerificacion.get(0).oImagenes.get(j).cTipo.equals( cTipoImagen ) ){
                        dto = new eVerificacionClienteImagenes();
                        dto.nCodCred = oNegResp.oBandejaVerificacion.get(0).oImagenes.get(j).nCodCred;
                        dto.cTipo = oNegResp.oBandejaVerificacion.get(0).oImagenes.get(j).cTipo;
                        dto.iImagen = oNegResp.oBandejaVerificacion.get(0).oImagenes.get(j).iImagen;
                        dto.nID = oNegResp.oBandejaVerificacion.get(0).oImagenes.get(j).nID;
                        oVerificacionClienteImagenes.add( dto );
                    }
                }
            }
        }
        else{
            oVerificacionClienteImagenes=appDatabase.GetVerificacionClienteImagenesDAO().ListaVerifiacionClienteimagenes(nCodCred);
        }
        //
        //oVerificacionClienteImagenes=appDatabase.GetVerificacionClienteImagenesDAO().ListaVerifiacionClienteimagenes(nCodCred);

        llBotonera = (LinearLayout) view.findViewById(R.id.lytimagenes);
        lp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,LinearLayout.LayoutParams.WRAP_CONTENT );

        for (int i=0; i<=oVerificacionClienteImagenes.size()-1; i++){
            if( nModoCSolicitud == 1 ){ // mdipas 2024
                loadFoto( oVerificacionClienteImagenes.get(i).iImagen );
            }
            else{
                /*
                ImageView img = new ImageView(getContext());
                img.setLayoutParams(lp);
                img.setImageBitmap(StringToBitMap(oVerificacionClienteImagenes.get(i).iImagen ));
                llBotonera.addView(img);
                */
                loadFoto( oVerificacionClienteImagenes.get(i).iImagen );
            }
        }
    }

    protected void loadFoto2( final String uri ) { // mdipas 2024
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,LinearLayout.LayoutParams.WRAP_CONTENT );
        ImageView image = new ImageView(getActivity());
        image.setPadding(0, 10, 10, 0);
        image.setLayoutParams(layoutParams);
        image.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        llBotonera.addView( image );
        /*
        image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent( getContext(), verfoto.class);
                intent.putExtra("cRuta",uri);
                startActivity(intent);
            }
        });
        */
        //Utilidades.cargarImagenBitmap(getActivity(), image, uri, "Hubo un error al cargar la imagen del negocio.");
        image.setImageBitmap(StringToBitMap(uri));
        image.setTag(uri);
        registerForContextMenu(image);
    }

    protected void loadFoto(final String uri) {
        LinearLayout.LayoutParams layoutParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);

        PhotoView image = new PhotoView(requireContext());
        image.setPadding(0, 10, 10, 0);
        image.setLayoutParams(layoutParams);
        image.setScaleType(ImageView.ScaleType.FIT_CENTER);
        image.setAdjustViewBounds(true);

        image.setOnClickListener(v -> openFullScreen(uri));

        llBotonera.addView(image);

        image.setImageBitmap(StringToBitMap(uri));
        image.setTag(uri);

        registerForContextMenu(image);
    }

    private void openFullScreen(String uri) {
        Intent intent = new Intent( getContext(), verFotoRotate.class);
        intent.putExtra("cRuta",uri);
        startActivity(intent);
    }

}
