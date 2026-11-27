package com.example.nsilva.miapp1.fragment;

import android.content.ClipData;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.clsAdapterListaFotosVerfiNeg;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsVerificacionClienteImagenes;
import com.example.nsilva.miapp1.entidad.eVerificacionCliente;
import com.example.nsilva.miapp1.entidad.eVerificacionClienteImagenes;
import com.example.nsilva.miapp1.ubicaciongps;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import static android.app.Activity.RESULT_OK;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link fraverificdomicilio#newInstance} factory method to
 * create an instance of this fragment.
 */
public class fraverificdomicilio extends Fragment {
    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    AppDatabas appDatabase;
    ClaseGlobal G;

    Button cmdregubicacion;
    Switch swresultado;
    TextView txtdirneg;
    TextView txtreferneg;
    Button cmdagregarfotos;
    Button cmdresultado;
    RecyclerView lstfotos;

    int nCodCred;
    int nNumImagen;

    public LocationManager locationManager;
    public Double Latitud;
    public Double Longitud;

    private String mDirAbsoluto = null;
    Uri selectedImage;
    public static final int MY_PERMISSIONS_REQUEST_READ_EXTERNAL_STORAGE = 123;

    ArrayList<clsVerificacionClienteImagenes> oListaFotos;
    List<eVerificacionCliente> oVerificacionCliente;

    public fraverificdomicilio() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment fraverificdomicilio.
     */
    // TODO: Rename and change types and number of parameters
    public static fraverificdomicilio newInstance(String param1, String param2) {
        fraverificdomicilio fragment = new fraverificdomicilio();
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
            G=(ClaseGlobal) getArguments().getSerializable("claseglobal");

        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view;
        view=inflater.inflate(R.layout.fragment_fraverificdomicilio, container, false);

        cmdresultado = (Button)  view.findViewById(R.id.cmdresultado);
        cmdagregarfotos = (Button)  view.findViewById(R.id.cmdagregarfotos);
        cmdregubicacion = (Button)  view.findViewById(R.id.cmdregubicacion);
        swresultado = (Switch)  view.findViewById(R.id.swresultado);
        txtdirneg= (TextView)  view.findViewById(R.id.txtdirneg);
        txtreferneg= (TextView)  view.findViewById(R.id.txtreferneg);
        lstfotos= (RecyclerView)  view.findViewById(R.id.lstfotos);

        cmdagregarfotos.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                AgregarFoto();
            }
        });

        cmdregubicacion.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(getContext(), ubicaciongps.class);
                intent.putExtra("DatosGloables", G);
                intent.putExtra("ncodcred", nCodCred);
                intent.putExtra("nTipoVerificacion", 2);
                startActivity(intent);

            }
        });


        swresultado.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {

                if (swresultado.isChecked()){
                    swresultado.setText("DOMICILIO CONFORME  ");
                    swresultado.setTextColor(Color.parseColor("#33CC66"));
                }else{
                    swresultado.setText("DOMICILIO - ALTO RIESGO  ");
                    swresultado.setTextColor(Color.parseColor("#E74C3C"));
                }

            }
        });

        cmdresultado.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                BotonRegistraNegocio();

            }
        });

        cmdagregarfotos.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                AgregarFoto();
            }
        });

        RecuperaEvaluacion();

        return view;
    }

    public void BotonRegistraNegocio(){

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
        builder
                .setTitle("Atencion!!!")
                .setMessage("Se va a Registrar la Verificacion del Negocio, Desea Continuar?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        return;

                    }
                })
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        RegistraVerificacionNegocio();
                        return;

                    }
                })
                .show();


    }

    public boolean ValidaDatos(){

        if(oVerificacionCliente.get(0).nVeriGPSDom==0){

            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
            builder.setMessage("No se ha Confirmado la Ubicacion del Domicilio")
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
            cmdregubicacion.requestFocus();

            return false;

        }

        if(txtdirneg.getText().toString().trim().length()==0){
            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
            builder.setMessage("Debe Registrar la Direccion del Domicilio")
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
            txtdirneg.requestFocus();
            return false;
        }

        if(txtreferneg.getText().toString().trim().length()==0){
            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
            builder.setMessage("Debe Registrar la Referencia de la Direccion del Domicilio")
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
            txtreferneg.requestFocus();
            return false;
        }

        if(oListaFotos.size()<3){
            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
            builder.setMessage("Debe Registrar por lo menos 3 fotos del Domicilio")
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
            cmdagregarfotos.requestFocus();
            return false;
        }

        return true;
    }

    public void RegistraVerificacionNegocio(){

        if(!ValidaDatos()){
            return;
        }

        eVerificacionCliente oVerificacionClienteItem;
        oVerificacionCliente = appDatabase.GetVerificacionClienteDAO().ListaVerifiacionClienteItem(nCodCred);
        oVerificacionClienteItem=oVerificacionCliente.get(0);

        oVerificacionClienteItem.nCodCred=nCodCred;
        oVerificacionClienteItem.cReferenciaDom=txtreferneg.getText().toString().trim().toUpperCase();
        oVerificacionClienteItem.cDirecDom=txtdirneg.getText().toString().trim().toUpperCase();
        if(swresultado.isChecked()){
            oVerificacionClienteItem.nVerifDom=1;
        }else{
            oVerificacionClienteItem.nVerifDom=2;
        }

        appDatabase.GetVerificacionClienteDAO().update(oVerificacionClienteItem);

        cmdresultado.setText("Ya se Verificó el Domicilio");
        cmdresultado.setEnabled(false);
        RecuperaEvaluacion();
    }

    @Override
    public void onStart() {
        super.onStart();

        RecuperaEvaluacion();
    }

    public void RecuperaEvaluacion(){

        appDatabase = AppDatabas.getIntance(getContext());
        oVerificacionCliente=appDatabase.GetVerificacionClienteDAO().ListaVerifiacionClienteItem(nCodCred);

        if(oVerificacionCliente.get(0).nVeriGPSDom==1){

            cmdregubicacion.setText("Se confirmoó la Ubicacion del Domicilio");
            cmdregubicacion.setTextColor(Color.parseColor("#27AE60"));

        }

        txtdirneg.setText(oVerificacionCliente.get(0).cDirecDom.toUpperCase());
        txtreferneg.setText(oVerificacionCliente.get(0).cReferenciaDom.toUpperCase());

        if(oVerificacionCliente.get(0).nVerifDom==1){
            swresultado.setChecked(true);
        }else{
            swresultado.setChecked(false);
        }

        RecuperaFotos();

        if(oVerificacionCliente.get(0).nVerifDom!=0){
            cmdresultado.setText("Ya se Verifició el Domicilio");
            cmdresultado.setEnabled(false);
            swresultado.setEnabled(false);
            txtdirneg.setEnabled(false);
            txtreferneg.setEnabled(false);
            cmdregubicacion.setEnabled(false);
            cmdagregarfotos.setEnabled(false);
            lstfotos.setEnabled(false);
            lstfotos.setVisibility(View.INVISIBLE);

        }
    }

    public void RecuperaFotos(){

        //Carga Fotos
        oListaFotos=new ArrayList<clsVerificacionClienteImagenes>();
        clsVerificacionClienteImagenes oFoto;
        List<eVerificacionClienteImagenes> oListaImagenesNeg;
        oListaImagenesNeg=appDatabase.GetVerificacionClienteImagenesDAO().ListaVerifiacionClienteDomicilio(nCodCred);
        int i;
        for(i=0;i<=oListaImagenesNeg.size()-1;i++){
            nNumImagen=nNumImagen+1;
            oFoto=new clsVerificacionClienteImagenes();
            oFoto.cTipo=oListaImagenesNeg.get(i).cTipo;
            oFoto.iImagen=oListaImagenesNeg.get(i).iImagen;
            oFoto.nCodCred=oListaImagenesNeg.get(i).nCodCred;
            oFoto.nID= oListaImagenesNeg.get(i).nID;

            oListaFotos.add(oFoto);
        }

        lstfotos.setHasFixedSize(true);
        lstfotos.setLayoutManager(new LinearLayoutManager(getContext()));
        lstfotos.setAdapter(new clsAdapterListaFotosVerfiNeg(oListaFotos));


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

    public void AgregarFoto(){

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            try {
                Intent gallery = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.INTERNAL_CONTENT_URI);
                gallery.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
                startActivityForResult(gallery, 1);
            }catch(Exception e){
                Intent gallery = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.INTERNAL_CONTENT_URI);
                startActivityForResult(gallery, 1);
            }

        }
        else{
            Intent gallery = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.INTERNAL_CONTENT_URI);
            startActivityForResult(gallery, 1);
        }


    }

    public  Bitmap getThumbnail(Uri uri, int pnTamanio) throws FileNotFoundException, IOException {
        InputStream input = getActivity().getContentResolver().openInputStream(uri);

        BitmapFactory.Options onlyBoundsOptions = new BitmapFactory.Options();
        onlyBoundsOptions.inJustDecodeBounds = true;
        onlyBoundsOptions.inDither=true;//optional
        onlyBoundsOptions.inPreferredConfig=Bitmap.Config.ARGB_8888;//optional
        BitmapFactory.decodeStream(input, null, onlyBoundsOptions);
        input.close();

        if ((onlyBoundsOptions.outWidth == -1) || (onlyBoundsOptions.outHeight == -1)) {
            return null;
        }

        int originalSize = (onlyBoundsOptions.outHeight > onlyBoundsOptions.outWidth) ? onlyBoundsOptions.outHeight : onlyBoundsOptions.outWidth;

        double ratio = (originalSize > pnTamanio) ? (originalSize / pnTamanio) : 1.0;

        BitmapFactory.Options bitmapOptions = new BitmapFactory.Options();
        bitmapOptions.inSampleSize = getPowerOfTwoForSampleRatio(ratio);
        bitmapOptions.inDither = true; //optional
        bitmapOptions.inPreferredConfig=Bitmap.Config.ARGB_8888;//
        input = getActivity().getContentResolver().openInputStream(uri);
        Bitmap bitmap = BitmapFactory.decodeStream(input, null, bitmapOptions);
        input.close();
        return bitmap;
    }

    private static int getPowerOfTwoForSampleRatio(double ratio){
        int k = Integer.highestOneBit((int)Math.floor(ratio));
        if(k==0) return 1;
        else return k;
    }

    private String getRealPathFromURI(Uri contentUri)
    {
        try
        {
            String[] proj = { MediaStore.Images.Media.DATA };
            Cursor cursor = getActivity().managedQuery(contentUri, proj, null, null, null);
            int column_index = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA);
            cursor.moveToFirst();
            return cursor.getString(column_index);
        }
        catch (Exception e)
        {
            return contentUri.getPath();
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {

        try{

            final int REQUEST_IMAGE_CAPTURE = 1;
            //final int THUMBNAIL_SIZE = 1024;
            final int THUMBNAIL_SIZE = 640;
            final int THUMBNAIL_SIZE_2 = 360;

            super.onActivityResult(requestCode, resultCode, data);
            if (resultCode == RESULT_OK) {
                if (requestCode == 1) {
                    if (data.getClipData() == null) {

                        selectedImage = data.getData();

                        Bitmap bmp;
                        Bitmap bmpTempo;
                        bmpTempo = getThumbnail(selectedImage, 80);

                        bmp = getThumbnail(selectedImage, 640);
                        ByteArrayOutputStream baos = new ByteArrayOutputStream();
                        bmp.compress(Bitmap.CompressFormat.JPEG, 30, baos);
                        bmp.recycle();
                        byte bitmapBytes[] = baos.toByteArray();
                        String uploadBuffer = Base64.encodeToString(bitmapBytes, Base64.DEFAULT);

                        eVerificacionClienteImagenes oImagen;
                        oImagen= new eVerificacionClienteImagenes();
                        oImagen.nCodCred=nCodCred;
                        oImagen.iImagen=uploadBuffer;
                        oImagen.cTipo="VED";
                        appDatabase.GetVerificacionClienteImagenesDAO().insert(oImagen);

                        RecuperaFotos();

                    } else {
                        ClipData clipData = data.getClipData();

                        if (clipData != null) {
                            for (int i = 0; i < clipData.getItemCount(); i++) {
                                ClipData.Item item = clipData.getItemAt(i);

                                selectedImage = item.getUri();

                                Bitmap bmp;
                                Bitmap bmpTempo;
                                bmpTempo = getThumbnail(selectedImage, 80);


                                bmp = getThumbnail(selectedImage, 640);
                                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                                bmp.compress(Bitmap.CompressFormat.JPEG, 30, baos);
                                bmp.recycle();
                                byte bitmapBytes[] = baos.toByteArray();
                                String uploadBuffer = Base64.encodeToString(bitmapBytes, Base64.DEFAULT);

                                eVerificacionClienteImagenes oImagen;
                                oImagen= new eVerificacionClienteImagenes();
                                oImagen.nCodCred=nCodCred;
                                oImagen.iImagen=uploadBuffer;
                                oImagen.cTipo="VED";
                                appDatabase.GetVerificacionClienteImagenesDAO().insert(oImagen);

                                RecuperaFotos();


                            }

                        }


                    }

                }

            }
            else{


            }//onCaptureImageResult(data);
        } catch (Exception e) {
            Toast.makeText(getContext(), e.getMessage(), Toast.LENGTH_SHORT).show();
        }


    }

}
