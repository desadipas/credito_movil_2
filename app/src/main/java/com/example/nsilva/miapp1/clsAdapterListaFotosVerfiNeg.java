package com.example.nsilva.miapp1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsVerificacionClienteImagenes;
import com.example.nsilva.miapp1.entidad.eVerificacionClienteImagenes;

import java.util.ArrayList;

public class clsAdapterListaFotosVerfiNeg extends RecyclerView.Adapter<clsAdapterListaFotosVerfiNeg.ViewHolder>  {

    AppDatabas appDatabase;
    private static ArrayList<clsVerificacionClienteImagenes> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder{

        ImageView imgfoto;
        ImageButton cmddel;
        TextView lbltipofoto;

        public ViewHolder(View v) {
            super(v);
            imgfoto = (ImageView) v.findViewById(R.id.imgfoto);
            cmddel = (ImageButton) v.findViewById(R.id.cmddel);
            lbltipofoto=(TextView) v.findViewById(R.id.lbltipofoto);
        }

    }


    public clsAdapterListaFotosVerfiNeg(ArrayList<clsVerificacionClienteImagenes> results) {

        searchArrayList = results;

    }

    @Override
    public clsAdapterListaFotosVerfiNeg.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytfotos, parent, false);
        clsAdapterListaFotosVerfiNeg.ViewHolder viewHolder = new clsAdapterListaFotosVerfiNeg.ViewHolder(v);
        return viewHolder;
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

    @Override
    public void onBindViewHolder(clsAdapterListaFotosVerfiNeg.ViewHolder holder, final int position) {
        holder.imgfoto.setImageBitmap(StringToBitMap(searchArrayList.get(position).iImagen));

        //Uri uriImage = Uri.parse(searchArrayList.get(position).cRutaFoto);
        //holder.imgfoto.setImageURI(uriImage);
        holder.lbltipofoto.setText(searchArrayList.get(position).cTipo);
        holder.cmddel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                appDatabase = AppDatabas.getIntance(view.getContext());
                eVerificacionClienteImagenes oVerificacionClienteImagenes;
                oVerificacionClienteImagenes= new eVerificacionClienteImagenes();
                oVerificacionClienteImagenes.cTipo=searchArrayList.get(position).cTipo;
                oVerificacionClienteImagenes.iImagen=searchArrayList.get(position).iImagen;
                oVerificacionClienteImagenes.nCodCred=searchArrayList.get(position).nCodCred;
                oVerificacionClienteImagenes.nID=searchArrayList.get(position).nID;
                appDatabase.GetVerificacionClienteImagenesDAO().delete(oVerificacionClienteImagenes);

                searchArrayList.remove(position);
                notifyItemRemoved(position);


            }
        });


    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }



}

