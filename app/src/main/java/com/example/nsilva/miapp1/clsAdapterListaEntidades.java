package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.entidad.clsExperianEntDet;
import com.example.nsilva.miapp1.entidad.clsVerificacionCliente;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class clsAdapterListaEntidades extends RecyclerView.Adapter<clsAdapterListaEntidades.ViewHolder> {

    ClaseGlobal G;
    Context context;
    Date dFecProc = null;
    private ProgressDialog pd = null;

    private static ArrayList<clsExperianEntDet> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView txtentidad;
        TextView txtdeuda;
        TextView txtcalif;
        TextView txtdiasvenc;
        TextView txtefecha;


        public ViewHolder(View v) {
            super(v);
            txtentidad = (TextView) v.findViewById(R.id.txtentidad );
            txtdeuda = (TextView) v.findViewById(R.id.txtdeuda);
            txtcalif = (TextView) v.findViewById(R.id.txtcalif);
            txtdiasvenc = (TextView) v.findViewById(R.id.txtdiasvenc);
            txtefecha = (TextView) v.findViewById(R.id.txtefecha);


        }

    }


    public clsAdapterListaEntidades(ArrayList<clsExperianEntDet> results, ClaseGlobal pGlobal, Date pdFechaProc ) {

        G=pGlobal;
        searchArrayList = results;
        dFecProc=pdFechaProc;
    }


    @Override
    public clsAdapterListaEntidades.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytconsultaexperian, parent, false);
        context=v.getContext();
        clsAdapterListaEntidades.ViewHolder viewHolder = new clsAdapterListaEntidades.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterListaEntidades.ViewHolder holder, final int position) {
        DecimalFormat D;
        D=new DecimalFormat("###,###.##");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());


        int colorRes;

        /*
            if (dFecProc.equals(searchArrayList.get(position).dFecProc)){
                colorRes =  R.color.fila_destacada;
                holder.itemView.setBackgroundColor(
                        ContextCompat.getColor(holder.itemView.getContext(), colorRes));
            }else{
                 colorRes =   R.color.fila_normal;
                holder.itemView.setBackgroundColor(
                        ContextCompat.getColor(holder.itemView.getContext(), colorRes));

            }

    */

        holder.txtentidad.setText( searchArrayList.get(position).cNomEnt);
        holder.txtdeuda.setText( D.format( searchArrayList.get(position).nSaldoDeuda));
        holder.txtcalif.setText(searchArrayList.get(position).cCalif);
        holder.txtdiasvenc.setText(String.valueOf(searchArrayList.get(position).nDiasVenc));
        holder.txtefecha.setText(sdf.format( searchArrayList.get(position).dFecRepo));

    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }

}
