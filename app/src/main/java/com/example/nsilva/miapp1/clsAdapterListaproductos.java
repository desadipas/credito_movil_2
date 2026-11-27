package com.example.nsilva.miapp1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class clsAdapterListaproductos extends RecyclerView.Adapter<clsAdapterListaproductos.ViewHolder> {

    Context context;
    SimpleDateFormat df;

    private static ArrayList<clsProductos> searchArrayList;

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtproducto;
        TextView txtprestamo;
        TextView txtmontocuota;
        TextView txtcuotastotales;
        TextView txtcuotaspagadas;
        TextView txtsaldo;
        TextView txtdiasatraso;
        TextView txtfecvig;
        TextView txtfecvenc;

        public ViewHolder(View v) {
            super(v);
            txtproducto = (TextView) v.findViewById(R.id.txtproducto);
            txtprestamo = (TextView) v.findViewById(R.id.txtprestamo);
            txtmontocuota = (TextView) v.findViewById(R.id.txtmontocuota);
            txtcuotastotales = (TextView) v.findViewById(R.id.txtcuotastotales);
            txtcuotaspagadas = (TextView) v.findViewById(R.id.txtcuotaspagadas);
            txtsaldo = (TextView) v.findViewById(R.id.txtsaldo);
            txtdiasatraso = (TextView) v.findViewById(R.id.txtdiasatraso);
            txtfecvig = (TextView) v.findViewById(R.id.txtfecvig);
            txtfecvenc = (TextView) v.findViewById(R.id.txtfecvenc);

        }

    }


    public clsAdapterListaproductos(ArrayList<clsProductos> results) {

        searchArrayList = results;
    }


    @Override
    public clsAdapterListaproductos.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytlistaproductos, parent, false);
        context = v.getContext();
        clsAdapterListaproductos.ViewHolder viewHolder = new clsAdapterListaproductos.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterListaproductos.ViewHolder holder, final int position) {
        df=new SimpleDateFormat("dd/MM/yyyy");

        holder.txtproducto.setText(searchArrayList.get(position).sproducto);
        holder.txtprestamo.setText(String.valueOf(searchArrayList.get(position).nprestamo));
        holder.txtmontocuota.setText(String.valueOf(searchArrayList.get(position).nmontocuota));
        holder.txtcuotastotales.setText(String.valueOf(searchArrayList.get(position).ncuotastotales));
        holder.txtcuotaspagadas.setText(String.valueOf(searchArrayList.get(position).ncuotaspagadas));
        holder.txtsaldo.setText(String.valueOf(searchArrayList.get(position).nsaldo));
        holder.txtdiasatraso.setText(String.valueOf(searchArrayList.get(position).ndiasatraso));
        holder.txtfecvig.setText(df.format(searchArrayList.get(position).dfecvig));
        holder.txtfecvenc.setText(df.format(searchArrayList.get(position).dfecvenc));

    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }


}
