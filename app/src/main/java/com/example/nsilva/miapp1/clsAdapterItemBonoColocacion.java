package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.nsilva.miapp1.entidad.clsBonoXColocacion;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class clsAdapterItemBonoColocacion extends RecyclerView.Adapter<clsAdapterItemBonoColocacion.ViewHolder> {

    Context context;
    private ProgressDialog pd = null;

    private static ArrayList<clsBonoXColocacion> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView txtfecha;
        TextView txtmonto;
        TextView txtacum;
        TextView txtavance;

        public ViewHolder(View v) {
            super(v);
            txtfecha = (TextView) v.findViewById(R.id.txtfecha );
            txtmonto = (TextView) v.findViewById(R.id.txtmonto);
            txtacum = (TextView) v.findViewById(R.id.txtacum);
            txtavance = (TextView) v.findViewById(R.id.txtavance);

        }

    }


    public clsAdapterItemBonoColocacion(ArrayList<clsBonoXColocacion> results) {

        searchArrayList = results;

    }


    @Override
    public clsAdapterItemBonoColocacion.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytbonocolocacion, parent, false);
        context=v.getContext();
        clsAdapterItemBonoColocacion.ViewHolder viewHolder = new clsAdapterItemBonoColocacion.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterItemBonoColocacion.ViewHolder holder, final int position) {

        SimpleDateFormat simpleDateFormat;
        simpleDateFormat=new SimpleDateFormat("dd/MM/yyyy");

        DecimalFormat numberFormat = new DecimalFormat("######,###.##");

        holder.txtfecha.setText( simpleDateFormat.format(searchArrayList.get(position).dfecha));
        holder.txtmonto.setText(numberFormat.format(searchArrayList.get(position).nMonto));
        holder.txtacum.setText(numberFormat.format(searchArrayList.get(position).nMontoAcumulado));
        holder.txtavance.setText(numberFormat.format(searchArrayList.get(position).nAvance)+"%");

    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }


}
