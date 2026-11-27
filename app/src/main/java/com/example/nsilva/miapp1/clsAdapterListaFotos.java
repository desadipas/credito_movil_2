package com.example.nsilva.miapp1;

import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.nsilva.miapp1.entidad.dFotos;

import java.util.ArrayList;

public class clsAdapterListaFotos extends RecyclerView.Adapter<clsAdapterListaFotos.ViewHolder>  {


    private static ArrayList<dFotos> searchArrayList;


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


    public clsAdapterListaFotos(ArrayList<dFotos> results) {

        searchArrayList = results;

    }

    @Override
    public clsAdapterListaFotos.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytfotos, parent, false);
        clsAdapterListaFotos.ViewHolder viewHolder = new clsAdapterListaFotos.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterListaFotos.ViewHolder holder, final int position) {
        holder.imgfoto.setImageBitmap(searchArrayList.get(position).iFoto);

        //Uri uriImage = Uri.parse(searchArrayList.get(position).cRutaFoto);
        //holder.imgfoto.setImageURI(uriImage);
        holder.lbltipofoto.setText(searchArrayList.get(position).cTipo);
        holder.imgfoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int pos = holder.getAdapterPosition();
                if (pos == RecyclerView.NO_POSITION) return;
                Intent intent = new Intent(v.getContext(), com.example.nsilva.miapp1.ui.verfoto.class);
                intent.putExtra("cRuta", searchArrayList.get(pos).uploadBuffer);
                v.getContext().startActivity(intent);
            }
        });
        holder.cmddel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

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
